package energy.lux.frontend.domains.lux.subdomains.public_subdomains.joule4joule.pages.joule4joule

import androidx.compose.runtime.Composable
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.background
import com.varabyte.kobweb.compose.ui.modifiers.fillMaxWidth
import com.varabyte.kobweb.compose.ui.modifiers.gap
import energy.lux.frontend.components.widgets.SectionContainer
import energy.lux.frontend.core.models.ZenmoTeamMember
import energy.lux.frontend.domains.lux.subdomains.components.SubdomainModelPage
import energy.lux.frontend.domains.lux.subdomains.components.ZenmoModellerProfileCard
import energy.lux.frontend.domains.lux.subdomains.public_subdomains.joule4joule.heetenMenuItem
import energy.lux.frontend.domains.lux.subdomains.public_subdomains.joule4joule.pages.heetenModel
import energy.lux.frontend.domains.lux.subdomains.public_subdomains.joule4joule.pages.joule4joule.components.Joule4JouleFinancing
import energy.lux.frontend.domains.lux.subdomains.public_subdomains.joule4joule.pages.joule4joule.components.Joule4JouleHeader
import energy.lux.frontend.domains.lux.subdomains.public_subdomains.joule4joule.pages.joule4joule.components.Joule4JouleStory
import energy.lux.frontend.domains.lux.subdomains.public_subdomains.joule4joule.pages.joule4joule.components.LearnMoreAboutJoule4Joule
import energy.lux.frontend.domains.lux.subdomains.public_subdomains.joule4joule.pages.selwerdModel
import energy.lux.frontend.domains.lux.subdomains.public_subdomains.joule4joule.pages.zandweerdModel
import energy.lux.frontend.domains.lux.subdomains.public_subdomains.joule4joule.selwerdMenuItem
import energy.lux.frontend.domains.lux.subdomains.public_subdomains.joule4joule.zandweerdMenuItem
import energy.lux.frontend.domains.lux.widgets.TwinModelsGrid
import energy.lux.frontend.domains.lux.widgets.headings.SubHeaderText
import energy.lux.frontend.theme.SitePalette
import org.jetbrains.compose.web.css.cssRem
import kotlin.uuid.Uuid

@Composable
fun Joule4JouleIndex() {
    SubdomainModelPage(
        modelId = Uuid.NIL,
        introContent = {
            Joule4JouleHeader()
        },
        modelContent = {
            SectionContainer(
                modifier = Modifier.background(SitePalette.light.overlay)
            ) {
                SubHeaderText(
                    enText = "Explore the models",
                    nlText = "Ontdek de modellen"
                )
                Joule4JouleModels()
            }
        },
        extraContent = {
            Column(
                modifier = Modifier.fillMaxWidth().gap(4.cssRem),
            ) {
                Joule4JouleStory()
                LearnMoreAboutJoule4Joule()
                Joule4JouleFinancing()
            }
        },
        footerContent = {
            ZenmoModellerProfileCard(ZenmoTeamMember.BAS)
        },
    )
}

@Composable
private fun Joule4JouleModels() {
    TwinModelsGrid(
        models = listOf(
            selwerdModel.copy(url = selwerdMenuItem.route.path),
            zandweerdModel.copy(url = zandweerdMenuItem.route.path),
            heetenModel.copy(url = heetenMenuItem.route.path),
        ),
    )
}
