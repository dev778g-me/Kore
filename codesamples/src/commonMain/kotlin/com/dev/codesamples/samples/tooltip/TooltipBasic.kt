package com.dev.codesamples.samples.tooltip

import androidx.compose.runtime.Composable
import com.dev.kore.components.buttons.GhostIconButton
import com.dev.kore.components.icon.Icon
import com.dev.kore.components.text.Text
import com.dev.kore.components.tooltip.Tooltip
import com.dev.kore.components.tooltip.TooltipPositions
import com.phosphor.icons.PhIcons
import com.phosphor.icons.regular.Copy

// <sample id="tooltip-basic">
@Composable
fun TooltipBasicSample() {
    Tooltip(
        tooltipContent = { Text("Copy link") },
        position = TooltipPositions.Top,
    ) {
        GhostIconButton(onClick = { /* copy */ }) {
            Icon(
                imageVector = PhIcons.Regular.Copy,
                contentDescription = "Copy link",
            )
        }
    }
}
// <sample/>
