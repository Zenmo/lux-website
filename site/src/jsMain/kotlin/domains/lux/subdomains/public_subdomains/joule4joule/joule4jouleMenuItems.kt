package energy.lux.frontend.domains.lux.subdomains.public_subdomains.joule4joule

import energy.lux.frontend.core.models.MenuItem
import energy.lux.frontend.core.models.RoutedMenuItem
import energy.lux.frontend.core.services.localization.LocalizedText
import energy.lux.frontend.domains.lux.subdomains.public_subdomains.joule4joule.pages.joule4joule.Joule4JouleIndex

/**
 * One page for now. Zandweerd, Selwerd and Heeten get pages of their own once the orchestrator
 * can tell the model which neighbourhood to open.
 */
val joule4jouleHomeMenuItem: MenuItem.Simple = MenuItem.Simple(
    RoutedMenuItem(
        path = "/",
        label = LocalizedText("Joule4Joule"),
        pageComponent = { Joule4JouleIndex() })
)

val joule4jouleMenuItems = listOf(
    joule4jouleHomeMenuItem,
)
