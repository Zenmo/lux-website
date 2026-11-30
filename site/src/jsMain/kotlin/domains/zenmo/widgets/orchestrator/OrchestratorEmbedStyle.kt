package energy.lux.frontend.domains.zenmo.widgets.orchestrator

import com.varabyte.kobweb.compose.css.BoxShadow
import com.varabyte.kobweb.compose.css.Overflow
import com.varabyte.kobweb.compose.css.autoLength
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.compose.css.Cursor
import com.varabyte.kobweb.silk.style.CssStyle
import com.varabyte.kobweb.silk.style.selectors.hover
import energy.lux.frontend.theme.SitePalette
import org.jetbrains.compose.web.css.*

val OrchestratorEmbedWrapperStyle = CssStyle {
    base {
        Modifier
            .width(100.percent)
            .alignSelf(AlignSelf.Stretch)
            .padding(leftRight = 0.5.cssRem)
    }
}

/** The fullscreen button and the model below it. As wide as the page, unless the model would get taller than 80vh. */
val OrchestratorEmbedStyle = CssStyle {
    base {
        Modifier
            .gap(0.5.cssRem)
            .width(100.percent)
            // 80vh tall at an 8:5 ratio is 128vh wide, which leaves room for the site header.
            .maxWidth(128.vh)
            .margin(leftRight = autoLength)
    }
}

/** The model's frame on the page. */
val OrchestratorFrameStyle = CssStyle {
    base {
        Modifier
            .position(Position.Relative)
            .width(100.percent)
            .aspectRatio(8, 5)
            .boxShadow(
                BoxShadow.of(0.px, 4.px, 8.px, 0.px, rgba(0, 0, 0, 0.2f)),
                BoxShadow.of(0.px, 6.px, 20.px, 0.px, rgba(0, 0, 0, 0.19f))
            )
    }
}

/** The model's frame in fullscreen: the whole screen, on white instead of the browser's default black. */
val OrchestratorFullscreenStyle = CssStyle {
    base {
        Modifier
            .position(Position.Relative)
            .fillMaxSize()
            .backgroundColor(SitePalette.light.background)
    }
}

/** "Full screen" text button above the model, on the right. */
val OrchestratorFullscreenButtonStyle = CssStyle {
    base {
        Modifier
            .display(DisplayStyle.Flex)
            .alignItems(AlignItems.Center)
            .gap(0.25.cssRem)
            .padding(topBottom = 0.25.cssRem, leftRight = 0.5.cssRem)
            .border(0.px)
            .borderRadius(0.25.cssRem)
            .backgroundColor(Color.transparent)
            .color(SitePalette.light.primary)
            .fontSize(0.875.cssRem)
            .cursor(Cursor.Pointer)
    }
    hover {
        Modifier.backgroundColor(SitePalette.light.overlay)
    }
}

/** The element the model shows itself in. Compose doesn't put anything in it. */
val OrchestratorModelMountStyle = CssStyle {
    base {
        Modifier
            .fillMaxSize()
            .position(Position.Relative)
            .overflow(Overflow.Auto)
            // Keeps the model's `position: fixed` maps and panels inside this frame instead of covering the page.
            .transform {
                translateZ(0.px)
            }
    }
}
