package energy.lux.frontend.domains.lux.pages.application_fields.lux_neighbourhood

import androidx.compose.runtime.Composable
import com.varabyte.kobweb.compose.foundation.layout.Column
import energy.lux.frontend.core.services.localization.LocalizedText
import energy.lux.frontend.domains.lux.core.model.subdomain.bunderbuurten
import energy.lux.frontend.domains.lux.core.model.subdomain.demoNeighbourhoodModel
import energy.lux.frontend.domains.lux.core.model.subdomain.kronenberg
import energy.lux.frontend.domains.lux.core.model.subdomain.loenen
import energy.lux.frontend.domains.lux.core.toTwinModelCardItem
import energy.lux.frontend.domains.lux.pages.application_fields.FieldModels
import energy.lux.frontend.domains.lux.pages.application_fields.LuxApplicationArea
import energy.lux.frontend.domains.lux.pages.application_fields.components.ApplicationAreaVideo
import energy.lux.frontend.domains.lux.pages.application_fields.components.LuxPageDemoSection
import energy.lux.frontend.domains.lux.pages.application_fields.components.PeterContactCard
import energy.lux.frontend.domains.lux.pages.application_fields.lux_neighbourhood.components.LuxNeighbourhoodFacts
import energy.lux.frontend.domains.lux.pages.application_fields.lux_neighbourhood.components.NeighbourhoodHero
import energy.lux.frontend.domains.lux.pages.application_fields.lux_neighbourhood.components.RealDataSimulation
import energy.lux.frontend.domains.lux.pages.application_fields.lux_neighbourhood.components.get_lux_neighbourhood.GetLuxNeighbourhoodSection
import energy.lux.frontend.domains.zenmo.widgets.orchestrator.OrchestratorModel
import energy.lux.frontend.domains.zenmo.widgets.orchestrator.OrchestratorModelEmbed


@Composable
fun LuxNeighbourhood() {
    val applicationArea = LuxApplicationArea.LUX_NEIGHBOURHOOD
    Column {
        NeighbourhoodHero()
        RealDataSimulation()
        // WhatLuxNeighbourhoodSolves() is hidden until there is a fitting version of it.
        LuxNeighbourhoodFacts()
        LuxPageDemoSection(
            applicationArea = applicationArea,
            modelContent = {
                OrchestratorModelEmbed(
                    model = OrchestratorModel.LUX_DEMO_WOONWIJK,
                    title = demoNeighbourhoodModel.label,
                    posterUrl = demoNeighbourhoodModel.imageUrl,
                )
            },
            movieContent = {
                ApplicationAreaVideo(
                    src = "/lux/videos/neighborhoodDemoMovie.mp4",
                    poster = "/lux/images/neighborhoodDemoMoviePoster.png",
                    videoTitle = LocalizedText(
                        en = "Neighbourhood Dashboard",
                        nl = "Woonwijk Dashboard"
                    ),
                )
            },
        )
        GetLuxNeighbourhoodSection()
        FieldModels(
            applicationArea = applicationArea,
            featuredModels = listOf(
                bunderbuurten.toTwinModelCardItem(),
                loenen.toTwinModelCardItem(),
                kronenberg.toTwinModelCardItem(),
            ),
            showMoreModelsLink = true,
        )
        PeterContactCard()
    }
}
