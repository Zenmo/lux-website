package energy.lux.frontend.domains.lux.subdomains.private_subdomains.oss

import androidx.compose.runtime.Composable
import energy.lux.frontend.core.models.ZenmoTeamMember
import energy.lux.frontend.domains.lux.subdomains.components.SubdomainModelPage
import energy.lux.frontend.domains.lux.subdomains.components.ZenmoModellerProfileCard
import energy.lux.frontend.domains.lux.widgets.headings.HeaderText
import energy.lux.frontend.domains.zenmo.widgets.orchestrator.OrchestratorModelEmbed

@Composable
fun OssTwinModelPage(
    twin: OssTwinModel,
    introContent: @Composable () -> Unit = {},
) = SubdomainModelPage(
    modelId = twin.modelId,
    introContent = {
        HeaderText(
            enText = twin.label.en,
            nlText = twin.label.nl,
        )
        introContent()
    },
    modelContent = {
        OrchestratorModelEmbed(
            model = twin.orchestratorModel,
            title = twin.label,
            posterUrl = twin.imageUrl,
        )
    },
    footerContent = { ZenmoModellerProfileCard(ZenmoTeamMember.ATE) },
)
