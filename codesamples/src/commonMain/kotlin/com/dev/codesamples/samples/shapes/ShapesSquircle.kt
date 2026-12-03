package com.dev.codesamples.samples.shapes

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.dev.kore.components.text.Text
import com.dev.kore.themes.KoreDefaults
import com.dev.kore.themes.KoreTheme

// <sample id="shapes-squircle">
@Composable
fun ShapesSquircleSample() {
    KoreTheme(shapes = KoreDefaults.defaultSmoothCornerShapes) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(80.dp)
                    .clip(KoreTheme.shapes.lg)
                    .background(KoreTheme.colorScheme.surface)
                    .padding(KoreTheme.sizes.md)
            ) {
                Text("Squircle lg", textStyle = KoreTheme.typography.body2)
            }
        }
    }
}
// <sample/>
