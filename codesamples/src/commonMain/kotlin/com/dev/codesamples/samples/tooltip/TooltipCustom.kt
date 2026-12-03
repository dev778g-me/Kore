package com.dev.codesamples.samples.tooltip

import androidx.compose.runtime.Composable
import com.dev.kore.components.buttons.PrimaryButton
import com.dev.kore.components.text.Text
import com.dev.kore.components.tooltip.Tooltip
import com.dev.kore.components.tooltip.TooltipPositions
import com.dev.kore.themes.KoreTheme

// <sample id="tooltip-custom">
@Composable
fun TooltipCustomSample() {
    Tooltip(
        tooltipContent = { Text("Primary colored tooltip") },
        containerColor = KoreTheme.colorScheme.primary,
        contentColor = KoreTheme.colorScheme.onPrimary,
        shape = KoreTheme.shapes.sm,
        position = TooltipPositions.Bottom,
    ) {
        PrimaryButton(onClick = { /* hover / long press me */ }) {
            Text("Hover me")
        }
    }
}
// <sample/>
