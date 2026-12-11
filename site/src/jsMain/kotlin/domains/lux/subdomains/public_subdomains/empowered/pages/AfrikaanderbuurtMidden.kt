package energy.lux.frontend.domains.lux.subdomains.public_subdomains.empowered.pages

import androidx.compose.runtime.Composable
import energy.lux.frontend.core.models.ZenmoTeamMember
import energy.lux.frontend.core.services.localization.localizedUrl
import energy.lux.frontend.domains.lux.core.TwinModelCardItem
import energy.lux.frontend.domains.lux.core.isPrivate
import energy.lux.frontend.domains.lux.core.model.subdomain.empowered
import energy.lux.frontend.domains.lux.subdomains.components.SubdomainModelPage
import energy.lux.frontend.domains.lux.subdomains.components.ZenmoModellerProfileCard
import energy.lux.frontend.domains.lux.subdomains.public_subdomains.empowered.afrikaanderbuurtMiddenMenuItem
import energy.lux.frontend.domains.lux.subdomains.public_subdomains.empowered.empoweredDomain
import energy.lux.frontend.domains.lux.widgets.headings.SubHeaderText
import energy.lux.frontend.domains.zenmo.widgets.orchestrator.OrchestratorModel
import energy.lux.frontend.domains.zenmo.widgets.orchestrator.OrchestratorModelEmbed


val afrikaanderbuurtMiddenModel = TwinModelCardItem(
    label = afrikaanderbuurtMiddenMenuItem.route.label,
    imageUrl = "/lux/images/bronckhorst.jpg",
    url = localizedUrl(empoweredDomain, afrikaanderbuurtMiddenMenuItem.route.path),
    applicationArea = empowered.applicationArea,
    isPrivate = empowered.isPrivate
)

@Composable
fun AfrikaanderbuurtMidden() {
    SubdomainModelPage(
        modelId = afrikaanderbuurtMiddenModel.modelId,
        introContent = {
            SubHeaderText(afrikaanderbuurtMiddenModel.label)
        },
        modelContent = {
            OrchestratorModelEmbed(
                model = OrchestratorModel.EMPOWERED_AFRIKAANDERBUURT_MIDDEN,
                title = afrikaanderbuurtMiddenModel.label,
                posterUrl = afrikaanderbuurtMiddenModel.imageUrl,
            )
        },
        footerContent = {
            ZenmoModellerProfileCard(ZenmoTeamMember.NAUD_LOOMANS)
        },
    )
}
