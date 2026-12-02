package com.dev.kore.components.skeleton

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.dev.kore.themes.KoreTheme

/**
 * A skeleton placeholder shaped like a line of text.
 *
 * @param modifier the [Modifier] applied to the skeleton text.
 * @param lines number of text lines to render.
 * @param lineHeight height of each line.
 * @param shape shape of each line.
 * @param lastLineWidth fraction of the width used by the last line (0f..1f).
 */
@Composable
fun SkeletonText(
    modifier: Modifier = Modifier,
    lines: Int = 1,
    lineHeight: Dp = 14.dp,
    shape: Shape = KoreTheme.shapes.xs,
    lastLineWidth: Float = 0.6f,
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(KoreTheme.sizes.xxs),
    ) {
        repeat(lines) { index ->
            val isLast = index == lines - 1 && lines > 1
            SkeletonBox(
                modifier = Modifier
                    .fillMaxWidth(if (isLast) lastLineWidth else 1f)
                    .height(lineHeight),
                shape = shape,
            )
        }
    }
}
