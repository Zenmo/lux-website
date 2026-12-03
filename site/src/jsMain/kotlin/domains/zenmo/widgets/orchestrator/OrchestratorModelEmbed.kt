package energy.lux.frontend.domains.zenmo.widgets.orchestrator

import androidx.compose.runtime.*
import com.varabyte.kobweb.browser.dom.observers.ResizeObserver
import com.varabyte.kobweb.compose.css.functions.url
import com.varabyte.kobweb.compose.dom.ref
import com.varabyte.kobweb.compose.foundation.layout.Box
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.ui.Alignment
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.backgroundImage
import com.varabyte.kobweb.compose.ui.modifiers.fillMaxWidth
import com.varabyte.kobweb.compose.ui.modifiers.gap
import com.varabyte.kobweb.compose.ui.modifiers.position
import com.varabyte.kobweb.compose.ui.thenIf
import com.varabyte.kobweb.compose.ui.toAttrs
import com.varabyte.kobweb.core.AppGlobals
import com.varabyte.kobweb.core.isExporting
import com.varabyte.kobweb.silk.components.icons.mdi.MdiFullscreen
import com.varabyte.kobweb.silk.style.toModifier
import energy.lux.frontend.components.widgets.LangText
import energy.lux.frontend.components.widgets.onPageLeave
import energy.lux.frontend.core.services.localization.LocalizedText
import energy.lux.frontend.domains.lux.subdomains.private_subdomains.components.BlurredModelTeaser
import energy.lux.frontend.domains.lux.widgets.headings.SubHeaderText
import energy.lux.frontend.domains.zenmo.widgets.button.PrimaryButton
import energy.lux.frontend.pages.SiteGlobals
import energy.lux.frontend.protected.Pending
import kotlinx.browser.document
import kotlinx.browser.window
import org.jetbrains.compose.web.attributes.ButtonType
import org.jetbrains.compose.web.attributes.type
import org.jetbrains.compose.web.css.Position
import org.jetbrains.compose.web.css.cssRem
import org.jetbrains.compose.web.dom.*
import org.w3c.dom.HTMLElement
import org.w3c.dom.events.Event

/**
 * Run a model on the LUX Orchestrator and show it on this page.
 *
 * Until the model runs, a blurred screenshot with a message is shown, like [BlurredModelTeaser] on AnyLogic pages.
 * The model starts when the user clicks the start button, and its container is stopped when the user leaves the page
 * or closes the tab. For a private model the user first goes to this website's login page,
 * and when they come back the model starts by itself.
 *
 * @param posterUrl A screenshot of the model. Shown blurred until the model runs, and as a glow behind it.
 * @param title The model's name, shown in the bar above it
 */
