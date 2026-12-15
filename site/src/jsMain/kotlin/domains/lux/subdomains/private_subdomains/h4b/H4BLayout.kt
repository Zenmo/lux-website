package energy.lux.frontend.domains.lux.subdomains.private_subdomains.h4b

import androidx.compose.runtime.Composable
import energy.lux.frontend.components.layouts.PageLayout
import energy.lux.frontend.domains.lux.sections.nav_header.LuxHeader

@Composable
fun H4BLayout(
    content: @Composable () -> Unit,
) {
    PageLayout(
        header = { LuxHeader(h4bMenuItems) },
        footer = {},
        title = "Heat4Buildings",
    ) {
        content()
    }
}
