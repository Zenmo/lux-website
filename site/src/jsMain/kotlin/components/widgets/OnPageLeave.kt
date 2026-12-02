package energy.lux.frontend.components.widgets

import kotlinx.browser.window
import org.w3c.dom.events.Event

/**
 * Run [action] when the user closes the tab, reloads, or goes to another site.
 * Compose doesn't clean up in those cases, so embedded models use this to stop their simulation.
 *
 * @return a function that stops listening
 */
fun onPageLeave(action: () -> Unit): () -> Unit {
    val events = listOf("beforeunload", "pagehide")
    val listener: (Event) -> Unit = { action() }
    events.forEach { window.addEventListener(it, listener) }

    return {
        events.forEach { window.removeEventListener(it, listener) }
    }
}
