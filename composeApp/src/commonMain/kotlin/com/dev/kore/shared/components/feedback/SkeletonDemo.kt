package com.dev.kore.shared.components.feedback

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.Row
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.dev.kore.components.skeleton.SkeletonBox
import com.dev.kore.components.skeleton.SkeletonCard
import com.dev.kore.components.skeleton.SkeletonCircle
import com.dev.kore.components.skeleton.SkeletonText
import com.dev.kore.shared.components.DemoBlock
import com.dev.kore.shared.components.DemoPage
import com.dev.kore.themes.KoreTheme

@Composable
fun SkeletonDemo() {
    DemoPage {
        DemoBlock(title = "SkeletonText") {
            Column(verticalArrangement = Arrangement.spacedBy(KoreTheme.sizes.sm)) {
                SkeletonText(lines = 1)
                SkeletonText(lines = 3)
                SkeletonText(lines = 2, lastLineWidth = 0.4f)
            }
        }

        DemoBlock(title = "SkeletonCircle") {
            Row(horizontalArrangement = Arrangement.spacedBy(KoreTheme.sizes.sm)) {
                SkeletonCircle(size = 32.dp)
                SkeletonCircle(size = 48.dp)
                SkeletonCircle(size = 64.dp)
            }
        }

        DemoBlock(title = "SkeletonCard") {
            SkeletonCard()
        }

        DemoBlock(title = "SkeletonBox") {
            Row(horizontalArrangement = Arrangement.spacedBy(KoreTheme.sizes.sm)) {
                SkeletonBox(modifier = Modifier.fillMaxWidth(0.3f).height(40.dp))
                SkeletonBox(modifier = Modifier.fillMaxWidth(0.7f).height(40.dp))
            }
        }
    }
}