@Composable
fun OrchestratorModelEmbed(
    model: OrchestratorModel,
    posterUrl: String,
    title: LocalizedText? = null,
    modifier: Modifier = Modifier,
) {
    val session = remember(model) {
        OrchestratorModelSession(model.modelId, model.versionId, SiteGlobals.ORCHESTRATOR_URL)
    }
    var modelElement by remember { mutableStateOf<HTMLElement?>(null) }

    // Coming back from the login page, which the user went to by starting this model.
    val cameBackFromLogin = remember { window.location.hash == START_MODEL_FRAGMENT }
    LaunchedEffect(modelElement) {
        val element = modelElement ?: return@LaunchedEffect
        if (!cameBackFromLogin || session.status != OrchestratorModelStatus.Idle) return@LaunchedEffect
        // So that reloading the page doesn't start the model again.
        window.history.replaceState(null, "", window.location.pathname + window.location.search)
        session.start(element, goToLoginPage = false)
    }

    // The model starts from the play button, or right after logging in. Here we only stop it when the user leaves.
    DisposableEffect(session) {
        if (AppGlobals.isExporting) return@DisposableEffect onDispose {}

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

    val status = session.status
    val isRunning = status is OrchestratorModelStatus.Running

    // When the model ends while it is fullscreen, show the page again, with the message to start it again.
    LaunchedEffect(isRunning) {
        if (!isRunning && frameElement != null && document.fullscreenElement == frameElement)
            document.exitFullscreen()
    }

    // The model's window is always on the page, because the model needs an element with a size to start in.
    // Until the model runs, the window is hidden under the teaser, which has the page's height.
    Box(
        modifier = Modifier.fillMaxWidth()
            .position(Position.Relative)
    ) {
        Div(
            attrs = OrchestratorEmbedWrapperStyle.toModifier()
                .thenIf(!isRunning, OrchestratorHiddenWindowStyle.toModifier())
                .toAttrs()
        ) {
            Column(modifier = OrchestratorEmbedStyle.toModifier().then(modifier)) {
                Div(
                    attrs = OrchestratorAmbientStyle.toModifier()
                        .backgroundImage(url(posterUrl))
                        .toAttrs()
                )
                Column(modifier = OrchestratorWindowStyle.toModifier()) {
                    ModelTitleBar(
                        title = title,
                        isRunning = isRunning,
                        onFullscreenClick = {
                            frameElement?.requestFullscreen()?.catch { error ->
                                console.warn("Failed to show the model fullscreen", error)
                            }
                        },
                    )
                    Box(
                        modifier = if (isFullscreen) {
                            OrchestratorFullscreenStyle.toModifier()
                        } else {
                            OrchestratorFrameStyle.toModifier()
                        },
                        ref = ref { frameElement = it },
                    ) {
                        Box(
                            modifier = OrchestratorModelMountStyle.toModifier(),
                            ref = ref { modelElement = it },
                        )
                    }
                }
            }
        }
        if (!isRunning) {
            BlurredModelTeaser(imgUrl = posterUrl, alt = title?.en ?: "Model") {
                ModelStatusMessage(
                    // Don't show the start button for the moment before the model starts by itself.
                    status = if (cameBackFromLogin && status == OrchestratorModelStatus.Idle) {
                        OrchestratorModelStatus.Loading
                    } else {
                        status
                    },
                    onStartClick = { modelElement?.let(session::start) },
                    onLogInClick = session::logIn,
                    onStartAgainClick = session::startAgain,
                )
            }
        }
    }
}

@Composable
private fun ModelTitleBar(
    title: LocalizedText?,
    isRunning: Boolean,
    onFullscreenClick: () -> Unit
) {
    Div(attrs = OrchestratorTitleBarStyle.toModifier().toAttrs()) {
        Span(attrs = OrchestratorTitleStyle.toModifier().toAttrs()) {
            if (title != null) LangText(title)
        }
        if (isRunning) {
            Span(attrs = OrchestratorLiveBadgeStyle.toModifier().toAttrs()) {
                Span(attrs = OrchestratorLiveDotStyle.toModifier().toAttrs())
                LangText(en = "Live", nl = "Live")
            }
        }
        // Phones mostly can't show a page element fullscreen. The models are made for desktop anyway.
        if (document.fullscreenEnabled) {
            FullscreenButton(onClick = onFullscreenClick)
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
private fun ModelStatusMessage(
    status: OrchestratorModelStatus,
    onStartClick: () -> Unit,
    onLogInClick: () -> Unit,
    onStartAgainClick: () -> Unit,
) {
    when (status) {
        is OrchestratorModelStatus.Running -> Unit
        OrchestratorModelStatus.Idle -> MessageWithButton(
            enText = "Explore the model yourself.",
            nlText = "Verken het model zelf.",
        ) {
            PrimaryButton(
                enText = "Start simulation",
                nlText = "Start simulatie",
                onClick = { onStartClick() },
            )
        }

        OrchestratorModelStatus.Loading -> Pending()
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
            modifier = Modifier.fillMaxWidth().gap(0.5.cssRem),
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

@Composable
private fun MessageWithButton(
    enText: String,
    nlText: String,
    button: @Composable () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth().gap(1.cssRem),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        SubHeaderText(enText = enText, nlText = nlText)
        button()
    }
}
