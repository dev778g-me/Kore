package com.dev.codesamples.samples.sizes

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import com.dev.kore.components.text.Text
import com.dev.kore.themes.KoreDefaults
import com.dev.kore.themes.KoreSizes
import com.dev.kore.themes.KoreTheme
import androidx.compose.ui.unit.dp

// <sample id="sizes-override">
@Composable
fun SizesOverrideSample() {
    // A denser scale for data-heavy screens
    KoreTheme(
        sizes = KoreSizes(
            xl = 28.dp,
            lg = 20.dp,
            md = 14.dp,
            sm = 10.dp,
            xs = 6.dp,
            xxs = 3.dp,
        ),
        shapes = KoreDefaults.defaultShapes,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(KoreTheme.shapes.md)
                .background(KoreTheme.colorScheme.surface)
                .padding(KoreTheme.sizes.md),
            verticalArrangement = Arrangement.spacedBy(KoreTheme.sizes.sm),
        ) {
            Text("Dense title", textStyle = KoreTheme.typography.title3)
            Text("Everything is one step tighter.", textStyle = KoreTheme.typography.body2)
            Row(horizontalArrangement = Arrangement.spacedBy(KoreTheme.sizes.xs)) {
                Text("gap", textStyle = KoreTheme.typography.label2)
                Text("gap", textStyle = KoreTheme.typography.label2)
            }
        }
    }
}
// <sample/>
