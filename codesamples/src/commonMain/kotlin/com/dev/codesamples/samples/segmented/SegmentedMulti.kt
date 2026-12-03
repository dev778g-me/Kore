package com.dev.codesamples.samples.segmented

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.dev.kore.components.segmentedButton.MultiChoiceSegmentedButtonRow
import com.dev.kore.components.segmentedButton.SegmentedButtonItem
import com.dev.kore.components.text.Text

// <sample id="segmented-multi">
@Composable
fun SegmentedMultiSample() {
    val channels = listOf("Push", "Email", "SMS")
    var enabled by remember { mutableStateOf(setOf("Push")) }

    Column {
        MultiChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
            channels.forEachIndexed { index, channel ->
                SegmentedButtonItem(
                    selected = channel in enabled,
                    onSelected = {
                        enabled = if (channel in enabled) enabled - channel else enabled + channel
                    },
                    index = index,
                    itemCount = channels.size,
                ) {
                    Text(channel)
                }
            }
        }
    }
}
// <sample/>
