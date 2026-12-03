package com.dev.codesamples.samples.filterchip

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.unit.dp
import com.dev.kore.components.chip.FilterChip
import com.dev.kore.components.text.Text

// <sample id="filterchip-basic">
@Composable
fun FilterChipBasicSample() {
    val filters = listOf("Unread", "Starred", "Attachments")
    var selected by remember { mutableStateOf(setOf<String>()) }

    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        filters.forEach { filter ->
            FilterChip(
                selected = filter in selected,
                onClick = {
                    selected = if (filter in selected) selected - filter else selected + filter
                },
            ) {
                Text(filter)
            }
        }
    }
}
// <sample/>
