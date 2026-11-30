package energy.lux.frontend.domains.zenmo.widgets.orchestrator

import com.varabyte.kobweb.compose.css.BoxShadow
import com.varabyte.kobweb.compose.css.Overflow
import com.varabyte.kobweb.compose.css.autoLength
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.alignSelf
import com.varabyte.kobweb.compose.ui.modifiers.aspectRatio
import com.varabyte.kobweb.compose.ui.modifiers.boxShadow
import com.varabyte.kobweb.compose.ui.modifiers.fillMaxSize
import com.varabyte.kobweb.compose.ui.modifiers.margin
import com.varabyte.kobweb.compose.ui.modifiers.maxHeight
import com.varabyte.kobweb.compose.ui.modifiers.maxWidth
import com.varabyte.kobweb.compose.ui.modifiers.overflow
import com.varabyte.kobweb.compose.ui.modifiers.padding
import com.varabyte.kobweb.compose.ui.modifiers.position
import com.varabyte.kobweb.compose.ui.modifiers.transform
import com.varabyte.kobweb.compose.ui.modifiers.width
import com.varabyte.kobweb.silk.style.CssStyle
import org.jetbrains.compose.web.css.AlignSelf
import org.jetbrains.compose.web.css.Position
import org.jetbrains.compose.web.css.cssRem
import org.jetbrains.compose.web.css.percent
import org.jetbrains.compose.web.css.px
import org.jetbrains.compose.web.css.rgba
import org.jetbrains.compose.web.css.vh

val OrchestratorEmbedWrapperStyle = CssStyle {
    base {
        Modifier
            .width(100.percent)
            .alignSelf(AlignSelf.Stretch)
            .padding(leftRight = 0.5.cssRem)
    }
}

val OrchestratorEmbedStyle = com.varabyte.kobweb.silk.style.CssStyle {
    base {
        Modifier
            .aspectRatio(8, 5)
            .maxWidth(100.percent)
            .maxHeight(80.vh)
            .margin(leftRight = autoLength)
            .boxShadow(
                BoxShadow.of(0.px, 4.px, 8.px, 0.px, rgba(0, 0, 0, 0.2f)),
                BoxShadow.of(0.px, 6.px, 20.px, 0.px, rgba(0, 0, 0, 0.19f))
            )
    }
}

/** The element the model shows itself in. Compose doesn't put anything in it. */
val OrchestratorModelMountStyle = com.varabyte.kobweb.silk.style.CssStyle {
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
