package com.dev.codesamples.samples.segmented

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.dev.kore.components.segmentedButton.SingleChoiceSegmentedButtonRow
import com.dev.kore.components.segmentedButton.SegmentedButtonItem
import com.dev.kore.components.text.Text

// <sample id="segmented-single">
@Composable
fun SegmentedSingleSample() {
    val presets = listOf("Day", "Week", "Month")
    var selected by remember { mutableStateOf(0) }

    SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
        presets.forEachIndexed { index, label ->
            SegmentedButtonItem(
                selected = selected == index,
                onSelected = { selected = index },
                index = index,
                itemCount = presets.size,
            ) {
                Text(label)
            }
        }
    }
}
// <sample/>
