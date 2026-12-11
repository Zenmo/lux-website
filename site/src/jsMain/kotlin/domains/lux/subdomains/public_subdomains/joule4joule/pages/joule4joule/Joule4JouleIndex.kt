package energy.lux.frontend.domains.lux.subdomains.public_subdomains.joule4joule.pages.joule4joule

import androidx.compose.runtime.Composable
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.fillMaxWidth
import com.varabyte.kobweb.compose.ui.modifiers.gap
import energy.lux.frontend.core.models.ZenmoTeamMember
import energy.lux.frontend.domains.lux.core.model.subdomain.joule4joule
import energy.lux.frontend.domains.lux.subdomains.components.SubdomainModelPage
import energy.lux.frontend.domains.lux.subdomains.components.ZenmoModellerProfileCard
import energy.lux.frontend.domains.lux.subdomains.public_subdomains.joule4joule.pages.joule4joule.components.Joule4JouleFinancing
import energy.lux.frontend.domains.lux.subdomains.public_subdomains.joule4joule.pages.joule4joule.components.Joule4JouleHeader
import energy.lux.frontend.domains.lux.subdomains.public_subdomains.joule4joule.pages.joule4joule.components.Joule4JouleStory
import energy.lux.frontend.domains.lux.subdomains.public_subdomains.joule4joule.pages.joule4joule.components.LearnMoreAboutJoule4Joule
import energy.lux.frontend.domains.zenmo.widgets.orchestrator.OrchestratorModel
import energy.lux.frontend.domains.zenmo.widgets.orchestrator.OrchestratorModelEmbed
import org.jetbrains.compose.web.css.cssRem
import kotlin.uuid.Uuid

/** The model holds Zandweerd, Selwerd and Heeten; users switch between them inside it. */
@Composable
fun Joule4JouleIndex() {
    SubdomainModelPage(
        modelId = Uuid.NIL,
        introContent = {
            Joule4JouleHeader()
        },
        modelContent = {
            OrchestratorModelEmbed(
                model = OrchestratorModel.JOULE4JOULE,
                title = joule4joule.label,
                posterUrl = "/lux/images/joule4joule/j4j_lux.png",
            )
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
