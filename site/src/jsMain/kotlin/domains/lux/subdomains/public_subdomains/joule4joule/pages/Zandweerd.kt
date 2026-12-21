package energy.lux.frontend.domains.lux.subdomains.public_subdomains.joule4joule.pages

import androidx.compose.runtime.Composable
import energy.lux.frontend.core.models.ZenmoTeamMember
import energy.lux.frontend.core.services.localization.localizedUrl
import energy.lux.frontend.domains.lux.core.TwinModelCardItem
import energy.lux.frontend.domains.lux.core.isPrivate
import energy.lux.frontend.domains.lux.core.model.subdomain.joule4joule
import energy.lux.frontend.domains.lux.subdomains.components.SubdomainModelPage
import energy.lux.frontend.domains.lux.subdomains.components.ZenmoModellerProfileCard
import energy.lux.frontend.domains.lux.subdomains.public_subdomains.joule4joule.joule4jouleDomain
import energy.lux.frontend.domains.lux.subdomains.public_subdomains.joule4joule.zandweerdMenuItem
import energy.lux.frontend.domains.lux.widgets.headings.SubHeaderText
import energy.lux.frontend.domains.zenmo.widgets.orchestrator.OrchestratorModel
import energy.lux.frontend.domains.zenmo.widgets.orchestrator.OrchestratorModelEmbed


val zandweerdModel = TwinModelCardItem(
    label = zandweerdMenuItem.route.label,
    imageUrl = "/lux/images/joule4joule/zandweerd.jpeg",
    url = localizedUrl(joule4jouleDomain, zandweerdMenuItem.route.path),
    applicationArea = joule4joule.applicationArea,
    isPrivate = joule4joule.isPrivate
)

@Composable
fun Zandweerd() {
    SubdomainModelPage(
        modelId = zandweerdModel.modelId,
        introContent = {
            SubHeaderText(zandweerdModel.label)
        },
        modelContent = {
            OrchestratorModelEmbed(
                model = OrchestratorModel.JOULE4JOULE_ZANDWEERD,
                title = zandweerdModel.label,
                posterUrl = zandweerdModel.imageUrl,
            )
        },
        footerContent = {
            ZenmoModellerProfileCard(ZenmoTeamMember.BAS)
        },
    )
}
