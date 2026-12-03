package com.dev.codesamples.samples.indication

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import com.dev.kore.components.buttons.GhostButton
import com.dev.kore.components.buttons.PrimaryButton
import com.dev.kore.components.text.Text
import com.dev.kore.themes.IndicationType
import com.dev.kore.themes.KoreTheme

// <sample id="indication-scale">
@Composable
fun IndicationScaleSample() {
    // Every clickable in this subtree presses with a scale dip instead of a ripple
    KoreTheme(
        indicationType = IndicationType.Scale,
        pressScale = 0.97f,
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            PrimaryButton(onClick = {}) { Text("Press me") }
            GhostButton(onClick = {}) { Text("Scale on press") }
        }
    }
}
// <sample/>
