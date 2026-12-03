package com.dev.codesamples.samples.shimmer

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.dev.kore.themes.KoreTheme
import com.dev.kore.utilities.modifiers.shimmer

// <sample id="shimmer-basic">
@Composable
fun ShimmerBasicSample() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp)
            .background(KoreTheme.colorScheme.surface, KoreTheme.shapes.md)
            .shimmer(shape = KoreTheme.shapes.md),
    )
}
// <sample/>
