package energy.lux.frontend.domains.lux.subdomains.private_subdomains.h4b

import energy.lux.frontend.core.models.MenuItem
import energy.lux.frontend.core.models.RoutedMenuItem
import energy.lux.frontend.core.services.localization.LocalizedText
import energy.lux.frontend.domains.lux.core.model.subdomain.PrivateSubdomainModel
import energy.lux.frontend.domains.lux.subdomains.private_subdomains.h4b.pages.H4BIndex
import energy.lux.frontend.domains.lux.subdomains.private_subdomains.h4b.pages.Meemortel
import energy.lux.frontend.domains.lux.subdomains.private_subdomains.h4b.pages.RoosendaalWouw

val h4bDomain = PrivateSubdomainModel.H4B.fullDomain
val h4bHomeMenuItem = MenuItem.Simple(
    RoutedMenuItem(
        path = "/",
        label = LocalizedText("Heat4Buildings"),
        pageComponent = { H4BIndex() })
)

val meemortelMenuItem = MenuItem.Simple(
    RoutedMenuItem(
        label = LocalizedText("Meemortel"),
        pageComponent = { Meemortel() })
)

val roosendaalWouwMenuItem = MenuItem.Simple(
    RoutedMenuItem(
        label = LocalizedText("Roosendaal-Wouw"),
        pageComponent = { RoosendaalWouw() })
)

val h4bMenuItems = listOf(
    h4bHomeMenuItem,
    meemortelMenuItem,
    roosendaalWouwMenuItem,
)
