@file:JsModule("@zenmo/lux-orchestrator-client")

package energy.lux.frontend.domains.zenmo.widgets.orchestrator

import js.promise.Promise
import org.w3c.dom.HTMLElement

// Kotlin declarations for https://github.com/Zenmo/lux-orchestrator/tree/main/client-library

/**
 * Start a model on the orchestrator and show it in [StartModelSessionOptions.element].
 *
 * Needing a login or having no access is not an error: check [StartModelSessionResult.status].
 */
external fun startModelSession(options: StartModelSessionOptions): Promise<StartModelSessionResult>

external interface StartModelSessionOptions {
    /** For example https://orchestrator.lux.energy */
    var orchestratorUrl: String

    /** The container image, for example ghcr.io/zenmo/empowered */
    var modelId: String

    /** The image tag, for example main-latest */
    var versionId: String

    /** The model shows itself in this element */
    var element: HTMLElement

    /** Called when the model was stopped, for example with a button in the model */
    var onSessionEnded: (() -> Unit)?

    /**
     * Get an access token for the orchestrator from lux-website's backend, so users who are logged in here
     * don't have to log in to the orchestrator again. Resolve to null when the user isn't logged in.
     * Only called when the model needs a logged-in user and there is no orchestrator session yet.
     */
    var getAccessToken: (() -> Promise<String?>)?
}

external interface StartModelSessionResult {
    /** "started", "login_required" or "forbidden" */
    val status: String

    /** Only set when the status is "started" */
    val session: ActiveModelSession?
}

external interface ActiveModelSession {
    /** Remove the model from the page and stop its container */
    fun endSession(): Promise<Nothing?>
}

/** Log in to the orchestrator in a popup. Call it from a click, or the browser blocks the popup. */
external fun loginWithKeycloakPopup(orchestratorUrl: String): Promise<*>

/** End the orchestrator session. It outlives the login on lux-website, so end it when the user logs out there. */
external fun logoutOrchestratorSession(orchestratorUrl: String): Promise<*>
