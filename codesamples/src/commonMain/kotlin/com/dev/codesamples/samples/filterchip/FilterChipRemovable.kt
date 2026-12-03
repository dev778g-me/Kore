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
import com.phosphor.icons.regular.X

// <sample id="filterchip-removable">
@Composable
fun FilterChipRemovableSample() {
    var tags by remember { mutableStateOf(listOf("compose", "kmp", "design")) }

    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        tags.forEach { tag ->
            FilterChip(
                selected = true,
                onClick = { tags = tags - tag },
                trailingIcon = {
                    Icon(PhIcons.Regular.X, contentDescription = "Remove $tag")
                },
            ) {
                Text(tag)
            }
        }

        if (tags.isEmpty()) {
            Text("All tags removed")
        }
    }
}
// <sample/>
