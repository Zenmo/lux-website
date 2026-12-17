package energy.lux.frontend.domains.lux.subdomains.private_subdomains.regiofoodvalley.pages.regio

import androidx.compose.runtime.Composable
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.fillMaxWidth
import com.varabyte.kobweb.compose.ui.modifiers.gap
import energy.lux.frontend.components.widgets.LangText
import energy.lux.frontend.domains.lux.widgets.headings.HeaderText
import energy.lux.frontend.domains.lux.widgets.headings.SubHeaderText
import energy.lux.frontend.domains.zenmo.widgets.orchestrator.OrchestratorModel
import energy.lux.frontend.domains.zenmo.widgets.orchestrator.OrchestratorModelEmbed
import org.jetbrains.compose.web.css.cssRem
import org.jetbrains.compose.web.dom.Div
import org.jetbrains.compose.web.dom.P

@Composable
fun RegioFoodValleyRegioPage() {
    RegioFoodValleyModelPage(
        twin = regioFoodValleyRegio,
        introContent = {
            Column(
                modifier = Modifier.fillMaxWidth()
                    .gap(1.5.cssRem)
            ) {
                HeaderText(
                    enText = "Energy Twin Regio Foodvalley",
                    nlText = "Energy Twin Regio Foodvalley",
                )
                Div {
                    P {
                        LangText(
                            en = """
                                The regional energy twin brings together the energy scenarios of the municipalities in
                                Regio Foodvalley. Each municipality has drawn up its own scenario in the Energy Transition
                                Model (ETM). We load these scenarios into the regional model, which shows how the plans
                                add up in terms of demand, supply and grid load across the region.
                            """.trimIndent(),
                            nl = """
                                De energy twin op regionaal niveau brengt de energiebeelden van de gemeenten in Regio
                                Foodvalley samen. Elke gemeente heeft een eigen energiebeeld opgesteld in het
                                Energietransitiemodel (ETM). Die beelden laden we in het regiomodel, zodat zichtbaar wordt
                                hoe de plannen samen uitpakken voor vraag, aanbod en netbelasting in de hele regio.
                            """.trimIndent()
                        )
                    }
                    P {
                        LangText(
                            en = """
                                We then work out this picture area by area. The map and the neighbourhood view show where
                                the energy transition is concentrated and where the electricity grid comes under pressure.
                                This gives municipalities, the region and the grid operator a shared basis for discussing
                                choices on space, infrastructure and pace.
                            """.trimIndent(),
                            nl = """
                                Vervolgens werken we het beeld gebiedsgericht uit. Op de kaart en per buurt is te zien
                                waar de verduurzaming zich concentreert en waar het elektriciteitsnet onder druk komt te
                                staan. Zo ontstaat een gedeelde basis voor gesprekken tussen gemeenten, regio en
                                netbeheerder over keuzes in ruimte, infrastructuur en tempo.
                            """.trimIndent()
                        )
                    }
                    P {
                        LangText(
                            en = """
                                An additional focus is the use of flexibility. We explore how much room batteries, smart
                                charging and smart control of heat pumps and business processes can create, and what that
                                means for the grid capacity needed. The two detailed areas then show what this looks 
                                like locally.
                            """.trimIndent(),
                            nl = """
                                Een extra onderdeel is de inzet van flexibiliteit. We verkennen hoeveel ruimte batterijen,
                                slim laden en slimme aansturing van warmtepompen en bedrijfsprocessen kunnen bieden, en
                                wat dat betekent voor de benodigde netcapaciteit. De twee detailgebieden laten 
                                vervolgens zien hoe dat er lokaal uitziet.
                            """.trimIndent()
                        )
                    }
                }
                SubHeaderText(
                    enText = "Explore the model yourself.",
                    nlText = "Verken het model zelf.",
                )
            }
        },
        modelContent = {
            OrchestratorModelEmbed(
                model = OrchestratorModel.FOODVALLEY,
                title = regioFoodValleyRegio.label,
                posterUrl = regioFoodValleyRegio.imageUrl,
            )
        },
    )
}
