package energy.lux.frontend.domains.lux.subdomains.private_subdomains.h4b

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import com.varabyte.kobweb.navigation.BasePath
import com.varabyte.kobweb.navigation.UpdateHistoryMode
import com.varabyte.kobweb.navigation.remove
import com.varabyte.kobweb.silk.defer.DeferringHost
import energy.lux.frontend.core.models.asRoutes
import energy.lux.frontend.domains.lux.core.createLuxRouter
import energy.lux.frontend.domains.lux.pages.registerRoutesOfMenu
import kotlinx.browser.window

@Composable
fun H4BRouting() {
    val router = remember {
        createLuxRouter {
            registerRoutesOfMenu(
                routes = h4bMenuItems.asRoutes(),
                layoutWrapper = { _, content -> H4BLayout { content() } }
            )
        }
    }

    router.tryRoutingTo(
        BasePath.remove(window.location.href.removePrefix(window.origin)),
        UpdateHistoryMode.REPLACE
    )
    router.renderActivePage { DeferringHost { it() } }
}
