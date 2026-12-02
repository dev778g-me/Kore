package com.dev.kore.components.popover

import androidx.compose.animation.core.FastOutLinearInEasing
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.MutableTransitionState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.rememberTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.takeOrElse
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.PointerEventType
import androidx.compose.ui.input.pointer.PointerType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.paneTitle
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntRect
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Popup
import androidx.compose.ui.window.PopupPositionProvider
import androidx.compose.ui.window.PopupProperties
import com.dev.kore.themes.KoreTheme
import com.dev.kore.themes.LocalContentColor
import com.dev.kore.themes.LocalTextStyle
import kotlinx.coroutines.launch

/**
 * A popover that displays arbitrary content in a popup anchored to its parent.
 *
 * Place this inside a [Box] (or any layout) next to the anchor composable; the
 * popup is positioned relative to that parent, so it stays anchored to it.
 *
 * @param visible whether the popover is visible.
 * @param onDismissRequest invoked when the user requests to dismiss the popover.
 * @param modifier the [Modifier] applied to the popover.
 * @param position the preferred position relative to the anchor.
 * @param positionProvider the [PopupPositionProvider] responsible for placing the popover.
 * @param containerColor the container color of the popover.
 * @param contentColor the content color of the popover.
 * @param shape the shape of the popover.
 * @param elevation the elevation of the popover popup.
 * @param borderStroke the optional border for the popover.
 * @param content the content shown inside the popover.
 */
@Composable
fun PopOver(
    visible: Boolean,
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
    position: PopoverPositions = PopoverPositions.Bottom,
    positionProvider: PopupPositionProvider = PopoverDefaults.rememberPopoverPosition(popoverPosition = position),
    containerColor: Color = KoreTheme.colorScheme.surface,
    contentColor: Color = KoreTheme.colorScheme.onSurface,
    shape: Shape = KoreTheme.shapes.sm,
    elevation: Dp = PopoverDefaults.defaultPopoverElevation,
    borderStroke: BorderStroke = BorderStroke(width = 1.dp, color = KoreTheme.colorScheme.backGroundVariant),
    content: @Composable () -> Unit,
) {
    val scope = rememberCoroutineScope()
    val mutableTransitionState = remember { MutableTransitionState(visible) }
    mutableTransitionState.targetState = visible
    val transition = rememberTransition(mutableTransitionState)

    val scale by transition.animateFloat(
        transitionSpec = {
            if (initialState isTransitioningTo targetState) {
                spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium)
            } else {
                spring(dampingRatio = Spring.DampingRatioNoBouncy, stiffness = Spring.StiffnessLow)
            }
        },
    ) { if (it) 1f else 0.85f }

    val popoverAlpha by transition.animateFloat(
        transitionSpec = {
            if (initialState isTransitioningTo targetState) {
                spring(dampingRatio = Spring.DampingRatioNoBouncy, stiffness = Spring.StiffnessLow)
            } else {
                spring(dampingRatio = Spring.DampingRatioNoBouncy, stiffness = Spring.StiffnessVeryLow)
            }
        },
    ) { isVisible -> if (isVisible) 1f else 0f }

    val isPopoverVisible = mutableTransitionState.currentState || mutableTransitionState.targetState

    if (isPopoverVisible) {
        Popup(
            popupPositionProvider = positionProvider,
            onDismissRequest = { scope.launch { onDismissRequest() } },
            properties = PopupProperties(focusable = true),
        ) {
            Box(
                modifier = modifier
                    .graphicsLayer {
                        scaleX = scale
                        scaleY = scale
                        alpha = popoverAlpha
                    }
                    .semantics {
                        liveRegion = LiveRegionMode.Assertive
                        paneTitle = "popover"
                    }
                    .clip(shape = shape)
                    .border(border = borderStroke, shape =  shape)
                    .background(containerColor, shape)
                    .then(if (borderStroke != null) Modifier.border(borderStroke, shape) else Modifier)
                    .padding(12.dp),
            ) {
                CompositionLocalProvider(
                    LocalContentColor provides contentColor,
                    LocalTextStyle provides KoreTheme.typography.label2,
                ) {
                    content()
                }
            }
        }
    }
}

/**
 * [PopoverDefaults] defines the default values for the [PopOver].
 */
object PopoverDefaults {

    val defaultPopoverElevation: Dp = 4.dp

    @Composable
    fun rememberPopoverPosition(
        spacing: Dp = 4.dp,
        popoverPosition: PopoverPositions = PopoverPositions.Bottom,
    ): PopupPositionProvider {
        val anchorSpacing = with(LocalDensity.current) { spacing.roundToPx() }
        return remember(spacing, popoverPosition) {
            object : PopupPositionProvider {
                override fun calculatePosition(
                    anchorBounds: IntRect,
                    windowSize: IntSize,
                    layoutDirection: LayoutDirection,
                    popupContentSize: IntSize,
                ): IntOffset {
                    return when (popoverPosition) {
                        PopoverPositions.Top -> {
                            val x = anchorBounds.left + (anchorBounds.width - popupContentSize.width) / 2
                            var y = anchorBounds.top - popupContentSize.height - anchorSpacing
                            if (y < 0) y = anchorBounds.bottom + anchorSpacing
                            IntOffset(x, y)
                        }
                        PopoverPositions.Right -> {
                            val y = anchorBounds.top + (anchorBounds.height - popupContentSize.height) / 2
                            var x = anchorBounds.right + anchorSpacing
                            if (popupContentSize.width + x >= windowSize.width) {
                                x = anchorBounds.left - popupContentSize.width - anchorSpacing
                            }
                            IntOffset(x, y)
                        }
                        PopoverPositions.Left -> {
                            val y = anchorBounds.top + (anchorBounds.height - popupContentSize.height) / 2
                            var x = anchorBounds.left - popupContentSize.width - anchorSpacing
                            if (x < 0) x = anchorBounds.right + anchorSpacing
                            IntOffset(x, y)
                        }
                        PopoverPositions.Bottom -> {
                            val x = anchorBounds.left + (anchorBounds.width - popupContentSize.width) / 2
                            var y = anchorBounds.bottom + anchorSpacing
                            if (y + popupContentSize.height > windowSize.height) {
                                y = anchorBounds.top - popupContentSize.height - anchorSpacing
                            }
                            IntOffset(x, y)
                        }
                    }
                }
            }
        }
    }
}

/**
 * [PopoverPositions] defines the position of the popover relative to the anchor.
 */
enum class PopoverPositions {
    Top,
    Left,
    Right,
    Bottom,
}
