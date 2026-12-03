package com.dev.codesamples.samples.tooltip

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import com.dev.kore.components.badge.PrimaryBadge
import com.dev.kore.components.text.Text
import com.dev.kore.components.tooltip.Tooltip
import com.dev.kore.components.tooltip.rememberTooltipState

// <sample id="tooltip-persistent">
@Composable
fun TooltipPersistentSample() {
    // Starts open — handy for first-run coach marks, dismiss it explicitly
    val tooltipState = rememberTooltipState(initialIsVisible = true)

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Tooltip(
            toolTipState = tooltipState,
            tooltipContent = { Text("Step 1 of 3") },
        ) {
            PrimaryBadge(content = { Text("1") })
        }

        Text("This tooltip starts visible", textStyle = com.dev.kore.themes.KoreTheme.typography.label2)
    }
}
// <sample/>
