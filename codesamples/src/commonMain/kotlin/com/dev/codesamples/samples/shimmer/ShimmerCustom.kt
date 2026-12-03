package com.dev.codesamples.samples.shimmer

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.dev.kore.components.text.Text
import com.dev.kore.themes.KoreTheme
import com.dev.kore.utilities.modifiers.shimmer

// <sample id="shimmer-custom">
@Composable
fun ShimmerCustomSample() {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp)
                .shimmer(
                    colors = listOf(
                        KoreTheme.colorScheme.surface,
                        KoreTheme.colorScheme.backGroundVariant,
                        KoreTheme.colorScheme.surface,
                    ),
                    shape = KoreTheme.shapes.sm,
                ),
        )

        Box(
            modifier = Modifier
                .size(96.dp)
                .shimmer(shape = CircleShape),
        )

        Text(
            "Custom gradient stops and a circular tile",
            textStyle = KoreTheme.typography.label2,
            color = KoreTheme.colorScheme.onBackGroundVariant,
        )
    }
}
// <sample/>
