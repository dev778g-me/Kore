package com.dev.kore.components.dropdown

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.MutableTransitionState
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.rememberTransition
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.Stable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.takeOrElse
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Popup
import com.dev.kore.components.icon.Icon
import com.dev.kore.themes.KoreTheme
import com.dev.kore.themes.LocalContentColor


/**
 * Scope for the content of a [DropDown], extending [ColumnScope] with
 * dropdown-specific item composables such as [DropDownScope.ClickableItem] and
 * [DropDownScope.SelectableItem].
 */
/**
 * Scope for the content of a [DropDown], extending [ColumnScope] with
 * dropdown-specific item composables such as [DropDownScope.ClickableItem] and
 * [DropDownScope.SelectableItem].
 */
interface DropDownScope : ColumnScope

private class DropDownScopeWrapper (scope: ColumnScope) : DropDownScope , ColumnScope by scope

/**
 * A Dropdown Menu presents a list of actions,options or items in a temporary surface
 * they provide access to various feature and functionalities of the app
 * @param expanded the state that defines the visibility of the dropdown menu [Boolean]
 * @param onDismissRequest the callback invoked when the user requests to dismiss the dropdown menu [Unit]
 * @param modifier the [Modifier] applied to Dropdown
 * @param offset the offset of the dropdown  [DpOffset]
 * @param shape the shape of the DropDown [Shape]
 * @param scrollState the Scroll state of the DropDown [ScrollState]
 */
@Composable
fun DropDown(
    expanded: Boolean,
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
    offset: DpOffset = DpOffset.Zero,
    shape: Shape = DropdownDefaults.defaultDropDownShape,
    scrollState: ScrollState = rememberScrollState(),
    borderStroke: BorderStroke? =  BorderStroke(width = 2.dp,color = KoreTheme.colorScheme.backGroundVariant),
    containerColor: Color = DropdownDefaults.defaultContainerColor,
    itemSpacing: Dp = DropdownDefaults.defaultDropDownItemSpacing,
    contentPaddingValues: PaddingValues = DropdownDefaults.defaultDropDownContainerPaddingValues,
    animationSpec: DropDownAnimationSpec = DropdownDefaults.defaultDropDownAnimationSpec(),
    content: @Composable DropDownScope.() -> Unit
) {
    val density = LocalDensity.current
    val expandedState = remember { MutableTransitionState(false) }
    expandedState.targetState = expanded
    val transformOriginState = remember { mutableStateOf(TransformOrigin.Center) }
    val popupPositionProvider = remember(density, offset) {
        DropDownMenuPositionProvider(
            contentOffset = offset, density = density
        ){anchorBounds, menuBounds ->
          transformOriginState.value =  calculateTransformOrigin(
                anchorBounds = anchorBounds,
                menuBounds = menuBounds
            )
        }
    }
    if (expandedState.currentState || expandedState.targetState) {



    Popup(
        popupPositionProvider = popupPositionProvider,
        onDismissRequest = onDismissRequest,
        content = {
            DropDownContent(
                expandedState = expandedState,
                modifier = modifier,
                transformOriginState =transformOriginState ,
                shape = shape,
                scrollState = scrollState,
                borderStroke = borderStroke,
                itemSpacing = itemSpacing,
                contentPaddingValues = contentPaddingValues,
                containerColor =containerColor,
                animationSpec = animationSpec,
                content = content
            )
        })

}}


/**
 * A clickable item inside a [DropDown].
 *
 * @param modifier the [Modifier] applied to the item.
 * @param title the primary content of the item.
 * @param onClick invoked when the item is clicked.
 * @param leading optional leading content (e.g. an icon).
 * @param trailing optional trailing content (e.g. an icon).
 * @param enabled controls the enabled state.
 * @param shape shape of the item.
 * @param colors colors of the item.
 * @param paddingValues padding of the item content.
 * @param interactionSource the [MutableInteractionSource] representing interactions.
 */
