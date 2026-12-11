package energy.lux.frontend.domains.lux.subdomains.private_subdomains.regiofoodvalley.pages

import androidx.compose.runtime.Composable
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.background
import energy.lux.frontend.components.widgets.SectionContainer
import energy.lux.frontend.domains.lux.core.toTwinModelCardItem
import energy.lux.frontend.domains.lux.subdomains.private_subdomains.regiofoodvalley.pages.bedrijventerreinen.regioFoodValleyBusinessParkModels
import energy.lux.frontend.domains.lux.subdomains.private_subdomains.regiofoodvalley.regiofoodvalleyBusinessParksMenuItem
import energy.lux.frontend.domains.lux.widgets.TwinModelsGrid
import energy.lux.frontend.domains.lux.widgets.headings.HeaderText
import energy.lux.frontend.theme.SitePalette

@Composable
fun RegioFoodValleyBusinessParksPage() {
    SectionContainer{
        HeaderText(regiofoodvalleyBusinessParksMenuItem.route.label)
    }
    SectionContainer(
        modifier = Modifier.background(SitePalette.light.overlay)
    ) {
        TwinModelsGrid(
            models = regioFoodValleyBusinessParkModels.map { it.toTwinModelCardItem() },
        )
    }
}
