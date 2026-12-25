package energy.lux.frontend.domains.lux.subdomains.private_subdomains.regiofoodvalley.pages

import androidx.compose.runtime.Composable
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.background
import com.varabyte.kobweb.compose.ui.modifiers.fillMaxWidth
import com.varabyte.kobweb.compose.ui.modifiers.gap
import com.varabyte.kobweb.silk.components.icons.mdi.MdiBatteryChargingFull
import com.varabyte.kobweb.silk.components.icons.mdi.MdiEvStation
import com.varabyte.kobweb.silk.components.icons.mdi.MdiLan
import com.varabyte.kobweb.silk.components.icons.mdi.MdiLayers
import com.varabyte.kobweb.silk.components.layout.SimpleGrid
import com.varabyte.kobweb.silk.components.layout.numColumns
import energy.lux.frontend.components.widgets.LangText
import energy.lux.frontend.components.widgets.SectionContainer
import energy.lux.frontend.core.services.localization.LocalizedText
import energy.lux.frontend.domains.lux.core.toTwinModelCardItem
import energy.lux.frontend.domains.lux.subdomains.components.FeatureItem
import energy.lux.frontend.domains.lux.subdomains.private_subdomains.regiofoodvalley.pages.bedrijventerreinen.regioFoodValleyBusinessParkModels
import energy.lux.frontend.domains.lux.widgets.TwinModelsGrid
import energy.lux.frontend.domains.lux.widgets.headings.HeaderText
import energy.lux.frontend.theme.SitePalette
import org.jetbrains.compose.web.css.cssRem
import org.jetbrains.compose.web.dom.Div
import org.jetbrains.compose.web.dom.P

@Composable
fun RegioFoodValleyBusinessParksPage() {
    SectionContainer {
        Column(
            modifier = Modifier.fillMaxWidth()
                .gap(1.5.cssRem)
        ) {
            HeaderText(
                enText = "Business parks",
                nlText = "Bedrijventerreinen",
            )
            Div {
                P {
                    LangText(
                        en = """
                            A detailed energy twin has been built for the Harselaar-Zuid business park in Barneveld.
                            Each company is modelled with its own grid connection, energy demand and generation. This
                            shows what the developments in the municipality's energy scenario mean for the business
                            park, and where grid connections become a bottleneck.
                        """.trimIndent(),
                        nl = """
                            Voor het bedrijventerrein Harselaar-Zuid in Barneveld is een gedetailleerde energy twin
                            gemaakt. Hierin is elk bedrijf met zijn eigen aansluiting, energieverbruik en opwek
                            gemodelleerd. Zo wordt zichtbaar wat de ontwikkelingen uit het energiebeeld van de gemeente
                            betekenen voor het terrein, en waar de netaansluitingen knellen.
                        """.trimIndent()
                    )
                }
                P {
                    LangText(
                        en = """
                            With the energy twin, we explore how companies can jointly get more out of the existing
                            grid capacity. Examples are sharing locally generated energy, a shared battery, smart
                            charging of company vehicles and a group contract for the grid connection. This gives
                            businesses and the municipality concrete options for dealing with grid congestion.
                        """.trimIndent(),
                        nl = """
                            Met de energy twin verkennen we hoe bedrijven samen meer uit de bestaande netcapaciteit
                            kunnen halen. Denk aan het delen van lokaal opgewekte energie, een gezamenlijke batterij,
                            slim laden van het wagenpark en een groepscontract voor de netaansluiting. Zo krijgen
                            ondernemers en gemeente concreet handelingsperspectief bij netcongestie.
                        """.trimIndent()
                    )
                }
            }
            BusinessParkFeatures()
        }
    }
    SectionContainer(
        modifier = Modifier.background(SitePalette.light.overlay)
    ) {
        HeaderText(
            enText = "Explore the model",
            nlText = "Verken het model",
        )
        TwinModelsGrid(
            models = regioFoodValleyBusinessParkModels.map { it.toTwinModelCardItem() },
        )
    }
}

@Composable
private fun BusinessParkFeatures() {
    SimpleGrid(
        numColumns = numColumns(base = 1, sm = 1, md = 2, lg = 4),
        modifier = Modifier.gap(1.5.cssRem)
    ) {
        FeatureItem(
            text = LocalizedText(
                en = "Local energy exchange",
                nl = "Lokale energie-uitwisseling",
            ),
            icon = { MdiLan() }
        )
        FeatureItem(
            text = LocalizedText(
                en = "Batteries",
                nl = "Batterijen",
            ),
            icon = { MdiBatteryChargingFull() }
        )
        FeatureItem(
            text = LocalizedText(
                en = "Smart charging of electric vehicles",
                nl = "Slim laden van elektrische voertuigen",
            ),
            icon = { MdiEvStation() }
        )
        FeatureItem(
            text = LocalizedText(
                en = "Group contracts for grid connections",
                nl = "Groepscontracten voor netaansluitingen",
            ),
            icon = { MdiLayers() }
        )
    }
}
