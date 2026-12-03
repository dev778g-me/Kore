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
import com.dev.kore.components.icon.Icon
import com.dev.kore.components.text.Text
import com.phosphor.icons.PhIcons
import com.phosphor.icons.regular.Check

// <sample id="filterchip-icon">
@Composable
fun FilterChipIconSample() {
    val filters = listOf("Images", "Videos", "Audio")
    var selected by remember { mutableStateOf(setOf("Images")) }

    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        filters.forEach { filter ->
            val isSelected = filter in selected
            FilterChip(
                selected = isSelected,
                onClick = {
                    selected = if (isSelected) selected - filter else selected + filter
                },
                trailingIcon = if (isSelected) {
                    { Icon(PhIcons.Regular.Check, contentDescription = "Active") }
                } else null,
            ) {
                Text(filter)
            }
        }
    }
}
// <sample/>
