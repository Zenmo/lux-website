package energy.lux.frontend.domains.lux.subdomains.public_subdomains.joule4joule.pages.joule4joule.components

import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.order
import com.varabyte.kobweb.silk.style.CssStyle
import com.varabyte.kobweb.silk.style.breakpoint.Breakpoint

/** On wide screens, puts the image left of the text. On small screens the text always comes first. */
val Joule4JouleImageFirstStyle = CssStyle {
    Breakpoint.LG {
        Modifier.order(-1)
    }
}
