package com.dev.codesamples.samples.segmented

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.dev.kore.components.segmentedButton.SegmentedButtonDefaults
import com.dev.kore.components.segmentedButton.SegmentedButtonItem
import com.dev.kore.components.segmentedButton.SingleChoiceSegmentedButtonRow
import com.dev.kore.components.text.Text
import com.dev.kore.themes.KoreTheme

// <sample id="segmented-custom">
@Composable
fun SegmentedCustomSample() {
    val views = listOf("Grid", "List")
    var selected by remember { mutableStateOf(0) }

    SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
        views.forEachIndexed { index, label ->
            SegmentedButtonItem(
                selected = selected == index,
                onSelected = { selected = index },
                index = index,
                itemCount = views.size,
                colors = SegmentedButtonDefaults.defaultSegmentedButtonColors(
                    selectedContainerColor = KoreTheme.colorScheme.primary,
                    selectedContentColor = KoreTheme.colorScheme.onPrimary,
                    unselectedContainerColor = KoreTheme.colorScheme.backGroundVariant,
                ),
            ) {
                Text(label)
            }
        }
    }
}
// <sample/>
