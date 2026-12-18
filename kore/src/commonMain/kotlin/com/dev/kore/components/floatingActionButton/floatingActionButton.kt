package com.dev.kore.components.floatingActionButton

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CornerBasedShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.takeOrElse
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.dev.kore.components.separators.VerticalSeparator
import com.dev.kore.themes.KoreTheme
import com.dev.kore.themes.LocalContentColor
import com.dev.kore.themes.LocalTextStyle


@Composable
fun FloatingActionButton(
    onClick : () -> Unit,
    modifier: Modifier = Modifier,
    enabled : Boolean = true,
    shape: Shape = KoreTheme.shapes.sm,
    contentPaddingValues: PaddingValues = FloatingActionButtonDefaults.defaultPaddingValues,
    colors: FloatingActionButtonColors = FloatingActionButtonDefaults.defaultFloatingActionButtonColors(),
    elevation : Dp = FloatingActionButtonDefaults.defaultFabElevation,
    interactionSource: MutableInteractionSource ? = null,
    content : @Composable RowScope.() -> Unit,
){

    val motionConfig = KoreTheme.motion

    val contentColor by animateColorAsState(
        targetValue = colors.contentColor(enabled),
        animationSpec = motionConfig.effects.standard.spec()
    )

    val containerColor by animateColorAsState(
        targetValue = colors.containerColor(enabled),
        animationSpec = motionConfig.effects.standard.spec()
    )


    CompositionLocalProvider(
        LocalContentColor provides contentColor,
        LocalTextStyle provides KoreTheme.typography.title2
    ){

        Row(
            modifier = modifier
                .shadow(elevation = if (enabled) elevation else 0.dp, shape)
                .defaultMinSize(minHeight = FloatingActionButtonDefaults.defaultMinFabHeight, minWidth = FloatingActionButtonDefaults.defaultMinFabHeight)
                .clip(shape = shape)
                .clickable(
                    onClick = onClick,
                    role = Role.Button,
                    enabled = enabled,
                    interactionSource = interactionSource
                )
                .background(color = containerColor, shape = shape)
                .padding(paddingValues = contentPaddingValues)
                ,
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ){
          content()
        }

    }

}

interface SplitFloatingActionButtonScope : RowScope

private class  SplitFloatingButtonScopeWrapper(rowScope: RowScope) : SplitFloatingActionButtonScope , RowScope by rowScope

@Composable
fun SplitFloatingActionButton(
    modifier: Modifier = Modifier,
    shape: Shape = KoreTheme.shapes.xl,
    content:  @Composable SplitFloatingActionButtonScope.() -> Unit,
){
    Row(
        modifier = modifier
            .height(IntrinsicSize.Min)
            .clip(shape),
        verticalAlignment = Alignment.CenterVertically
    ) {
        val scope = remember { SplitFloatingButtonScopeWrapper(rowScope = this) }
        content(scope)
    }
}


@Composable
fun SplitFloatingActionButtonScope.LeadingItem(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    showSeparator: Boolean= true,
    enabled: Boolean = true,
    shape : Shape= FloatingActionButtonDefaults.itemShape(true),
    contentPaddingValues: PaddingValues = FloatingActionButtonDefaults.defaultSplitFloatingActionButtonItemPaddingValues,
    colors: FloatingActionButtonColors = FloatingActionButtonDefaults.defaultFloatingActionButtonColors(),
    interactionSource: MutableInteractionSource? = null,
    separator: @Composable () -> Unit = { FloatingActionButtonDefaults.DefaultSeparator() },
    content: @Composable RowScope.() -> Unit,
)= Item(
    onClick = onClick,
    modifier = modifier,
    showSeparator = showSeparator,
    enabled = enabled,
    shape = shape,
    contentPaddingValues = contentPaddingValues,
    colors = colors,
    interactionSource = interactionSource,
    separator = separator,
    content = content
)



@Composable
fun SplitFloatingActionButtonScope.TrailingItem(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    showSeparator: Boolean= false,
    enabled: Boolean = true,
    shape : Shape= FloatingActionButtonDefaults.itemShape(false),
    contentPaddingValues: PaddingValues = FloatingActionButtonDefaults.defaultSplitFloatingActionButtonItemPaddingValues,
    colors: FloatingActionButtonColors = FloatingActionButtonDefaults.defaultFloatingActionButtonColors(),
    interactionSource: MutableInteractionSource? = null,
    separator: @Composable () -> Unit = { FloatingActionButtonDefaults.DefaultSeparator() },
    content: @Composable RowScope.() -> Unit,
)= Item(
    onClick = onClick,
    modifier = modifier,
    showSeparator = showSeparator,
    enabled = enabled,
    shape = shape,
    contentPaddingValues = contentPaddingValues,
    colors = colors,
    interactionSource = interactionSource,
    separator = separator,
    content = content
)

