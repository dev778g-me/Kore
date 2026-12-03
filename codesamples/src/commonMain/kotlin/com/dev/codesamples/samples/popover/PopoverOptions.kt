package com.dev.codesamples.samples.popover

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.dev.kore.components.buttons.PrimaryButton
import com.dev.kore.components.popover.PopOver
import com.dev.kore.components.popover.PopoverPositions
import com.dev.kore.components.select.SelectGroupItem
import com.dev.kore.components.text.Text
import com.dev.kore.themes.KoreTheme

// <sample id="popover-options">
@Composable
fun PopoverOptionsSample() {
    var choice by remember { mutableStateOf("Option A") }
    var visible by remember { mutableStateOf(false) }

    Box {
        PrimaryButton(onClick = { visible = !visible }) { Text(choice) }

        PopOver(
            visible = visible,
            onDismissRequest = { visible = false },
            position = PopoverPositions.Bottom,
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(KoreTheme.sizes.xxs)) {
                listOf("Option A", "Option B", "Option C").forEach { option ->
                    SelectGroupItem(
                        selected = choice == option,
                        onClick = {
                            choice = option
                            visible = false
                        },
                    ) {
                        Text(option)
                    }
                }
            }
        }
    }
}
// <sample/>
