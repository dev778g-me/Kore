package com.dev.codesamples.samples.skeleton

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.dev.kore.components.skeleton.SkeletonBox
import com.dev.kore.components.skeleton.SkeletonCircle
import com.dev.kore.components.skeleton.SkeletonText
import com.dev.kore.themes.KoreTheme

// <sample id="skeleton-layout">
@Composable
fun SkeletonLayoutSample() {
    // A custom skeleton that mirrors a list row: avatar + two lines
    Row(
        modifier = Modifier
            .width(320.dp)
            .padding(KoreTheme.sizes.sm),
        horizontalArrangement = Arrangement.spacedBy(KoreTheme.sizes.sm),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        SkeletonCircle(size = 48.dp)

        Column(verticalArrangement = Arrangement.spacedBy(KoreTheme.sizes.xxs)) {
            SkeletonBox(
                modifier = Modifier
                    .width(140.dp)
                    .height(14.dp),
                shape = KoreTheme.shapes.xs,
            )
            SkeletonText(lines = 2, lineHeight = 12.dp)
        }
    }
}
// <sample/>
