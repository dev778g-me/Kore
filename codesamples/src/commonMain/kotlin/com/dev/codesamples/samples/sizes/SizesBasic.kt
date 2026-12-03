package com.dev.codesamples.samples.sizes

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import com.dev.kore.components.text.Text
import com.dev.kore.themes.KoreTheme

// <sample id="sizes-basic">
@Composable
fun SizesBasicSample() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(KoreTheme.shapes.md)
            .background(KoreTheme.colorScheme.surface)
            .padding(KoreTheme.sizes.md),
        verticalArrangement = Arrangement.spacedBy(KoreTheme.sizes.sm),
        horizontalAlignment = Alignment.Start,
    ) {
        Text("Title", textStyle = KoreTheme.typography.title3)
        Text("Body text sits one spacing step below the title.", textStyle = KoreTheme.typography.body2)
    }
}
// <sample/>
