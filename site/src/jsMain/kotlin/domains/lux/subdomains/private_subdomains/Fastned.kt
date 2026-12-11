package energy.lux.frontend.domains.lux.subdomains.private_subdomains

import androidx.compose.runtime.Composable
import energy.lux.frontend.core.models.ZenmoTeamMember
import energy.lux.frontend.domains.lux.components.layout.LuxSubdomainPageLayout
import energy.lux.frontend.domains.lux.core.model.subdomain.PrivateSubdomainModel
import energy.lux.frontend.domains.lux.subdomains.components.SubdomainModelPage
import energy.lux.frontend.domains.lux.subdomains.components.ZenmoModellerProfileCard
import energy.lux.frontend.domains.lux.widgets.headings.HeaderText
import energy.lux.frontend.domains.zenmo.widgets.orchestrator.OrchestratorModel
import energy.lux.frontend.domains.zenmo.widgets.orchestrator.OrchestratorModelEmbed

@Composable
fun Fastned() {
    val fastned = PrivateSubdomainModel.FASTNED
    LuxSubdomainPageLayout(
        title = fastned.label.nl,
    ) {
        SubdomainModelPage(
            modelId = fastned.modelId,
            modelContent = {
                OrchestratorModelEmbed(
                    model = OrchestratorModel.FASTNED,
                    title = fastned.label,
                    posterUrl = fastned.imageUrl,
                )
            },
            introContent = {
                HeaderText(
                    enText = fastned.label.en,
                    nlText = fastned.label.nl,
                )
            },
            footerContent = {
                ZenmoModellerProfileCard(ZenmoTeamMember.PETER_HOGEVEEN)
            },
        )
    }
}
