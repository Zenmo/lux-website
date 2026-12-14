package energy.lux.frontend.domains.lux.subdomains.public_subdomains.joule4joule

import androidx.compose.runtime.Composable
import energy.lux.frontend.components.layouts.PageLayout
import energy.lux.frontend.domains.lux.sections.nav_header.LuxHeader

@Composable
fun Joule4JouleLayout(
    content: @Composable () -> Unit,
) {
    PageLayout(
        header = { LuxHeader(joule4jouleMenuItems) },
        footer = {},
        title = "Joule4Joule",
    ) {
        content()
    }
}
