package energy.lux.frontend.domains.lux.subdomains.private_subdomains.components

import androidx.compose.runtime.Composable
import com.varabyte.kobweb.compose.foundation.layout.Box
import com.varabyte.kobweb.compose.ui.Alignment
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.fillMaxWidth
import com.varabyte.kobweb.compose.ui.modifiers.height
import com.varabyte.kobweb.compose.ui.modifiers.padding
import com.varabyte.kobweb.compose.ui.modifiers.position
import com.varabyte.kobweb.compose.ui.toAttrs
import com.varabyte.kobweb.silk.components.graphics.Image
import com.varabyte.kobweb.silk.style.toModifier
import energy.lux.frontend.components.widgets.ErrorWidget
import energy.lux.frontend.protected.*
import org.jetbrains.compose.web.css.Position
import org.jetbrains.compose.web.css.cssRem
import org.jetbrains.compose.web.css.vh
import org.jetbrains.compose.web.dom.Div
import kotlin.uuid.Uuid

@Composable
fun ModelWrapper(
    imgUrl: String,
    entryPoint: String,
    modelId: Uuid,
    modifier: Modifier = Modifier.padding(topBottom = 3.cssRem)
) {
    ProtectedWrapper(
        entryPoint = entryPoint,
        props = modelId,
        display = { status ->
            if (status is AccessStatus.Success) {
                status.protectedComponent(status.props)
            } else {
                BlurredModelTeaser(imgUrl = imgUrl, alt = "$entryPoint model teaser", modifier = modifier) {
                    when (status) {
                        AccessStatus.Pending -> Pending()
                        AccessStatus.NotLoggedIn -> Login()
                        AccessStatus.NotEnoughPrivileges -> NotEnoughPrivileges(actionContent = {})
                        is AccessStatus.Error -> {
                            ErrorWidget(errorMessage = status.errorMessage, actionContent = {
                                // todo trigger a retry or something
                            })
                        }
                    }
                }
            }
        },
    )
}

/**
 * A model's screenshot, blurred, as wide as the page and 80vh tall, with a dark card on top.
 * Shown in place of a model that isn't running yet, for example while the user has to log in.
 */
@Composable
fun BlurredModelTeaser(
    imgUrl: String,
    alt: String,
    modifier: Modifier = Modifier.padding(topBottom = 3.cssRem),
    cardContent: @Composable () -> Unit,
) {
    Box(
        Modifier
            .fillMaxWidth()
            .position(Position.Relative)
            .height(80.vh).then(modifier),
        contentAlignment = Alignment.Center
    ) {
        Image(
            src = imgUrl,
            alt = alt,
            modifier = BlurModelImageStyle.toModifier()
        )
        Div(ProtectedWrapperStyle.toModifier().toAttrs()) {
            cardContent()
        }
    }
}
