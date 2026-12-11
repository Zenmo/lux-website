package energy.lux.frontend.domains.lux.subdomains.public_subdomains.joule4joule.pages.joule4joule.components

import androidx.compose.runtime.Composable
import com.varabyte.kobweb.compose.dom.svg.Polygon
import com.varabyte.kobweb.compose.dom.svg.Svg
import com.varabyte.kobweb.compose.ui.graphics.Color
import org.jetbrains.compose.web.css.cssRem

/** A triangle pointing right, like the bullets on joule4joule.nl. */
@Composable
fun Joule4JouleTriangle(color: Color) {
    Svg(attrs = {
        viewBox(0, 0, 10, 10)
        width(1.cssRem)
        height(1.cssRem)
    }) {
        Polygon {
            points(0 to 0, 10 to 5, 0 to 10)
            fill(color)
        }
    }
}
