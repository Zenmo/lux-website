package energy.lux.frontend.domains.lux.subdomains.public_subdomains.joule4joule.pages.joule4joule.components

import androidx.compose.runtime.Composable
import com.varabyte.kobweb.compose.css.ObjectFit
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.foundation.layout.Row
import com.varabyte.kobweb.compose.ui.Alignment
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.graphics.Color
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.compose.ui.thenIf
import com.varabyte.kobweb.silk.components.graphics.Image
import com.varabyte.kobweb.silk.components.layout.SimpleGrid
import com.varabyte.kobweb.silk.components.layout.numColumns
import com.varabyte.kobweb.silk.style.toModifier
import energy.lux.frontend.components.widgets.LangText
import energy.lux.frontend.core.services.localization.LocalizedText
import energy.lux.frontend.domains.lux.widgets.headings.SubHeaderText
import energy.lux.frontend.theme.styles.LuxCornerRadius
import energy.lux.frontend.theme.styles.luxBorderRadius
import org.jetbrains.compose.web.css.AlignItems
import org.jetbrains.compose.web.css.cssRem
import org.jetbrains.compose.web.dom.P

private class StoryBlock(
    val title: LocalizedText,
    val text: LocalizedText,
    val imageUrl: String,
    val imageDescription: String,
    val color: Color,
)

private val storyBlocks = listOf(
    StoryBlock(
        title = LocalizedText(
            en = "01 — Project context",
            nl = "01 — Projectcontext",
        ),
        text = LocalizedText(
            en = """
                New energy and heating legislation provides energy communities with greater scope to share locally
                generated electricity and heat, while the phasing out of the net-metering scheme is changing the
                economic equation for solar energy. At the same time, surpluses of solar-generated electricity place a
                strain on the power grid. Neighbourhoods that store such surpluses, for instance by using them to
                generate heat, keep the value within the local area while simultaneously easing the burden on the grid.
            """.trimIndent(),
            nl = """
                De nieuwe energie- en warmtewetgeving geeft energiegemeenschappen meer ruimte om lokaal opgewekte stroom
                en warmte te delen, terwijl het einde van de salderingsregeling de rekensom voor zonne-energie
                verandert. Tegelijkertijd belasten overschotten aan zonnestroom het elektriciteitsnet. Wijken die zulke
                overschotten opslaan en bijvoorbeeld inzetten voor warmte, houden de opbrengst in de wijk en ontlasten
                het net.
            """.trimIndent(),
        ),
        imageUrl = "/lux/images/joule4joule/huizen-met-zonnepanelen.jpeg",
        imageDescription = "Houses with solar panels",
        color = Joule4JouleColors.orange,
    ),
    StoryBlock(
        title = LocalizedText(
            en = "02 — Approach and pilots",
            nl = "02 — Aanpak en pilots",
        ),
        text = LocalizedText(
            en = """
                The project explores the requirements for a future-proof energy system at the neighbourhood level: this
                includes technologies such as seasonal storage, heat networks, and smart management systems, as well as
                collaboration, financing, the role of residents, and appropriate policy. The core principle is that as
                much locally generated energy as possible should be consumed within the neighbourhood itself. These
                solutions are being tested through four pilot projects.
            """.trimIndent(),
            nl = """
                Het project werkt uit wat een toekomstbestendig energiesysteem op wijkniveau nodig heeft: techniek zoals
                seizoensopslag, warmtenetten en slimme sturing, maar ook samenwerking, financiering, de rol van bewoners
                en passend beleid. Uitgangspunt is dat zoveel mogelijk lokaal opgewekte energie ook in de wijk zelf
                wordt gebruikt. De oplossingen worden beproefd in vier pilots.
            """.trimIndent(),
        ),
        imageUrl = "/lux/images/joule4joule/warmtebuizen.jpeg",
        imageDescription = "Heat network pipes",
        color = Joule4JouleColors.blue,
    ),
    StoryBlock(
        title = LocalizedText(
            en = "03 — LUX energy twin and DesignToolKit",
            nl = "03 — LUX energy twin en DesignToolKit",
        ),
        text = LocalizedText(
            en = """
                Zenmo is a partner in the project and, within the System Design theme, is developing the open-source LUX
                energy twin. This digital twin will be integrated with TNO's DesignToolKit to facilitate the preliminary
                design of neighbourhood energy systems with the lowest possible societal costs.
            """.trimIndent(),
            nl = """
                Zenmo is partner in het project en ontwikkelt binnen het thema Systeemontwerp de open-source LUX energy
                twin. Deze digital twin wordt gekoppeld aan de DesignToolKit van TNO, voor het schetsontwerp van
                wijkenergiesystemen met zo laag mogelijke maatschappelijke kosten.
            """.trimIndent(),
        ),
        imageUrl = "/lux/images/joule4joule/j4j.png",
        imageDescription = "Residents in a neighbourhood",
        color = Joule4JouleColors.yellow,
    ),
    StoryBlock(
        title = LocalizedText(
            en = "04 — From model to practice",
            nl = "04 — Van model naar praktijk",
        ),
        text = LocalizedText(
            en = """
                The linked tools are being developed in direct conjunction with the pilots, ensuring that the solutions
                are both techno-economically feasible and practical for residents and managers. User experiences and
                feedback are incorporated back into the LUX energy twin.
            """.trimIndent(),
            nl = """
                De gekoppelde tools worden ontwikkeld in directe samenhang met de pilots, zodat de oplossingen
                techno-economisch haalbaar zijn én bruikbaar voor bewoners en beheerders. Ervaringen en feedback van
                gebruikers worden teruggekoppeld en verwerkt in de LUX energy twin.
            """.trimIndent(),
        ),
        imageUrl = "/lux/images/joule4joule/samenwerking.jpeg",
        imageDescription = "A meeting where people vote with green cards",
        color = Joule4JouleColors.green,
    ),
)

/** The four numbered blocks, each beside an image, alternating sides. */
@Composable
fun Joule4JouleStory() {
    Column(
        modifier = Modifier.fillMaxWidth().gap(4.cssRem),
    ) {
        storyBlocks.forEachIndexed { index, block ->
            StoryRow(block, imageFirst = index % 2 == 1)
        }
    }
}

@Composable
private fun StoryRow(block: StoryBlock, imageFirst: Boolean) {
    SimpleGrid(
        numColumns = numColumns(base = 1, lg = 2),
        modifier = Modifier.fillMaxWidth()
            .columnGap(3.cssRem)
            .rowGap(1.5.cssRem)
            .alignItems(AlignItems.Center),
    ) {
        Column {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.gap(0.75.cssRem),
            ) {
                Joule4JouleTriangle(block.color)
                SubHeaderText(block.title)
            }
            P {
                LangText(block.text)
            }
        }
        Image(
            src = block.imageUrl,
            description = block.imageDescription,
            modifier = Modifier
                .thenIf(imageFirst, Joule4JouleImageFirstStyle.toModifier())
                .fillMaxWidth()
                .aspectRatio(4, 3)
                .objectFit(ObjectFit.Cover)
                .luxBorderRadius(LuxCornerRadius.xl),
        )
    }
}
