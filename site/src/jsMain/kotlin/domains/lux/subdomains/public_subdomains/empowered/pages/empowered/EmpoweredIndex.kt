package energy.lux.frontend.domains.lux.subdomains.public_subdomains.empowered.pages.empowered

import androidx.compose.runtime.Composable
import energy.lux.frontend.components.widgets.ImageContent
import energy.lux.frontend.domains.lux.core.model.subdomain.empowered
import energy.lux.frontend.domains.lux.subdomains.components.SubdomainModelPage
import energy.lux.frontend.domains.lux.subdomains.components.ZenmoModellerProfileCard
import energy.lux.frontend.domains.lux.subdomains.public_subdomains.empowered.afrikaanderbuurtMiddenMenuItem
import energy.lux.frontend.domains.lux.subdomains.public_subdomains.empowered.nijmegenHengstdalMenuItem
import energy.lux.frontend.domains.lux.subdomains.public_subdomains.empowered.pages.afrikaanderbuurtMiddenModel
import energy.lux.frontend.domains.lux.subdomains.public_subdomains.empowered.pages.empowered.components.EmpoweredHeader
import energy.lux.frontend.domains.lux.subdomains.public_subdomains.empowered.pages.empowered.components.EmpoweredTextGrid
import energy.lux.frontend.domains.lux.subdomains.public_subdomains.empowered.pages.empowered.components.LearnMoreAboutEmpowered
import energy.lux.frontend.domains.lux.subdomains.public_subdomains.empowered.pages.nijmegenHengstdalModel
import energy.lux.frontend.domains.lux.widgets.TwinModelsGrid
import energy.lux.frontend.core.models.ZenmoTeamMember
import kotlin.uuid.Uuid

@Composable
fun EmpoweredIndex() {
    SubdomainModelPage(
        modelId = Uuid.NIL,
        modelContent = {},
        introContent = {
            EmpoweredHeader()
        },
        mediaContent = {
            ImageContent(
                imageUrl = empowered.imageUrl
            )
        },
        extraContent = {
            EmpoweredTextGrid()
            LearnMoreAboutEmpowered()
            EmpoweredModels()
        },
        footerContent = {
            ZenmoModellerProfileCard(ZenmoTeamMember.NAUD_LOOMANS)
        },
    )
}

@Composable
private fun EmpoweredModels() {
    TwinModelsGrid(
        models = listOf(
            afrikaanderbuurtMiddenModel.copy(url = afrikaanderbuurtMiddenMenuItem.route.path),
            nijmegenHengstdalModel.copy(url = nijmegenHengstdalMenuItem.route.path),
        ),
    )
}
