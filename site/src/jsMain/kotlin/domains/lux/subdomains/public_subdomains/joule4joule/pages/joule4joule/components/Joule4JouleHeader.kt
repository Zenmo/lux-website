package energy.lux.frontend.domains.lux.subdomains.public_subdomains.joule4joule.pages.joule4joule.components

import androidx.compose.runtime.Composable
import com.varabyte.kobweb.compose.foundation.layout.Box
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.ui.Alignment
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.silk.components.graphics.Image
import com.varabyte.kobweb.silk.components.layout.SimpleGrid
import com.varabyte.kobweb.silk.components.layout.numColumns
import energy.lux.frontend.components.widgets.LangText
import energy.lux.frontend.domains.lux.widgets.headings.HeaderText
import org.jetbrains.compose.web.css.AlignItems
import org.jetbrains.compose.web.css.cssRem
import org.jetbrains.compose.web.dom.P

@Composable
fun Joule4JouleHeader() {
    SimpleGrid(
        numColumns = numColumns(base = 1, lg = 2),
        modifier = Modifier.fillMaxWidth()
            .columnGap(3.cssRem)
            .rowGap(2.cssRem)
            .alignItems(AlignItems.Center),
    ) {
        Column {
            HeaderText(
                enText = "Joule4Joule",
                nlText = "Joule4Joule",
            )
            P {
                LangText(
                    en = """
                        Joule4Joule is an innovation project in which municipalities, housing associations, energy
                        cooperatives, and grid operators collaborate on neighbourhood energy systems that keep the
                        generation, storage, and consumption of heat, cold, and electricity in balance at a local
                        level. The project aims to make sustainable and affordable energy accessible to everyone,
                        without exceeding the capacity limits of the electricity grid.
                    """.trimIndent(),
                    nl = """
                        Joule4Joule is een innovatieproject waarin gemeenten, woningcorporaties, energiecoöperaties
                        en netbeheerders samenwerken aan wijkenergiesystemen die opwek, opslag en verbruik van
                        warmte, koude en elektriciteit lokaal in balans houden. Het doel van het project is om
                        duurzame en betaalbare energie voor iedereen mogelijk te maken, zonder de grenzen van het
                        elektriciteitsnet te overschrijden.
                    """.trimIndent(),
                )
            }
        }
        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center,
        ) {
            Image(
                src = "/lux/images/joule4joule/logo-joule4joule.svg",
                description = "Joule4Joule logo",
                modifier = Modifier.maxHeight(16.cssRem),
            )
        }
    }
}
