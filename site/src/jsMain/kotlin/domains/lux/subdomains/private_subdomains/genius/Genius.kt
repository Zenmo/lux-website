package energy.lux.frontend.domains.lux.subdomains.private_subdomains.genius

import androidx.compose.runtime.Composable
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.fillMaxWidth
import energy.lux.frontend.components.layouts.PageLayout
import energy.lux.frontend.components.widgets.ImageContent
import energy.lux.frontend.domains.lux.core.model.subdomain.PrivateSubdomainModel
import energy.lux.frontend.domains.lux.subdomains.components.ZenmoModellerProfileCard
import energy.lux.frontend.domains.lux.subdomains.components.SubdomainModelPage
import energy.lux.frontend.domains.lux.subdomains.private_subdomains.genius.components.GeniusHeader
import energy.lux.frontend.domains.lux.subdomains.private_subdomains.genius.components.GeniusIntroTextBlock
import energy.lux.frontend.domains.lux.subdomains.private_subdomains.genius.components.GeniusTextGrid
import energy.lux.frontend.domains.lux.subdomains.private_subdomains.genius.components.PartnerLogos
import energy.lux.frontend.core.models.ZenmoTeamMember
import energy.lux.frontend.domains.zenmo.widgets.orchestrator.OrchestratorModel
import energy.lux.frontend.domains.zenmo.widgets.orchestrator.OrchestratorModelEmbed

@Composable
fun Genius() {
    PageLayout(
        header = { GeniusHeader() },
        footer = {},
        title = "Genius"
    ) {
        SubdomainModelPage(
            modelId = PrivateSubdomainModel.GENIUS.modelId,
            modelContent = {
                OrchestratorModelEmbed(
                    model = OrchestratorModel.GENIUS,
                    title = PrivateSubdomainModel.GENIUS.label,
                    posterUrl = "/lux/images/models/genius.png",
                )
            },
            introContent = { GeniusIntroTextBlock() },
            mediaContent = {
                ImageContent(
                    imageUrl = "/lux/images/afbeelding.jpeg",
                    alt = "genius campus image",
                    modifier = Modifier.fillMaxWidth()
                )
                GeniusTextGrid()
            },
            extraContent = { PartnerLogos() },
            footerContent = { ZenmoModellerProfileCard(ZenmoTeamMember.ATE) },
        )
    }
}