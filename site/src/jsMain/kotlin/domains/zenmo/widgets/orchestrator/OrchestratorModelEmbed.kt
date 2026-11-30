package energy.lux.frontend.domains.zenmo.widgets.orchestrator

import androidx.compose.runtime.*
import com.varabyte.kobweb.browser.dom.observers.ResizeObserver
import com.varabyte.kobweb.compose.dom.ref
import com.varabyte.kobweb.compose.foundation.layout.Box
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.ui.Alignment
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.gap
import com.varabyte.kobweb.compose.ui.modifiers.padding
import com.varabyte.kobweb.compose.ui.modifiers.position
import com.varabyte.kobweb.compose.ui.modifiers.zIndex
import com.varabyte.kobweb.compose.ui.toAttrs
import com.varabyte.kobweb.core.AppGlobals
import com.varabyte.kobweb.core.isExporting
import com.varabyte.kobweb.silk.components.icons.mdi.MdiFullscreen
import com.varabyte.kobweb.silk.style.toModifier
import energy.lux.frontend.components.widgets.LangText
import energy.lux.frontend.components.widgets.LoadingSpinner
import energy.lux.frontend.components.widgets.onPageLeave
import energy.lux.frontend.domains.lux.widgets.headings.SubHeaderText
import energy.lux.frontend.domains.zenmo.widgets.button.PrimaryButton
import energy.lux.frontend.pages.SiteGlobals
import kotlinx.browser.document
import org.jetbrains.compose.web.attributes.ButtonType
import org.jetbrains.compose.web.attributes.type
import org.jetbrains.compose.web.css.Position
import org.jetbrains.compose.web.css.cssRem
import org.jetbrains.compose.web.dom.Button
import org.jetbrains.compose.web.dom.Div
import org.jetbrains.compose.web.dom.P
import org.jetbrains.compose.web.dom.Text
import org.w3c.dom.HTMLElement
import org.w3c.dom.events.Event

/**
 * Run a model on the LUX Orchestrator and show it on this page.
 *
 * The model's container is stopped when the user leaves the page or closes the tab.
 * For a private model the user is asked to log in first.
 */
@Composable
fun OrchestratorModelEmbed(
    model: OrchestratorModel,
    modifier: Modifier = Modifier,
) {
    val session = remember(model) {
        OrchestratorModelSession(model.modelId, model.versionId, SiteGlobals.ORCHESTRATOR_URL)
    }
    var modelElement by remember { mutableStateOf<HTMLElement?>(null) }

    DisposableEffect(session, modelElement) {
        val element = modelElement
        // Don't start a container while the build prerenders this page.
        if (element == null || AppGlobals.isExporting) return@DisposableEffect onDispose {}

        session.start(element)
        val stopListening = onPageLeave { session.stop() }
        onDispose {
            stopListening()
            session.stop()
        }
    }

    // LUX models use --lux-window-w/h as the size of their window, in px. Here their window is this frame.
    DisposableEffect(modelElement) {
        val element = modelElement ?: return@DisposableEffect onDispose {}
        val observer = ResizeObserver { entries ->
            val size = entries.last().contentRect
            element.style.setProperty("--lux-window-w", "${size.width}px")
            element.style.setProperty("--lux-window-h", "${size.height}px")
        }
        observer.observe(element)
        onDispose { observer.disconnect() }
    }

    var frameElement by remember { mutableStateOf<HTMLElement?>(null) }
    var isFullscreen by remember { mutableStateOf(false) }

    // The user can leave fullscreen without our button, for example with Esc.
    // Then the browser fires "fullscreenchange", and we turn our fullscreen state off too.
    DisposableEffect(frameElement) {
        val frame = frameElement ?: return@DisposableEffect onDispose {}
        val followBrowser: (Event) -> Unit = { isFullscreen = document.fullscreenElement == frame }
        document.addEventListener("fullscreenchange", followBrowser)
        onDispose {
            document.removeEventListener("fullscreenchange", followBrowser)
            if (document.fullscreenElement == frame) document.exitFullscreen()
        }
    }

    Div(attrs = OrchestratorEmbedWrapperStyle.toModifier().toAttrs()) {
        Column(
            modifier = OrchestratorEmbedStyle.toModifier().then(modifier),
            horizontalAlignment = Alignment.End,
        ) {
            // Phones mostly can't show a page element fullscreen. The models are made for desktop anyway.
            if (document.fullscreenEnabled) {
                FullscreenButton(onClick = {
                    frameElement?.requestFullscreen()?.catch { error ->
                        console.warn("Failed to show the model fullscreen", error)
                    }
                })
            }
            // Box stacks its children: the model, and the status messages on top.
            Box(
                modifier = if (isFullscreen) {
                    OrchestratorFullscreenStyle.toModifier()
                } else {
                    OrchestratorFrameStyle.toModifier()
                },
                contentAlignment = Alignment.Center,
                ref = ref { frameElement = it },
            ) {
                Box(
                    modifier = OrchestratorModelMountStyle.toModifier(),
                    ref = ref { modelElement = it },
                )
                ModelStatusOverlay(
                    status = session.status,
                    onLogInClick = session::logIn,
                    onStartAgainClick = session::startAgain,
                )
            }
        }
    }
}

@Composable
private fun FullscreenButton(onClick: () -> Unit) {
    Button(
        attrs = OrchestratorFullscreenButtonStyle.toModifier().toAttrs {
            type(ButtonType.Button)
            onClick { onClick() }
        },
    ) {
        LangText(en = "Full screen", nl = "Volledig scherm")
        MdiFullscreen()
    }
}

@Composable
private fun ModelStatusOverlay(
    status: OrchestratorModelStatus,
    onLogInClick: () -> Unit,
    onStartAgainClick: () -> Unit,
) {
    Box(
        modifier = Modifier
            .position(Position.Relative)
            .zIndex(1)
    ) {
        when (status) {
            is OrchestratorModelStatus.Running -> Unit
            OrchestratorModelStatus.Loading -> LoadingSpinner()
            OrchestratorModelStatus.Ended -> MessageWithButton(
                enText = "The simulation has ended.",
                nlText = "De simulatie is beëindigd.",
            ) {
                PrimaryButton(
                    enText = "Start again",
                    nlText = "Opnieuw starten",
                    onClick = { onStartAgainClick() },
                )
            }

            OrchestratorModelStatus.LoginRequired, OrchestratorModelStatus.LoggingIn -> MessageWithButton(
                enText = "Log in to start this model.",
                nlText = "Log in om dit model te starten.",
            ) {
                PrimaryButton(
                    enText = "Log in",
                    nlText = "Inloggen",
                    enabled = status == OrchestratorModelStatus.LoginRequired,
                    onClick = { onLogInClick() },
                )
            }

            OrchestratorModelStatus.Forbidden -> SubHeaderText(
                enText = "You don't have access to this model.",
                nlText = "Je hebt geen toegang tot dit model.",
            )

            is OrchestratorModelStatus.Failed -> Column(
                modifier = Modifier.gap(0.5.cssRem).padding(1.cssRem),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                SubHeaderText(
                    enText = "Failed to load model",
                    nlText = "Laden van model mislukt",
                )
                P { Text(status.error) }
            }
        }
    }
}

@Composable
private fun MessageWithButton(enText: String, nlText: String, button: @Composable () -> Unit) {
    Column(
        modifier = Modifier.gap(1.cssRem).padding(1.cssRem),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        SubHeaderText(enText = enText, nlText = nlText)
        button()
    }
}
