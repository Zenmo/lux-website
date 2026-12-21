package energy.lux.frontend.domains.lux.subdomains.private_subdomains.h4b.pages

import androidx.compose.runtime.Composable
import energy.lux.frontend.core.models.ZenmoTeamMember
import energy.lux.frontend.core.services.localization.localizedUrl
import energy.lux.frontend.domains.lux.core.TwinModelCardItem
import energy.lux.frontend.domains.lux.core.isPrivate
import energy.lux.frontend.domains.lux.core.model.subdomain.PrivateSubdomainModel
import energy.lux.frontend.domains.lux.subdomains.components.SubdomainModelPage
import energy.lux.frontend.domains.lux.subdomains.components.ZenmoModellerProfileCard
import energy.lux.frontend.domains.lux.subdomains.private_subdomains.h4b.h4bDomain
import energy.lux.frontend.domains.lux.subdomains.private_subdomains.h4b.meemortelMenuItem
import energy.lux.frontend.domains.lux.widgets.headings.SubHeaderText
import energy.lux.frontend.domains.zenmo.widgets.orchestrator.OrchestratorModel
import energy.lux.frontend.domains.zenmo.widgets.orchestrator.OrchestratorModelEmbed


val meemortelModel = TwinModelCardItem(
    label = meemortelMenuItem.route.label,
    imageUrl = "/lux/images/h4b/meemortel.jpeg",
    url = localizedUrl(h4bDomain, meemortelMenuItem.route.path),
    applicationArea = PrivateSubdomainModel.H4B.applicationArea,
    isPrivate = PrivateSubdomainModel.H4B.isPrivate
)

@Composable
fun Meemortel() {
    SubdomainModelPage(
        modelId = meemortelModel.modelId,
        introContent = {
            SubHeaderText(meemortelModel.label)
        },
        modelContent = {
            OrchestratorModelEmbed(
                model = OrchestratorModel.HEAT4BUILDINGS_MEEMORTEL,
                title = meemortelModel.label,
                posterUrl = meemortelModel.imageUrl,
            )
        },
        footerContent = {
            ZenmoModellerProfileCard(ZenmoTeamMember.BAS)
        },
    )
}