@Composable
fun DropDownScope.ClickableItem(
    modifier: Modifier = Modifier,
    title: @Composable () -> Unit,
    onClick: () -> Unit,
    leading: @Composable (() -> Unit)? = null,
    trailing: @Composable (() -> Unit)? = null,
    enabled: Boolean = true,
    shape: Shape = KoreTheme.shapes.sm,
    colors: DropDownItemColors = DropdownDefaults.defaultDropDownItemColors(),
    paddingValues: DropDownMenuItemPaddingValues = DropdownDefaults.defaultDropDownMenuItemPaddingValues(),
    interactionSource: MutableInteractionSource? = null,
) {
    val resolvedInteractionSource = interactionSource ?: remember { MutableInteractionSource() }


    val containerColor by animateColorAsState(
        targetValue = colors.containerColor(enabled = enabled),
        animationSpec = KoreTheme.motion.effects.quick.spec()
    )

    val contentColor by animateColorAsState(
        targetValue = colors.contentColor(enabled = enabled),
        animationSpec = KoreTheme.motion.effects.quick.spec()
    )

    val leadingContentColor by animateColorAsState(
        targetValue = colors.leadingContentColor(enabled = enabled),
        animationSpec = KoreTheme.motion.effects.quick.spec()
    )

    val trailingContentColor by animateColorAsState(
        targetValue = colors.trailingContentColor(enabled = enabled),
        animationSpec = KoreTheme.motion.effects.quick.spec()
    )
    Row(
        modifier = modifier.fillMaxWidth()
            .clip(shape)
            .clickable(
                enabled = enabled,
                onClick = onClick,
                indication = LocalIndication.current,
                interactionSource = resolvedInteractionSource
            )
            .background(color = containerColor, shape = shape)
            .padding(paddingValues.containerPadding),
        verticalAlignment = Alignment.CenterVertically
    ) {
        leading?.let { leadingContent ->
            Box(modifier = Modifier.defaultMinSize(DropdownDefaults.defaultMinLeadingSize).padding(paddingValues.leadingPaddingValues)) {
               CompositionLocalProvider(
                   value = LocalContentColor provides leadingContentColor
               ){
                   leadingContent()
               }
            }
        }

        Box(
            modifier = Modifier.weight(1f),
        ){
            CompositionLocalProvider(
                value = LocalContentColor provides contentColor
            ){
                title()
            }
        }

        trailing?.let { trailingContent ->
            Box(modifier = Modifier.defaultMinSize(DropdownDefaults.defaultMinTrailingSize).padding(paddingValues.trailingPaddingValues)) {
             CompositionLocalProvider(
                 value = LocalContentColor provides trailingContentColor
             ){
                 trailingContent()
             }
            }
        }

    }
}

/**
 * A selectable (checkable) item inside a [DropDown], showing a check icon when
 * [selected] is true.
 *
 * @param selected whether this item is currently selected.
 * @param onSelected invoked when the item is selected.
 * @param modifier the [Modifier] applied to the item.
 * @param title the primary content of the item.
 * @param leading optional leading content (e.g. an icon).
 * @param enabled controls the enabled state.
 * @param showCheckIcon whether to show the check icon when selected.
 * @param shape shape of the item.
 * @param colors colors of the item.
 * @param paddingValues padding of the item content.
 * @param interactionSource the [MutableInteractionSource] representing interactions.
 */
@Composable
fun DropDownScope.SelectableItem(
   selected : Boolean,
   onSelected : ()-> Unit,
   modifier: Modifier = Modifier,
   title: @Composable () -> Unit,
   leading: @Composable (() -> Unit)? = null,
   enabled: Boolean = true,
   showCheckIcon : Boolean = false,
   shape: Shape = KoreTheme.shapes.xs,
   colors: DropDownSelectableItemColors = DropdownDefaults.defaultSelectItemColors(),
   paddingValues: DropDownMenuItemPaddingValues = DropdownDefaults.defaultDropDownMenuItemPaddingValues(),
   interactionSource: MutableInteractionSource? = null,
){
    val resolvedInteractionSource = interactionSource ?: remember { MutableInteractionSource() }

    val selectableModifier = Modifier.selectable(selected = selected, onClick = onSelected, role = Role.Checkbox, interactionSource = resolvedInteractionSource)

    val contentColor by animateColorAsState(
        targetValue = colors.contentColor(enabled = enabled, selected = selected),
        animationSpec = KoreTheme.motion.effects.quick.spec()
    )

    val containerColor by animateColorAsState(
        targetValue = colors.containerColor(enabled = enabled, selected = selected),
        animationSpec = KoreTheme.motion.effects.quick.spec()
    )
    val motion = KoreTheme.motion
    Row(
        modifier = modifier.fillMaxWidth()
            .clip(shape)
            .then(selectableModifier)
            .background(color = containerColor, shape = shape)
            .padding(paddingValues.containerPadding),
        verticalAlignment = Alignment.CenterVertically
    ) {
        CompositionLocalProvider(
            LocalContentColor provides contentColor
        ){
        leading?.let { leadingContent ->
            Box(modifier = Modifier.defaultMinSize(DropdownDefaults.defaultMinLeadingSize).padding(paddingValues.leadingPaddingValues)) {
                    leadingContent()
            }
        }

        Box(
            modifier = Modifier.weight(1f),
        ) {
            title()

        }

        AnimatedContent(
            targetState = selected && showCheckIcon,
            modifier = Modifier.padding(start = 8.dp),
            transitionSpec = {
                scaleIn(animationSpec = motion.spatial.quick.spec()) + fadeIn(animationSpec = motion.effects.quick.spec()) togetherWith
                    scaleOut(animationSpec = motion.spatial.quick.spec()) + fadeOut(animationSpec = motion.effects.quick.spec())
            }
        )    {
            if (it){
                Icon(imageVector = CheckIcon, contentDescription = "Check", modifier = Modifier.size(18.dp))
            }else {
                Spacer(modifier = Modifier.size(18.dp))
            }
        }
    }
}


}


