package com.dev.kore.components.skeleton

import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.dev.kore.themes.KoreTheme

/**
 * A circular skeleton placeholder, typically used for avatars or icons.
 *
 * @param modifier the [Modifier] applied to the skeleton circle.
 * @param size diameter of the circle.
 * @param shape shape of the placeholder (defaults to circle).
 */
@Composable
fun SkeletonCircle(
    modifier: Modifier = Modifier,
    size: Dp = 40.dp,
    shape: Shape = androidx.compose.foundation.shape.CircleShape,
) {
    SkeletonBox(
        modifier = modifier.size(size),
        shape = shape,
    )
}
