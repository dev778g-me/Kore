package com.dev.codesamples.samples.popover

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.dev.kore.components.buttons.GhostButton
import com.dev.kore.components.buttons.PrimaryButton
import com.dev.kore.components.popover.PopOver
import com.dev.kore.components.popover.PopoverPositions
import com.dev.kore.components.text.Text
import com.dev.kore.themes.KoreTheme

// <sample id="popover-basic">
@Composable
fun PopoverBasicSample() {
    var visible by remember { mutableStateOf(false) }

    Box {
        PrimaryButton(onClick = { visible = !visible }) { Text("Show popover") }

        PopOver(
            visible = visible,
            onDismissRequest = { visible = false },
            position = PopoverPositions.Bottom,
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(KoreTheme.sizes.xs)) {
                Text("Popover title", textStyle = KoreTheme.typography.title3)
                Text(
                    "This is arbitrary content shown in an anchored popup.",
                    textStyle = KoreTheme.typography.body3,
                    color = KoreTheme.colorScheme.onBackGroundVariant,
                )
                Row(horizontalArrangement = Arrangement.spacedBy(KoreTheme.sizes.xs)) {
                    GhostButton(onClick = { visible = false }) { Text("Cancel") }
                    PrimaryButton(onClick = { visible = false }) { Text("Confirm") }
                }
            }
        }
    }
}
// <sample/>