@Composable
internal fun DropDownContent(
    modifier: Modifier = Modifier,
    expandedState: MutableTransitionState<Boolean>,
    transformOriginState : MutableState<TransformOrigin>,
    scrollState: ScrollState,
    contentPaddingValues: PaddingValues,
    itemSpacing: Dp ,
    itemSize: DropDownItemSize = DropdownDefaults.defaultDropDownItemSize,
    shape: Shape = DropdownDefaults.defaultDropDownShape,
    borderStroke: BorderStroke? ,
    containerColor: Color = DropdownDefaults.defaultContainerColor,
    animationSpec: DropDownAnimationSpec,
    content: @Composable DropDownScope.() -> Unit
){
    val motion = KoreTheme.motion
    val transition = rememberTransition(expandedState)

    val scale by transition.animateFloat(
        transitionSpec = {
            if (initialState isTransitioningTo targetState) {
                motion.spatial.quick.spec()
            } else {
                motion.spatial.quick.scaled(motion.exitSpeedMultiplier).spec()
            }
        },
    ) { expanded ->
        if (expanded) animationSpec.expandedScaleTarget else animationSpec.closedScaleTarget
    }

    val alpha by transition.animateFloat(
        transitionSpec = {
            if (initialState isTransitioningTo targetState) {
                motion.effects.quick.spec()
            } else {
                motion.effects.quick.scaled(motion.exitSpeedMultiplier).spec()
            }
        }
    ) {
        if (it) animationSpec.expandedAlphaTarget else animationSpec.closedAlphaTarget
    }

    val isInspecting = LocalInspectionMode.current

    Column(
        modifier = modifier
            .semantics {
                role = Role.DropdownList
            }
            .widthIn(min = itemSize.minWidth, max = itemSize.maxWidth)
            .verticalScroll(scrollState)
            .graphicsLayer {
                scaleX =
                    if (!isInspecting) scale
                    else if (expandedState.targetState) animationSpec.expandedScaleTarget else animationSpec.closedScaleTarget
                scaleY =
                    if (!isInspecting) scale
                    else if (expandedState.targetState) animationSpec.expandedScaleTarget else animationSpec.closedScaleTarget
                this.alpha =
                    if (!isInspecting) alpha
                    else if (expandedState.targetState) animationSpec.expandedAlphaTarget else animationSpec.closedAlphaTarget
                transformOrigin = transformOriginState.value
            }
            .clip(shape = shape)
            .background(color = containerColor, shape = shape)
            .then(
                if (borderStroke != null) Modifier.border(
                    borderStroke,
                    shape = shape
                ) else Modifier
            )
            .padding(contentPaddingValues)
            .width(IntrinsicSize.Max),
        verticalArrangement = Arrangement.spacedBy(itemSpacing),
        content = { val scope = DropDownScopeWrapper(this); scope.content() }
    )


}










/**
 * Default values (shape, colors, spacing, animation spec, padding) for
 * [DropDown] and its items.
 */
object DropdownDefaults{
    val defaultDropDownMargin = 48.dp


    val defaultDropDownShape : Shape
        @Composable get() = KoreTheme.shapes.md

