package domains.lux.pages.application_fields.lux_region.components

import androidx.compose.runtime.Composable
import energy.lux.frontend.components.widgets.SectionContainer
import energy.lux.frontend.core.services.localization.LocalizedText
import energy.lux.frontend.domains.lux.widgets.headings.HeaderText
import energy.lux.frontend.domains.zenmo.widgets.orchestrator.OrchestratorModel
import energy.lux.frontend.domains.zenmo.widgets.orchestrator.OrchestratorModelEmbed


@Composable
fun LuxRegionDemoModel() {
    SectionContainer {
        HeaderText(
            enText = "See the dashboard",
            nlText = "Bekijk het dashboard",
        )

        OrchestratorModelEmbed(
            model = OrchestratorModel.LUX_DEMO_REGIO,
            title = LocalizedText(en = "Demo Region", nl = "Demo Regio"),
            posterUrl = "/lux/images/lux_region_hero.png",
        )
    }
}
