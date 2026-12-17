package energy.lux.frontend.domains.lux.subdomains.private_subdomains.regiofoodvalley.pages

import androidx.compose.runtime.Composable
import com.varabyte.kobweb.compose.foundation.layout.Arrangement
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.foundation.layout.Row
import com.varabyte.kobweb.compose.ui.Alignment
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.fillMaxWidth
import com.varabyte.kobweb.compose.ui.modifiers.gap
import energy.lux.frontend.components.widgets.InlineLink
import energy.lux.frontend.components.widgets.LangText
import energy.lux.frontend.core.models.ZenmoTeamMember
import energy.lux.frontend.domains.lux.components.HorizontalLine
import energy.lux.frontend.domains.lux.core.TwinModelCardItem
import energy.lux.frontend.domains.lux.core.isPrivate
import energy.lux.frontend.domains.lux.core.model.subdomain.PrivateSubdomainModel
import energy.lux.frontend.domains.lux.subdomains.components.SubdomainModelPage
import energy.lux.frontend.domains.lux.subdomains.components.ZenmoModellerProfileCard
import energy.lux.frontend.domains.lux.subdomains.private_subdomains.regiofoodvalley.regiofoodvalleyBusinessParksMenuItem
import energy.lux.frontend.domains.lux.subdomains.private_subdomains.regiofoodvalley.regiofoodvalleyNeighbourhoodsMenuItem
import energy.lux.frontend.domains.lux.subdomains.private_subdomains.regiofoodvalley.regiofoodvalleyRegioMenuItem
import energy.lux.frontend.domains.lux.widgets.ModelCard
import energy.lux.frontend.domains.lux.widgets.headings.HeaderText
import org.jetbrains.compose.web.css.cssRem
import org.jetbrains.compose.web.dom.Div
import org.jetbrains.compose.web.dom.P
import org.jetbrains.compose.web.dom.Text
import kotlin.uuid.Uuid

@Composable
fun RegioFoodValleyHomePage() {
    SubdomainModelPage(
        introContent = {
            Column(
                modifier = Modifier.fillMaxWidth()
                    .gap(1.5.cssRem)
            ) {
                HeaderText(
                    enText = "Regio Foodvalley",
                    nlText = "Regio Foodvalley",
                )
                Div {
                    P {
                        LangText(
                            en = """
                                Together with Regio Foodvalley, we are building insight into the future of the regional
                                energy system. We load the energy scenarios drawn up by the municipalities into the Energy
                                Transition Model (ETM) and then into the regional model. This creates one consistent
                                picture of the region, which we then work out area by area on the map and per
                                neighbourhood. We pay particular attention to the use of flexibility and what it can do
                                for grid capacity.
                            """.trimIndent(),
                            nl = """
                                Samen met Regio Foodvalley werken we aan inzicht in de toekomst van het regionale
                                energiesysteem. De energiebeelden die de gemeenten zelf hebben opgesteld, laden we in het
                                Energietransitiemodel (ETM) en vervolgens in het regiomodel. Zo ontstaat één samenhangend
                                beeld van de regio, dat we daarna gebiedsgericht uitwerken op de kaart en per buurt.
                                Daarbij kijken we in het bijzonder naar de inzet van flexibiliteit en wat die kan
                                betekenen voor de netcapaciteit.
                            """.trimIndent()
                        )
                    }
                    P {
                        LangText(
                            en = """
                                The energy twins cover different scales. The regional model shows how the 
                                municipalities' energy scenarios add up for the region as a whole. We also work out two 
                                detailed areas, the Harselaar-Zuid business park and the [neighbourhood name] 
                                residential area. These show what the choices in the energy scenarios mean locally and 
                                where flexibility has the greatest impact.
                            """.trimIndent(),
                            nl = """
                                De energy twins richten zich op verschillende schaalniveaus. Het regiomodel laat zien hoe
                                de energiebeelden van de gemeenten samen uitpakken voor de hele regio. Daarnaast werken 
                                we twee detailgebieden verder uit, namelijk het bedrijventerrein Harselaar-Zuid en de 
                                woonwijk [naam woonwijk]. Daar wordt zichtbaar wat de keuzes uit de energiebeelden 
                                lokaal betekenen en waar flexibiliteit het meeste oplevert.
                            """.trimIndent()
                        )
                    }
                }
            }
        },
        mediaContent = { RegioFoodValleyAreas() },
        modelId = Uuid.NIL,
        modelContent = {},
        extraContent = { GetAccess() },
        footerContent = { ZenmoModellerProfileCard(ZenmoTeamMember.PETER_HOGEVEEN) }
    )
}

@Composable
private fun GetAccess() {
    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        HorizontalLine()
        HeaderText(
            enText = "Get access",
            nlText = "Krijg toegang",
        )
        P {
            LangText(
                en = "The energy twins are available through user accounts.",
                nl = "De energy twins zijn toegankelijk via een gebruikersaccount.",
            )
            Text(" ")
            LangText(
                en = "To request access, send an email to ",
                nl = "Wil je toegang? Stuur dan een e-mail naar ",
            )
            EmailLink(ZenmoTeamMember.PETER_HOGEVEEN)
            LangText(en = " or ", nl = " of ")
            EmailLink(ZenmoTeamMember.ATE)
            Text(".")
        }
    }
}

@Composable
private fun EmailLink(member: ZenmoTeamMember) {
    InlineLink(
        destinationUrl = "mailto:${member.email}",
        enLinkText = member.email,
        nlLinkText = member.email,
    )
}

private val regioFoodValleyAreas = listOf(
    regiofoodvalleyRegioMenuItem,
    regiofoodvalleyBusinessParksMenuItem,
    regiofoodvalleyNeighbourhoodsMenuItem
)

@Composable
private fun RegioFoodValleyAreas() {
    Row(
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.fillMaxWidth()
            .gap(1.5.cssRem)
    ) {
        regioFoodValleyAreas.forEach { area ->
            ModelCard(
                model = TwinModelCardItem(
                    label = area.route.label,
                    url = area.route.url,
                    applicationArea = PrivateSubdomainModel.REGIOFOODVALLEY.applicationArea,
                    imageUrl = PrivateSubdomainModel.REGIOFOODVALLEY.imageUrl,
                    isPrivate = PrivateSubdomainModel.REGIOFOODVALLEY.isPrivate,
                ),
                showLock = PrivateSubdomainModel.REGIOFOODVALLEY.isPrivate
            )
        }
    }
}
