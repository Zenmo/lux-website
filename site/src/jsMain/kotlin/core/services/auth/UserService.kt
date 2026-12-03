package energy.lux.frontend.core.services.auth

import com.varabyte.kobweb.core.AppGlobals
import energy.lux.frontend.domains.zenmo.widgets.orchestrator.logoutOrchestratorSession
import energy.lux.frontend.domains.zenmo.widgets.orchestrator.stopAllModelSessions
import energy.lux.site.shared.UserInfo
import kotlinx.browser.window
import kotlinx.coroutines.CancellationException
import web.http.RequestCredentials
import web.http.RequestInit
import web.http.fetch
import web.url.URL

class UserService(
    private val backendUrl: String = AppGlobals.getValue("BACKEND_URL"),
    private val orchestratorUrl: String = AppGlobals.getValue("ORCHESTRATOR_URL"),
) {
    /**
     * @param fragment Added to this page's URL to come back to after logging in, for example "#startmodel".
     */
    fun loginUrl(fragment: String? = null): String {
        val redirectTo = URL(window.location.href)
        if (fragment != null) redirectTo.hash = fragment
        val url = URL(backendUrl)
        url.pathname = "/login"
        url.searchParams.set("redirect_to", redirectTo.toString())
        return url.toString()
    }

    suspend fun logout() {
        // Stop the models first: stopping one sends the orchestrator session, which the logout below ends.
        stopAllModelSessions()
        val url = URL(backendUrl)
        url.pathname = "/logout"
        try {
            val response = fetch(url, RequestInit(
                credentials = RequestCredentials.include,
            ))
            if (response.status != 200.toShort()) {
                throw Exception("Unhandled status code ${response.status}")
            }
        } finally {
            // Also when logging out here fails, so the orchestrator session never outlives a logout attempt.
            logOutOfOrchestrator()
        }
    }

    /**
     * The orchestrator session outlives the login here.
     * End it too, or the next user in this browser runs models as this user.
     */
    private suspend fun logOutOfOrchestrator() {
        try {
            logoutOrchestratorSession(orchestratorUrl).await()
        } catch (cancellation: CancellationException) {
            throw cancellation
        } catch (error: Throwable) {
            // Don't stop the logout here.
            console.error("Failed to log out of the orchestrator", error)
        }
    }

    suspend fun userInfo(): UserInfo? {
        val url = URL(backendUrl)
        url.pathname = "/user-info"
        val response = fetch(url, RequestInit(
            credentials = RequestCredentials.include,
        ))
        return when (response.status) {
            200.toShort() -> UserInfo.fromJson(response.text())
            401.toShort() -> null
            else -> throw Exception("Unhandled status code ${response.status}")
        }
    }

    /**
     * An access token with the LUX Orchestrator as audience,
     * so models embedded from the orchestrator run without a second login.
     * Null when the user isn't logged in.
     */
    suspend fun orchestratorAccessToken(): String? {
        val url = URL(backendUrl)
        url.pathname = "/orchestrator-token"
        val response = fetch(url, RequestInit(
            credentials = RequestCredentials.include,
        ))
        return when (response.status) {
            200.toShort() -> JSON.parse<OrchestratorTokenResponse>(response.text()).accessToken
            401.toShort() -> null
            else -> throw Exception("Unhandled status code ${response.status}")
        }
    }

    suspend fun userIdToken(): String? {
        val url = URL(backendUrl)
        url.pathname = "/my-id-token"
        val response = fetch(url, RequestInit(
            credentials = RequestCredentials.include,
        ))
        return when (response.status) {
            200.toShort() -> response.text()
            else -> throw Exception("Unhandled status code ${response.status}")
        }
    }
}

private external interface OrchestratorTokenResponse {
    val accessToken: String
}
