package energy.lux.frontend.domains.zenmo.widgets.orchestrator

import com.varabyte.kobweb.compose.css.*
import com.varabyte.kobweb.compose.css.functions.blur
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.silk.style.CssStyle
import com.varabyte.kobweb.silk.style.selectors.hover
import energy.lux.frontend.theme.SitePalette
import energy.lux.frontend.theme.styles.LuxCornerRadius
import energy.lux.frontend.theme.styles.luxBorderRadius
import org.jetbrains.compose.web.css.*
import org.jetbrains.compose.web.css.AlignItems
import org.jetbrains.compose.web.css.AlignSelf

val OrchestratorEmbedWrapperStyle = CssStyle {
    base {
        Modifier
            .width(100.percent)
            .alignSelf(AlignSelf.Stretch)
            .padding(leftRight = 0.5.cssRem)
            // The ambient glow may spread past the sides of the page. Clip it there, so the page doesn't scroll sideways.
            .overflow { x(Overflow.Clip) }
    }
}

/** The fullscreen button and the model below it. As wide as the page, unless the model would get taller than 80vh. */
val OrchestratorEmbedStyle = CssStyle {
    base {
        Modifier
            .gap(0.5.cssRem)
            .width(100.percent)
            // 80vh tall at an 8:5 ratio is 128vh wide, which leaves room for the site header.
            .maxWidth(128.vh)
            .margin(leftRight = autoLength)
            .position(Position.Relative)
            // Keeps the ambient glow's negative z-index inside this element, so it stays above the page background.
            .isolation(Isolation.Isolate)
    }
}

/** A big, blurred, faint copy of the model's screenshot behind the window, glowing out past its edges. */
val OrchestratorAmbientStyle = CssStyle {
    base {
        Modifier
            .position(Position.Absolute)
            .top((-2).cssRem)
            .bottom((-2).cssRem)
            .left((-3).cssRem)
            .right((-3).cssRem)
            .zIndex(-1)
            .background {
                size(BackgroundSize.Cover)
                position(CSSPosition.Center)
            }
            .filter(blur(60.px))
            .opacity(0.45)
            .pointerEvents(PointerEvents.None)
    }
}

/** The title bar and the frame together: one window with the LUX corner and a shadow. */
val OrchestratorWindowStyle = CssStyle {
    base {
        Modifier
            .width(100.percent)
            .luxBorderRadius(LuxCornerRadius.lg)
            .overflow(Overflow.Hidden)
            .backgroundColor(SitePalette.light.background)
            .boxShadow(
                BoxShadow.of(0.px, 4.px, 8.px, 0.px, rgba(0, 0, 0, 0.2f)),
                BoxShadow.of(0.px, 6.px, 20.px, 0.px, rgba(0, 0, 0, 0.19f))
            )
    }
}

/** Bar above the model with its name, whether it runs, and the fullscreen button. */
val OrchestratorTitleBarStyle = CssStyle {
    base {
        Modifier
            .width(100.percent)
            .display(DisplayStyle.Flex)
            .alignItems(AlignItems.Center)
            .gap(0.75.cssRem)
            .padding(topBottom = 0.375.cssRem, leftRight = 0.75.cssRem)
            .backgroundColor(SitePalette.light.overlay)
            .borderBottom(1.px, LineStyle.Solid, rgba(0, 0, 0, 0.08f))
            .fontSize(0.875.cssRem)
            .color(SitePalette.light.onBackground)
    }
}

val OrchestratorTitleStyle = CssStyle {
    base {
        Modifier
            .fontWeight(FontWeight.SemiBold)
            .flexGrow(1)
            .overflow(Overflow.Hidden)
            .whiteSpace(WhiteSpace.NoWrap)
            .textOverflow(TextOverflow.Ellipsis)
    }
}

/** "● Live" while the model runs. */
val OrchestratorLiveBadgeStyle = CssStyle {
    base {
        Modifier
            .display(DisplayStyle.Flex)
            .alignItems(AlignItems.Center)
            .gap(0.375.cssRem)
            .fontSize(0.75.cssRem)
            .fontWeight(FontWeight.SemiBold)
            .color(SitePalette.light.luxSpecificColorHues.luxGreen)
            .textTransform(TextTransform.Uppercase)
    }
}

val OrchestratorLiveDotStyle = CssStyle {
    base {
        Modifier
            .size(0.5.cssRem)
            .borderRadius(50.percent)
            .backgroundColor(SitePalette.light.luxSpecificColorHues.luxGreen)
            .boxShadow(BoxShadow.of(0.px, 0.px, 0.px, 3.px, rgba(40, 167, 69, 0.25f)))
    }
}

/** The model's window while it doesn't run: still laid out, so the model can start in it, but not visible. */
val OrchestratorHiddenWindowStyle = CssStyle {
    base {
        Modifier
            .position(Position.Absolute)
            .top(0.px)
            .left(0.px)
            .visibility(Visibility.Hidden)
            .pointerEvents(PointerEvents.None)
    }
}

/** The model's frame on the page. */
val OrchestratorFrameStyle = CssStyle {
    base {
        Modifier
            .position(Position.Relative)
            .width(100.percent)
            .aspectRatio(8, 5)
            .overflow(Overflow.Hidden)
    }
}

/** The model's frame in fullscreen: the whole screen, on white instead of the browser's default black. */
val OrchestratorFullscreenStyle = CssStyle {
    base {
        Modifier
            .position(Position.Relative)
            .fillMaxSize()
            .backgroundColor(SitePalette.light.background)
    }
}

/** "Full screen" text button in the title bar, on the right. */
val OrchestratorFullscreenButtonStyle = CssStyle {
    base {
        Modifier
            .display(DisplayStyle.Flex)
            .alignItems(AlignItems.Center)
            .gap(0.25.cssRem)
            .padding(topBottom = 0.25.cssRem, leftRight = 0.5.cssRem)
            .border(0.px)
            .borderRadius(0.25.cssRem)
            .backgroundColor(Color.transparent)
            .color(SitePalette.light.primary)
            .fontSize(0.875.cssRem)
            .cursor(Cursor.Pointer)
    }
    hover {
        Modifier.backgroundColor(rgba(0, 0, 0, 0.06f))
    }
}

/** The element the model shows itself in. Compose doesn't put anything in it. */
val OrchestratorModelMountStyle = CssStyle {
    base {
        Modifier
            .fillMaxSize()
            .position(Position.Relative)
            .overflow(Overflow.Auto)
            // Keeps the model's `position: fixed` maps and panels inside this frame instead of covering the page.
            .transform {
                translateZ(0.px)
            }
    }
}