    val defaultContainerColor : Color
        @Composable get() = KoreTheme.colorScheme.surface


    val defaultDropDownItemSpacing : Dp
        @Composable get() = KoreTheme.sizes.xxs



    val defaultDropDownItemSize = DropDownItemSize(
        maxWidth = 280.dp,
        minWidth = 112.dp
    )



    val defaultDropDownContainerPaddingValues : PaddingValues = PaddingValues(8.dp)


    val defaultMinLeadingSize : Dp = 24.dp


    val defaultMinTrailingSize : Dp = 24.dp





    fun defaultDropDownAnimationSpec(
        inTransitionDuration: Int = 200,
        outTransitionDuration: Int = 100,
        expandedScaleTarget: Float = 1f,
        closedScaleTarget: Float = 0.8f,
        expandedAlphaTarget: Float = 1f,
        closedAlphaTarget: Float = 0f
    ) : DropDownAnimationSpec = DropDownAnimationSpec(
        inTransitionDuration = inTransitionDuration,
        outTransitionDuration = outTransitionDuration,
        expandedScaleTarget = expandedScaleTarget,
        closedScaleTarget = closedScaleTarget,
        expandedAlphaTarget = expandedAlphaTarget,
        closedAlphaTarget = closedAlphaTarget
    )


    fun defaultDropDownMenuItemPaddingValues(
        containerPadding: PaddingValues = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
        leadingPaddingValues: PaddingValues = PaddingValues(end = 8.dp),
        trailingPaddingValues: PaddingValues = PaddingValues(start = 8.dp)
    ) = DropDownMenuItemPaddingValues(
        containerPadding = containerPadding,
        leadingPaddingValues = leadingPaddingValues,
        trailingPaddingValues = trailingPaddingValues
    )

    @Composable
    fun defaultDropDownItemColors(
        containerColor: Color = KoreTheme.colorScheme.surface,
        contentColor: Color = KoreTheme.colorScheme.onBackGround,
        leadingContentColor: Color = KoreTheme.colorScheme.onBackGround,
        trailingContentColor: Color = KoreTheme.colorScheme.onBackGround,
        disabledContainerColor: Color = KoreTheme.colorScheme.surface,
        disabledContentColor: Color = KoreTheme.colorScheme.onDisabled,
        disabledLeadingContentColor: Color= KoreTheme.colorScheme.onDisabled,
        disabledTrailingContentColor: Color = KoreTheme.colorScheme.onDisabled
    ) = DropDownItemColors(
        containerColor = containerColor,
        contentColor = contentColor,
        leadingContentColor = leadingContentColor,
        trailingContentColor = trailingContentColor,
        disabledContainerColor = disabledContainerColor,
        disabledContentColor = disabledContentColor,
        disabledLeadingContentColor = disabledLeadingContentColor,
        disabledTrailingContentColor = disabledTrailingContentColor
    )


    @Composable
    fun defaultSelectItemColors(
        unselectedContainerColor : Color= KoreTheme.colorScheme.surface,
        selectedContainerColor: Color= KoreTheme.colorScheme.primary,
        unselectedContentColor : Color= KoreTheme.colorScheme.onBackGround,
        selectedContentColor : Color= KoreTheme.colorScheme.onPrimary,
        disabledContainerColor : Color= KoreTheme.colorScheme.disabled,
        disabledContentColor : Color = KoreTheme.colorScheme.onDisabled,
    ) = DropDownSelectableItemColors(
        unselectedContainerColor = unselectedContainerColor,
        selectedContainerColor = selectedContainerColor,
        unselectedContentColor = unselectedContentColor,
        selectedContentColor = selectedContentColor,
        disabledContainerColor = disabledContainerColor,
        disabledContentColor = disabledContentColor,
    )

}


/**
 * Padding values for a dropdown menu item (container, leading, trailing).
 */
@Immutable
data class DropDownMenuItemPaddingValues(
    val containerPadding: PaddingValues,
    val leadingPaddingValues: PaddingValues,
    val trailingPaddingValues: PaddingValues
)

/**
 * Min/max width constraints for a dropdown menu.
 */
@Immutable
data class DropDownItemSize(
    val maxWidth : Dp,
    val minWidth : Dp
)





/**
 * Animation spec for a dropdown's enter/exit transition.
 */
