package energy.lux.frontend.domains.lux.subdomains.private_subdomains.regiofoodvalley.pages

import androidx.compose.runtime.Composable
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.fillMaxWidth
import com.varabyte.kobweb.compose.ui.modifiers.gap
import com.varabyte.kobweb.silk.components.icons.mdi.MdiBatteryChargingFull
import com.varabyte.kobweb.silk.components.icons.mdi.MdiElectricCar
import com.varabyte.kobweb.silk.components.icons.mdi.MdiHeatPump
import com.varabyte.kobweb.silk.components.layout.SimpleGrid
import com.varabyte.kobweb.silk.components.layout.numColumns
import energy.lux.frontend.components.widgets.LangText
import energy.lux.frontend.components.widgets.SectionContainer
import energy.lux.frontend.core.services.localization.LocalizedText
import energy.lux.frontend.domains.lux.subdomains.components.FeatureItem
import energy.lux.frontend.domains.lux.widgets.headings.HeaderText
import org.jetbrains.compose.web.css.cssRem
import org.jetbrains.compose.web.dom.Div
import org.jetbrains.compose.web.dom.P

@Composable
fun RegioFoodValleyNeighbourhoodsPage() {
    SectionContainer {
        Column(
            modifier = Modifier.fillMaxWidth()
                .gap(1.5.cssRem)
        ) {
            HeaderText(
                enText = "Residential areas",
                nlText = "Woonwijken",
            )
            Div {
                P {
                    LangText(
                        en = """
                            A detailed energy twin has been built for the [neighbourhood name] residential area. Each
                            home is modelled with options such as insulation, heat pumps, solar panels and electric
                            cars, together with the public charging points in the neighbourhood. This shows what the
                            choices in the municipality's energy scenario mean for the neighbourhood and for the local
                            electricity grid.
                        """.trimIndent(),
                        nl = """
                            Voor de woonwijk [naam woonwijk] is een gedetailleerde energy twin gemaakt. Hierin is elke
                            woning gemodelleerd met verduurzamingsopties zoals isolatie, warmtepompen, zonnepanelen en
                            elektrische auto's, samen met de openbare laadpalen in de wijk. Zo wordt zichtbaar wat de
                            keuzes uit het energiebeeld van de gemeente betekenen voor de wijk en voor het lokale
                            elektriciteitsnet.
                        """.trimIndent()
                    )
                }
                P {
                    LangText(
                        en = """
                            We also explore how flexibility in the neighbourhood can help to prevent or postpone grid
                            congestion. Examples are neighbourhood and home batteries, smart control of (hybrid) heat
                            pumps and smart charging of electric cars. This gives the municipality, the grid operator
                            and residents concrete options for action.
                        """.trimIndent(),
                        nl = """
                            Daarnaast verkennen we hoe flexibiliteit in de wijk kan helpen om netcongestie te voorkomen
                            of uit te stellen. Denk aan buurt- en thuisbatterijen, slimme aansturing van (hybride)
                            warmtepompen en slim laden van elektrische auto's. Zo biedt de energy twin
                            handelingsperspectief voor gemeente, netbeheerder en bewoners.
                        """.trimIndent()
                    )
                }
            }
            NeighbourhoodFeatures()
        }
    }
}

@Composable
private fun NeighbourhoodFeatures() {
    SimpleGrid(
        numColumns = numColumns(base = 1, sm = 1, md = 2, lg = 3),
        modifier = Modifier.gap(1.5.cssRem)
    ) {
        FeatureItem(
            text = LocalizedText(
                en = "Neighbourhood and home batteries",
                nl = "Buurt- en thuisbatterijen",
            ),
            icon = { MdiBatteryChargingFull() }
        )
        FeatureItem(
            text = LocalizedText(
                en = "Smart control of (hybrid) heat pumps",
                nl = "Slimme aansturing van (hybride) warmtepompen",
            ),
            icon = { MdiHeatPump() }
        )
        FeatureItem(
            text = LocalizedText(
                en = "Electric vehicles with smart charging",
                nl = "Elektrische voertuigen met slim laden",
            ),
            icon = { MdiElectricCar() }
        )
    }
}
