package energy.lux.frontend.domains.zenmo.widgets.orchestrator

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import energy.lux.frontend.core.services.auth.UserService
import js.coroutines.promise
import js.objects.unsafeJso
import js.promise.Promise
import js.promise.catch
import kotlinx.coroutines.GlobalScope
import org.w3c.dom.HTMLElement

sealed interface OrchestratorModelStatus {
    /** Not started yet. The model starts when the user asks for it, so visitors who only read the page don't use a container. */
    data object Idle : OrchestratorModelStatus
    data object Loading : OrchestratorModelStatus
    class Running(val session: ActiveModelSession) : OrchestratorModelStatus
    data object Ended : OrchestratorModelStatus
    /** The model is private and the user isn't logged in */
    data object LoginRequired : OrchestratorModelStatus
    /** The login popup is open */
    data object LoggingIn : OrchestratorModelStatus
    /** The user is logged in but has no access to this model */
    data object Forbidden : OrchestratorModelStatus
    /** @param error What went wrong, shown to the user so they can include it when they report it */
    class Failed(val error: String) : OrchestratorModelStatus
}

/**
 * Runs one model on the LUX Orchestrator. Compose shows [status], the UI calls [start], [startAgain], [logIn] and [stop].
 *
 * @param modelId The model's container image, as configured in the orchestrator
 * @param versionId The model's image tag, as configured in the orchestrator
 */
class OrchestratorModelSession(
    private val modelId: String,
    private val versionId: String,
    private val orchestratorUrl: String,
    private val userService: UserService = UserService(),
) {
    var status: OrchestratorModelStatus by mutableStateOf(OrchestratorModelStatus.Idle)
        private set

    private var element: HTMLElement? = null

    // Every start gets a new number. An answer that arrives after a newer start or a stop is for an old run.
    private var run = 0

    /** Start the model and show it in [element]. */
    fun start(element: HTMLElement) {
        this.element = element
        val thisRun = ++run
        activeSessions += this
        status = OrchestratorModelStatus.Loading
        // Remove what the previous run left behind.
        element.innerHTML = ""

        startModelSession(unsafeJso {
            this.orchestratorUrl = this@OrchestratorModelSession.orchestratorUrl
            this.modelId = this@OrchestratorModelSession.modelId
            this.versionId = this@OrchestratorModelSession.versionId
            this.element = element
            getAccessToken = { GlobalScope.promise { userService.orchestratorAccessToken() } }
            onSessionEnded = {
                if (thisRun == run) status = OrchestratorModelStatus.Ended
            }
        }).then { result ->
            if (thisRun != run) {
                // Stopped or started again while this one was starting.
                result.session?.endLogged()
                return@then
            }
            status = result.toStatus()
            if (status is OrchestratorModelStatus.Failed) {
                console.error("Unexpected result when starting model $modelId $versionId", result)
            }
        }.catch { error ->
            console.error("Failed to start model $modelId $versionId", error)
            if (thisRun == run) status = OrchestratorModelStatus.Failed(error.toString())
        }
    }

    /** Start the model again in the same element, after it ended or after logging in. */
    fun startAgain() {
        element?.let(::start)
    }

    /** Open the login popup, then start the model. Call it from a click, or the browser blocks the popup. */
    fun logIn() {
        val thisRun = run
        status = OrchestratorModelStatus.LoggingIn
        loginWithKeycloakPopup(orchestratorUrl).then {
            // Don't start when the model was stopped while the popup was open.
            if (thisRun == run) startAgain()
        }.catch { error ->
            // Also when the user closes the popup.
            console.warn("Login did not complete", error)
            if (thisRun == run) status = OrchestratorModelStatus.LoginRequired
        }
    }

    /**
     * Stop the model's container. A start that is still busy is stopped when it finishes.
     *
     * @return Resolves when the orchestrator has stopped the container. Null when no model was running.
     */
    fun stop(): Promise<*>? {
        run++
        activeSessions -= this
        // Nothing was started, so there is nothing to stop.
        if (status == OrchestratorModelStatus.Idle) return null
        val ending = (status as? OrchestratorModelStatus.Running)?.session?.endLogged()
        // When the browser restores this page from its back/forward cache, it should offer to start again
        // instead of showing the stopped model as if it were running.
        status = OrchestratorModelStatus.Ended
        return ending
    }
}

// The sessions on this page that started a model, so that logging out can stop them.
private val activeSessions = mutableSetOf<OrchestratorModelSession>()

/**
 * Stop the models on this page and wait until the orchestrator has stopped them.
 * Call it when the user logs out, so the next user in this browser doesn't get the previous user's model.
 */
suspend fun stopAllModelSessions() {
    activeSessions.toList()
        .mapNotNull { it.stop() }
        .forEach { it.await() }
}

/** End the session. A failure, like an unreachable orchestrator, is logged instead of thrown. */
private fun ActiveModelSession.endLogged(): Promise<*> =
    endSession().catch { error ->
        console.warn("Failed to end the model session", error)
    }

private fun StartModelSessionResult.toStatus(): OrchestratorModelStatus {
    val session = session
    return when {
        status == "started" && session != null -> OrchestratorModelStatus.Running(session)
        status == "login_required" -> OrchestratorModelStatus.LoginRequired
        status == "forbidden" -> OrchestratorModelStatus.Forbidden
        else -> OrchestratorModelStatus.Failed("The orchestrator answered with status \"$status\"")
    }
}
