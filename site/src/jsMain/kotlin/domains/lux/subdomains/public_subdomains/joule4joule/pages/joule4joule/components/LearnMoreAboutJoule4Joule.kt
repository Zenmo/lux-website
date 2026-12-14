package energy.lux.frontend.domains.lux.subdomains.public_subdomains.joule4joule.pages.joule4joule.components

import androidx.compose.runtime.Composable
import com.varabyte.kobweb.compose.css.TextTransform
import com.varabyte.kobweb.compose.foundation.layout.Arrangement
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.foundation.layout.Row
import com.varabyte.kobweb.compose.ui.Alignment
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.graphics.Colors
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.compose.ui.toAttrs
import com.varabyte.kobweb.silk.components.icons.mdi.MdiOpenInNew
import com.varabyte.kobweb.silk.style.toModifier
import energy.lux.frontend.components.widgets.InlineLink
import energy.lux.frontend.components.widgets.LangText
import energy.lux.frontend.domains.lux.components.HorizontalLine
import energy.lux.frontend.domains.lux.styles.DeEmphasizedTextStyle
import energy.lux.frontend.domains.lux.subdomains.public_subdomains.empowered.pages.empowered.components.LearnMoreStyle
import energy.lux.frontend.domains.lux.widgets.headings.SubHeaderText
import energy.lux.frontend.theme.styles.LuxCornerRadius
import energy.lux.frontend.theme.styles.luxBorderRadius
import org.jetbrains.compose.web.css.cssRem
import org.jetbrains.compose.web.dom.P
import org.jetbrains.compose.web.dom.Span

@Composable
fun LearnMoreAboutJoule4Joule() {
    Column(
        Modifier.fillMaxWidth()
            .gap(1.cssRem),
    ) {
        HorizontalLine()
        SubHeaderText(
            enText = "More information",
            nlText = "Meer informatie",
            modifier = Modifier
                .textTransform(TextTransform.Uppercase)
        )
        Span(
            DeEmphasizedTextStyle.toModifier().toAttrs()
        ) {
            LangText(
                en = "For more information, see:",
                nl = "Voor meer informatie, zie:",
            )
        }

        Row(
            horizontalArrangement = Arrangement.Center,
            modifier = LearnMoreStyle.toModifier()
        ) {
            InlineLink(
                destinationUrl = "https://www.joule4joule.nl/",
                enLinkText = "Joule4Joule project website",
                nlLinkText = "Joule4Joule projectwebsite",
            )
            MdiOpenInNew()
        }
    }
}

@Composable
fun Joule4JouleFinancing() {
    Column(
        Modifier.fillMaxWidth()
            .gap(0.5.cssRem)
            .padding(2.cssRem)
            .backgroundColor(Joule4JouleColors.navy)
            .color(Colors.White)
            .luxBorderRadius(LuxCornerRadius.xl),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.gap(0.75.cssRem),
        ) {
            Joule4JouleTriangle(Joule4JouleColors.yellow)
            SubHeaderText(
                enText = "Financing",
                nlText = "Financiering",
                modifier = Modifier
                    .textTransform(TextTransform.Uppercase)
            )
        }
        P {
            LangText(
                en = """
                    This project is carried out with the Topsector Energy MOOI grant from the Ministry of Climate and
                    Green Growth and the Ministry of Economic Affairs, administered by the Netherlands Enterprise Agency
                    (RVO).
                """.trimIndent(),
                nl = """
                    Dit project wordt uitgevoerd met de Topsector Energie MOOI-subsidie van het Ministerie van Klimaat en
                    Groene Groei en het Ministerie van Economische Zaken, uitgevoerd door Rijksdienst voor Ondernemend
                    Nederland.
                """.trimIndent(),
            )
        }
    }
}
