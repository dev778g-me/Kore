package com.dev.codesamples.samples.skeleton

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.dev.kore.components.skeleton.SkeletonCard
import com.dev.kore.components.skeleton.SkeletonCircle
import com.dev.kore.components.skeleton.SkeletonText

// <sample id="skeleton-basic">
@Composable
fun SkeletonBasicSample() {
    Box(modifier = Modifier.width(320.dp)) {
        SkeletonCard(lines = 3)
    }
}
// <sample/>
