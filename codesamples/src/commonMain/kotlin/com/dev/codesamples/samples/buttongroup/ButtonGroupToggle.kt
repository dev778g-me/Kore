package com.dev.codesamples.samples.buttongroup

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import com.dev.kore.components.buttonGroup.ButtonGroup
import com.dev.kore.components.buttonGroup.ToggleButtonItem
import com.dev.kore.components.text.Text
import com.dev.kore.themes.KoreTheme

// <sample id="buttongroup-toggle">
@Composable
fun ButtonGroupToggleSample() {
    var selected by remember { mutableStateOf(setOf("Bold")) }

    fun toggle(option: String) {
        selected = if (option in selected) selected - option else selected + option
    }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        ButtonGroup {
            ToggleButtonItem(
                selected = "Bold" in selected,
                onClick = { toggle("Bold") },
            ) { Text("Bold") }

            ToggleButtonItem(
                selected = "Italic" in selected,
                onClick = { toggle("Italic") },
            ) { Text("Italic") }

            ToggleButtonItem(
                selected = "Underline" in selected,
                onClick = { toggle("Underline") },
                showSeparator = false,
            ) { Text("Underline") }
        }

        Text(
            text = selected.joinToString(" · ").ifEmpty { "Nothing selected" },
            textStyle = KoreTheme.typography.body3,
            color = KoreTheme.colorScheme.onBackGroundVariant,
        )
    }
}
// <sample/>
