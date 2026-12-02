package com.dev.kore.components.skeleton

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.dev.kore.themes.KoreTheme

/**
 * A composite skeleton placeholder resembling a card with an avatar, text lines
 * and an optional button.
 *
 * @param modifier the [Modifier] applied to the skeleton card.
 * @param showAvatar whether to show the avatar circle.
 * @param lines number of text lines.
 * @param showButton whether to show the button placeholder.
 */
@Composable
fun SkeletonCard(
    modifier: Modifier = Modifier,
    showAvatar: Boolean = true,
    lines: Int = 3,
    showButton: Boolean = true,
) {
    SkeletonBox(
        modifier = modifier
            .fillMaxWidth()
            .padding(KoreTheme.sizes.md),
        shape = KoreTheme.shapes.md,
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(KoreTheme.sizes.sm)) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(KoreTheme.sizes.sm),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                if (showAvatar) {
                    SkeletonCircle(size = 48.dp)
                }
                SkeletonText(lines = 2, lineHeight = 14.dp)
            }
            SkeletonText(lines = lines, lineHeight = 12.dp)
            if (showButton) {
                SkeletonBox(
                    modifier = Modifier
                        .fillMaxWidth(0.4f)
                        .height(36.dp),
                    shape = KoreTheme.shapes.sm,
                )
            }
        }
    }
}
