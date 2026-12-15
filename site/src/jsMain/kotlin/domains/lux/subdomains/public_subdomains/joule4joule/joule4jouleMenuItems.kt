package energy.lux.frontend.domains.lux.subdomains.public_subdomains.joule4joule

import energy.lux.frontend.core.models.MenuItem
import energy.lux.frontend.core.models.RoutedMenuItem
import energy.lux.frontend.core.services.localization.LocalizedText
import energy.lux.frontend.domains.lux.core.model.subdomain.joule4joule
import energy.lux.frontend.domains.lux.subdomains.public_subdomains.joule4joule.pages.Heeten
import energy.lux.frontend.domains.lux.subdomains.public_subdomains.joule4joule.pages.Selwerd
import energy.lux.frontend.domains.lux.subdomains.public_subdomains.joule4joule.pages.Zandweerd
import energy.lux.frontend.domains.lux.subdomains.public_subdomains.joule4joule.pages.joule4joule.Joule4JouleIndex

val joule4jouleDomain = joule4joule.fullDomain
val joule4jouleHomeMenuItem: MenuItem.Simple = MenuItem.Simple(
    RoutedMenuItem(
        path = "/",
        label = LocalizedText("Joule4Joule"),
        pageComponent = { Joule4JouleIndex() })
)

val selwerdMenuItem = MenuItem.Simple(
    RoutedMenuItem(
        label = LocalizedText("Selwerd"),
        pageComponent = { Selwerd() })
)

val zandweerdMenuItem = MenuItem.Simple(
    RoutedMenuItem(
        label = LocalizedText("Zandweerd"),
        pageComponent = { Zandweerd() })
)

val heetenMenuItem = MenuItem.Simple(
    RoutedMenuItem(
        label = LocalizedText("Heeten"),
        pageComponent = { Heeten() })
)

val joule4jouleMenuItems = listOf(
    joule4jouleHomeMenuItem,
    selwerdMenuItem,
    zandweerdMenuItem,
    heetenMenuItem,
)