@Immutable
data class DropDownAnimationSpec(
    val inTransitionDuration: Int,
    val outTransitionDuration : Int,
    val expandedScaleTarget : Float,
    val closedScaleTarget: Float,
    val expandedAlphaTarget : Float,
    val closedAlphaTarget: Float,
)



/**
 * Colors for a [DropDownScope.ClickableItem].
 */
@Immutable
class DropDownItemColors(
    val containerColor: Color,
    val contentColor: Color,
    val leadingContentColor: Color,
    val trailingContentColor: Color,
    val disabledContainerColor: Color,
    val disabledContentColor: Color,
    val disabledLeadingContentColor: Color,
    val disabledTrailingContentColor: Color,
) {

    /**
     * Returns a copy of this [DropDownItemColors] with the given values overridden.
     * Passing [Color.Unspecified] keeps the current value.
     */
    fun copy(
        containerColor: Color = this.containerColor,
        contentColor: Color = this.contentColor,
        leadingContentColor: Color = this.leadingContentColor,
        trailingContentColor: Color = this.trailingContentColor,
        disabledContainerColor: Color = this.disabledContainerColor,
        disabledContentColor: Color = this.disabledContentColor,
        disabledLeadingContentColor: Color = this.disabledLeadingContentColor,
        disabledTrailingContentColor: Color = this.disabledTrailingContentColor,
    ) = DropDownItemColors(
        containerColor.takeOrElse { this.containerColor },
        contentColor.takeOrElse { this.contentColor },
        leadingContentColor.takeOrElse { this.leadingContentColor },
        trailingContentColor.takeOrElse { this.trailingContentColor },
        disabledContainerColor.takeOrElse { this.disabledContainerColor },
        disabledContentColor.takeOrElse { this.disabledContentColor },
        disabledLeadingContentColor.takeOrElse { this.disabledLeadingContentColor },
        disabledTrailingContentColor.takeOrElse { this.disabledTrailingContentColor },
    )

    /** The container color for the current [enabled] state. */
    @Stable
    fun containerColor(enabled: Boolean): Color =
        if (enabled) containerColor else disabledContainerColor

    /** The content color for the current [enabled] state. */
    @Stable
    fun contentColor(enabled: Boolean): Color =
        if (enabled) contentColor else disabledContentColor

    /** The leading content color for the current [enabled] state. */
    @Stable
    fun leadingContentColor(enabled: Boolean): Color =
        if (enabled) leadingContentColor else disabledLeadingContentColor

    /** The trailing content color for the current [enabled] state. */
    @Stable
    fun trailingContentColor(enabled: Boolean): Color =
        if (enabled) trailingContentColor else disabledTrailingContentColor

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is DropDownItemColors) return false
        return containerColor == other.containerColor &&
            contentColor == other.contentColor &&
            leadingContentColor == other.leadingContentColor &&
            trailingContentColor == other.trailingContentColor &&
            disabledContainerColor == other.disabledContainerColor &&
            disabledContentColor == other.disabledContentColor &&
            disabledLeadingContentColor == other.disabledLeadingContentColor &&
            disabledTrailingContentColor == other.disabledTrailingContentColor
    }

    override fun hashCode(): Int {
        var result = containerColor.hashCode()
        result = 31 * result + contentColor.hashCode()
        result = 31 * result + leadingContentColor.hashCode()
        result = 31 * result + trailingContentColor.hashCode()
        result = 31 * result + disabledContainerColor.hashCode()
        result = 31 * result + disabledContentColor.hashCode()
        result = 31 * result + disabledLeadingContentColor.hashCode()
        result = 31 * result + disabledTrailingContentColor.hashCode()
        return result
    }
}

/**
 * Colors for a [DropDownScope.SelectableItem].
 */
@Immutable
class DropDownSelectableItemColors(
    val unselectedContainerColor : Color,
    val selectedContainerColor: Color,
    val unselectedContentColor : Color,
    val selectedContentColor : Color,
    val disabledContainerColor : Color,
    val disabledContentColor : Color,
){

    fun containerColor(enabled: Boolean, selected: Boolean): Color {
        return if (!enabled) disabledContainerColor else {
            if (selected) selectedContainerColor else unselectedContainerColor
        }
    }


    fun contentColor(enabled: Boolean, selected: Boolean): Color {
        return if (!enabled) disabledContentColor else {
            if (selected) selectedContentColor else unselectedContentColor
        }
    }
}



















