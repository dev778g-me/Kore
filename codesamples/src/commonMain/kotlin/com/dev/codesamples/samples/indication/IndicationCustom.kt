package com.dev.codesamples.samples.indication

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import com.dev.kore.components.buttons.GhostButton
import com.dev.kore.components.text.Text
import com.dev.kore.themes.KoreTheme
import com.dev.kore.themes.indication.koreRipple

// <sample id="indication-custom">
@Composable
fun IndicationCustomSample() {
    // A custom, unbounded ripple tinted with the theme's primary colour
    KoreTheme(
        indication = koreRipple(
            color = KoreTheme.colorScheme.primary,
            bounded = false,
        ),
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            GhostButton(onClick = {}) { Text("Custom ripple") }
        }
    }
}
// <sample/>
