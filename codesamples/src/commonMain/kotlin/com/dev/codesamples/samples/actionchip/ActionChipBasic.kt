package com.dev.codesamples.samples.actionchip

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import com.dev.kore.components.chip.ActionChip
import com.dev.kore.components.text.Text

// <sample id="actionchip-basic">
@Composable
fun ActionChipBasicSample() {
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        ActionChip(onClick = { /* add tag */ }) { Text("Add tag") }
        ActionChip(onClick = { /* reply */ }) { Text("Reply") }
    }
}
// <sample/>
