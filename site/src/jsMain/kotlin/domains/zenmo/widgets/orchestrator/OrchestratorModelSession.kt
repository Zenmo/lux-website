package energy.lux.frontend.domains.zenmo.widgets.orchestrator

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import energy.lux.frontend.core.services.auth.UserService
import js.coroutines.promise
import js.objects.unsafeJso
import js.promise.Promise
import js.promise.catch
import kotlinx.browser.window
import kotlinx.coroutines.GlobalScope
import org.w3c.dom.HTMLElement

sealed interface OrchestratorModelStatus {
    /** Not started yet. The model starts when the user asks for it, so visitors who only read the page don't use a container. */
    data object Idle : OrchestratorModelStatus
    data object Loading : OrchestratorModelStatus
    class Running(val session: ActiveModelSession) : OrchestratorModelStatus
    data object Ended : OrchestratorModelStatus
    /**
     * The model is private and the user isn't logged in.
     * Usually [OrchestratorModelSession.start] sends them to the login page instead, so they only see this
     * when they came back from it still not logged in, for example because they canceled.
     */
    data object LoginRequired : OrchestratorModelStatus
    /** Going to the login page */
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

    /**
     * Start the model and show it in [element].
     * When the model is private and the user isn't logged in, go to the login page, which comes back and starts the model.
     *
     * @param goToLoginPage False when the user just came back from the login page,
     *                      so a failing login can't keep sending them back and forth.
     */
    fun start(element: HTMLElement, goToLoginPage: Boolean = true) {
        this.element = element
        val thisRun = ++run
        activeSessions += this
        status = OrchestratorModelStatus.Loading
        // Remove what the previous run left behind.
        element.innerHTML = ""

        // Whether the user is logged in on this website.
        // We only find out when the orchestrator asks for a token: for a private model without an orchestrator session.
        var isLoggedInHere = false
        startModelSession(unsafeJso {
            this.orchestratorUrl = this@OrchestratorModelSession.orchestratorUrl
            this.modelId = this@OrchestratorModelSession.modelId
            this.versionId = this@OrchestratorModelSession.versionId
            this.element = element
            getAccessToken = {
                GlobalScope.promise {
                    userService.orchestratorAccessToken().also { isLoggedInHere = it != null }
                }
            }
            onSessionEnded = {
                if (thisRun == run) status = OrchestratorModelStatus.Ended
            }
        }).then { result ->
            if (thisRun != run) {
                // Stopped or started again while this one was starting.
                result.session?.endLogged()
                return@then
            }
            if (result.status == "login_required" && !isLoggedInHere && goToLoginPage) {
                logIn()
                return@then
            }
            status = result.toStatus(isLoggedInHere)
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

    /**
     * Go to this website's login page. It comes back to this page with [START_MODEL_FRAGMENT],
     * and then [OrchestratorModelEmbed] starts the model right away, so the user doesn't have to click start again.
     */
    fun logIn() {
        status = OrchestratorModelStatus.LoggingIn
        window.location.href = userService.loginUrl(START_MODEL_FRAGMENT)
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

/** Added to the page's URL when coming back from the login page, so the model starts without another click. */
const val START_MODEL_FRAGMENT = "#startmodel"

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

/** @param isLoggedInHere The user is logged in on this website */
private fun StartModelSessionResult.toStatus(isLoggedInHere: Boolean): OrchestratorModelStatus {
    val session = session
    return when {
        status == "started" && session != null -> OrchestratorModelStatus.Running(session)
        // The orchestrator didn't accept this website's login. Logging in again won't help.
        status == "login_required" && isLoggedInHere ->
            OrchestratorModelStatus.Failed("The orchestrator did not accept your login")
        status == "login_required" -> OrchestratorModelStatus.LoginRequired
        status == "forbidden" -> OrchestratorModelStatus.Forbidden
        else -> OrchestratorModelStatus.Failed("The orchestrator answered with status \"$status\"")
    }
}