@Composable
fun SplitFloatingActionButtonScope.Item(
    onClick: () -> Unit,
    showSeparator: Boolean,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    shape : Shape,
    contentPaddingValues: PaddingValues = FloatingActionButtonDefaults.defaultSplitFloatingActionButtonItemPaddingValues,
    colors: FloatingActionButtonColors = FloatingActionButtonDefaults.defaultFloatingActionButtonColors(),
    interactionSource: MutableInteractionSource? = null,
    separator: @Composable () -> Unit = { FloatingActionButtonDefaults.DefaultSeparator() },
    content: @Composable RowScope.() -> Unit,
) {


    val containerColor by animateColorAsState(
        targetValue = colors.containerColor(enabled =enabled ),
        animationSpec = KoreTheme.motion.effects.standard.spec()
    )

    val contentColor by animateColorAsState(
        targetValue = colors.contentColor(enabled = enabled),
        animationSpec = KoreTheme.motion.effects.standard.spec()
    )

    Row(
        modifier = modifier
            .defaultMinSize(minHeight = FloatingActionButtonDefaults.defaultMinFabHeight)
            .clip(shape)
            .clickable(onClick = onClick, interactionSource = interactionSource, enabled = enabled, role = Role.Button)
            .background(containerColor, shape = shape)
            .padding(contentPaddingValues),
        verticalAlignment = Alignment.CenterVertically
    ) {
        CompositionLocalProvider(
            LocalContentColor provides contentColor,
            LocalTextStyle provides KoreTheme.typography.title2
        ) {
            content()
        }
    }

    if (showSeparator) {
        separator()
    }

}


object FloatingActionButtonDefaults{


    val defaultMinFabHeight = 56.dp

    val defaultFabElevation = 8.dp


    fun itemShape(isStart : Boolean) : CornerBasedShape{
     return   if (isStart) defaultStartFabShape else defaultEndFabShape
    }


    val defaultStartFabShape =RoundedCornerShape(topStart = 28.dp, bottomStart = 28.dp, topEnd = 0.dp, bottomEnd = 0.dp)

    val defaultEndFabShape = RoundedCornerShape(topStart = 0.dp, bottomStart = 0.dp, topEnd = 28.dp, bottomEnd = 28.dp)



    @Composable
    fun DefaultSeparator(){
        VerticalSeparator()
    }
    @Composable
    fun defaultSplitFloatingActionButtonColors(
        containerColor: Color = KoreTheme.colorScheme.primary,
        contentColor: Color = KoreTheme.colorScheme.onPrimary,
        disabledContainerColor: Color = KoreTheme.colorScheme.disabled,
        disabledContentColor: Color = KoreTheme.colorScheme.onDisabled
    ) = FloatingActionButtonColors(
        containerColor = containerColor,
        contentColor = contentColor,
        disabledContainerColor = disabledContainerColor,
        disabledContentColor = disabledContentColor
    )
    @Composable
    fun defaultFloatingActionButtonColors(
        containerColor: Color = KoreTheme.colorScheme.primary,
        contentColor: Color = KoreTheme.colorScheme.onPrimary,
        disabledContainerColor: Color = KoreTheme.colorScheme.disabled,
        disabledContentColor: Color = KoreTheme.colorScheme.onDisabled
    ) = FloatingActionButtonColors(
        containerColor = containerColor,
        contentColor = contentColor,
        disabledContainerColor = disabledContainerColor,
        disabledContentColor = disabledContentColor
    )


    val defaultPaddingValues : PaddingValues = PaddingValues(horizontal = 16.dp, vertical = 12.dp)

    val defaultSplitFloatingActionButtonItemPaddingValues : PaddingValues = PaddingValues(horizontal = 16.dp)
}

@Immutable
class FloatingActionButtonColors(
    val containerColor: Color,
    val contentColor: Color,
    val disabledContainerColor: Color,
    val disabledContentColor: Color,
){
    fun copy(
        containerColor: Color = this.containerColor,
        contentColor: Color = this.contentColor,
        disabledContainerColor: Color = this.disabledContainerColor,
        disabledContentColor: Color = this.disabledContentColor
    ) = FloatingActionButtonColors(
        containerColor.takeOrElse { this.containerColor },
        contentColor.takeOrElse { this.contentColor },
        disabledContainerColor.takeOrElse { this.disabledContainerColor },
        disabledContentColor.takeOrElse { this.disabledContentColor }
    )


    // fun to obtain content color for fab bashed on enabled state

    @Stable
    fun contentColor(enabled: Boolean) : Color{
       return if (enabled) contentColor else disabledContentColor
    }


    // fun to obtain container color for afab bashed on enabled state

    @Stable
    fun containerColor(enabled: Boolean) : Color {
        return if (enabled) containerColor else disabledContainerColor
    }


    // equal override
    override fun equals(other: Any?): Boolean {
      if (this === other) return true
      if (other == null || other !is  FloatingActionButtonColors) return  false
      if (containerColor != other.containerColor) return false
      if (contentColor != other.contentColor ) return  false
      if (disabledContainerColor != other.disabledContainerColor) return  false
      if (disabledContentColor != other.disabledContentColor) return false

      return true
    }


    // hash code override
    override fun hashCode(): Int {
        var result = containerColor.hashCode()
        result = 31 * result + contentColor.hashCode()
        result = 31 * result + disabledContainerColor.hashCode()
        result = 31 * result + disabledContentColor.hashCode()
        return  result
    }

}