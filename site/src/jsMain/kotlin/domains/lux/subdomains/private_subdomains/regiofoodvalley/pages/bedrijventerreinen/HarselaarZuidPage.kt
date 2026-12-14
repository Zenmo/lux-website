package energy.lux.frontend.domains.lux.subdomains.private_subdomains.regiofoodvalley.pages.bedrijventerreinen

import androidx.compose.runtime.Composable
import energy.lux.frontend.domains.lux.subdomains.private_subdomains.regiofoodvalley.pages.regio.RegioFoodValleyModelPage
import energy.lux.frontend.domains.zenmo.widgets.orchestrator.OrchestratorModel
import energy.lux.frontend.domains.zenmo.widgets.orchestrator.OrchestratorModelEmbed

@Composable
fun HarselaarZuidPage() {
    RegioFoodValleyModelPage(
        twin = harselaarZuid,
        modelContent = {
            OrchestratorModelEmbed(
                model = OrchestratorModel.HARSELAAR_ZUID,
                title = harselaarZuid.label,
                posterUrl = harselaarZuid.imageUrl,
            )
        },
    )
}
