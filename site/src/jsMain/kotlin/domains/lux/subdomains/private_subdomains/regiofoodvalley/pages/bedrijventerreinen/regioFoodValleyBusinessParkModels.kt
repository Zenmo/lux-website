package energy.lux.frontend.domains.lux.subdomains.private_subdomains.regiofoodvalley.pages.bedrijventerreinen

import energy.lux.frontend.core.services.localization.LocalizedText
import energy.lux.frontend.domains.lux.subdomains.private_subdomains.regiofoodvalley.RegioFoodValleyTwinModel
import energy.lux.frontend.domains.lux.subdomains.private_subdomains.regiofoodvalley.regiofoodvalleyBusinessParksMenuItem
import kotlin.uuid.Uuid

val harselaarZuid =
    RegioFoodValleyTwinModel(
        projectPath = "/harselaarzuid",
        areaPath = regiofoodvalleyBusinessParksMenuItem.route.path,
        label = LocalizedText(nl = "Businesspark Harselaarzuid"),
        entryPoint = "",
        modelId = Uuid.NIL,
        imageUrl = "/lux/images/regiofoodvalley/bedrijventerreinen/harselaarzuid.jpg",
        pageComponent = { HarselaarZuidPage() }
    )

val regioFoodValleyBusinessParkModels = listOf(
    harselaarZuid,
)
