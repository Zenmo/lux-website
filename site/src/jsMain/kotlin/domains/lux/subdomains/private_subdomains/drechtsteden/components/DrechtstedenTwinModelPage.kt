package energy.lux.frontend.domains.lux.subdomains.private_subdomains.drechtsteden.components

import androidx.compose.runtime.Composable
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.fillMaxWidth
import com.varabyte.kobweb.compose.ui.modifiers.gap
import energy.lux.frontend.domains.lux.subdomains.components.SubdomainModelPage
import energy.lux.frontend.domains.lux.subdomains.private_subdomains.components.ModelWrapper
import energy.lux.frontend.domains.lux.subdomains.private_subdomains.drechtsteden.DrechtstedenTwinModel
import energy.lux.frontend.domains.lux.subdomains.private_subdomains.drechtsteden.DrechtstedenTwinModelBase
import energy.lux.frontend.domains.lux.subdomains.private_subdomains.drechtsteden.PublicDrechtstedenTwinModel
import energy.lux.frontend.domains.lux.widgets.headings.HeaderText
import energy.lux.frontend.domains.zenmo.widgets.anylogic.AnyLogicEmbed
import energy.lux.frontend.domains.zenmo.widgets.anylogic.anyLogicPublicApiKey
import energy.lux.frontend.domains.zenmo.widgets.orchestrator.OrchestratorModelEmbed
import org.jetbrains.compose.web.css.cssRem

@Composable
fun DrechtstedenTwinModelPage(
    twin: DrechtstedenTwinModelBase,
    introContent: @Composable () -> Unit = {},
    mediaContent: @Composable () -> Unit = {},
    modelContent: @Composable () -> Unit = { DrechtstedenTwinModelEmbed(twin) },
    footerContent: @Composable () -> Unit,
) = SubdomainModelPage(
    modelId = twin.modelId,
    introContent = {
        Column(
            Modifier.fillMaxWidth()
                .gap(1.cssRem)
        ) {
            HeaderText(
                enText = twin.label.en,
                nlText = twin.label.nl,
            )
            introContent()
        }
    },
    modelContent = modelContent,
    mediaContent = mediaContent,
    footerContent = footerContent,
)

@Composable
private fun DrechtstedenTwinModelEmbed(twin: DrechtstedenTwinModelBase) {
    when (twin) {
        is PublicDrechtstedenTwinModel -> {
            AnyLogicEmbed(
                modelId = twin.modelId,
                apiKey = anyLogicPublicApiKey,
            )
        }

        is DrechtstedenTwinModel -> {
            val orchestratorModel = twin.orchestratorModel
            if (orchestratorModel != null) {
                OrchestratorModelEmbed(
                    model = orchestratorModel,
                    title = twin.label,
                    posterUrl = twin.imageUrl,
                )
            } else {
                ModelWrapper(
                    imgUrl = twin.imageUrl,
                    entryPoint = twin.entryPoint,
                    modelId = twin.modelId,
                )
            }
        }
    }
}
