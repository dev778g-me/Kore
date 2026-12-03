package com.dev.codesamples.samples.shapes

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.dev.kore.components.text.Text
import com.dev.kore.themes.KoreTheme

// <sample id="shapes-basic">
@Composable
fun ShapesBasicSample() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(120.dp)
            .clip(KoreTheme.shapes.lg)
            .background(KoreTheme.colorScheme.surface)
            .padding(KoreTheme.sizes.md)
    ) {
        Text("Cropped with the lg token", textStyle = KoreTheme.typography.body2)
    }
}
// <sample/>
