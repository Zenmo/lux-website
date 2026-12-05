package energy.lux.frontend.domains.lux.subdomains.private_subdomains.regiofoodvalley.pages.regio

import androidx.compose.runtime.Composable
import energy.lux.frontend.domains.zenmo.widgets.orchestrator.OrchestratorModel
import energy.lux.frontend.domains.zenmo.widgets.orchestrator.OrchestratorModelEmbed

@Composable
fun RegioFoodValleyRegioPage() {
    RegioFoodValleyModelPage(
        twin = regioFoodValleyRegio,
        modelContent = {
            OrchestratorModelEmbed(
                model = OrchestratorModel.FOODVALLEY,
                title = regioFoodValleyRegio.label,
                posterUrl = regioFoodValleyRegio.imageUrl,
            )
        },
    )
}
