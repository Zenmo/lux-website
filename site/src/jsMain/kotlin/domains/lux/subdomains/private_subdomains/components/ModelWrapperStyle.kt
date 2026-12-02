package energy.lux.frontend.domains.lux.subdomains.private_subdomains.components

import com.varabyte.kobweb.compose.css.BoxSizing
import com.varabyte.kobweb.compose.css.ObjectFit
import com.varabyte.kobweb.compose.css.functions.blur
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.graphics.Colors
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.compose.ui.styleModifier
import com.varabyte.kobweb.compose.ui.thenIf
import com.varabyte.kobweb.silk.style.CssStyle
import com.varabyte.kobweb.silk.style.base
import com.varabyte.kobweb.silk.style.breakpoint.Breakpoint
import energy.lux.frontend.theme.isZenmoDomain
import energy.lux.frontend.theme.styles.LuxCornerRadius
import energy.lux.frontend.theme.styles.luxBorderRadius
import org.jetbrains.compose.web.css.*

val ProtectedWrapperStyle = CssStyle {
    base {
        Modifier
            .backgroundColor(rgba(0, 0, 0, 0.4f))
            .thenIf(!isZenmoDomain, Modifier.luxBorderRadius(LuxCornerRadius.lg))
            .color(Colors.White)
            .position(Position.Absolute)
            .top(50.percent)
            .left(50.percent)
            .transform { translate((-50).percent, (-50).percent) }
            .padding(topBottom = 20.px, leftRight = 10.px)
    }
    Breakpoint.ZERO {
        Modifier.width(95.percent)
    }

    Breakpoint.SM {
        Modifier.width(95.percent)
    }

    Breakpoint.MD {
        Modifier.width(60.percent)
    }

    Breakpoint.LG {
        Modifier.width(40.percent)
    }

    Breakpoint.XL {
        Modifier.width(40.percent)
    }
}

val BlurModelImageStyle = CssStyle.base {
    Modifier
        .boxSizing(BoxSizing.BorderBox)
        .filter(blur(10.px))
        .styleModifier { property("-webkit-filter", "blur(10px)") }
        .fillMaxWidth()
        .fillMaxHeight()
        .objectFit(ObjectFit.Cover)
}

val ModelWrapperStyle = CssStyle.base {
    Modifier
        .justifyContent(JustifyContent.Center)
        .position(Position.Relative)
        .height(80.vh)
        .padding(bottom = 3.cssRem)
}
