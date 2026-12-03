package com.dev.codesamples.samples.popover

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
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
import com.dev.kore.components.text.Text
import com.dev.kore.themes.KoreTheme

// <sample id="popover-custom">
@Composable
fun PopoverCustomSample() {
    var visible by remember { mutableStateOf(false) }

    Box {
        PrimaryButton(onClick = { visible = !visible }) { Text("Upgrade") }

        PopOver(
            visible = visible,
            onDismissRequest = { visible = false },
            position = PopoverPositions.Right,
            containerColor = KoreTheme.colorScheme.primary,
            contentColor = KoreTheme.colorScheme.onPrimary,
            shape = KoreTheme.shapes.lg,
            elevation = 16.dp,
        ) {
            Column(
                modifier = Modifier.padding(KoreTheme.sizes.md),
                verticalArrangement = Arrangement.spacedBy(KoreTheme.sizes.sm),
            ) {
                Text("Upgrade required", textStyle = KoreTheme.typography.title3)
                Text(
                    "This surface uses primary colours and a larger radius.",
                    textStyle = KoreTheme.typography.body3,
                )
                PrimaryButton(onClick = { visible = false }) { Text("See plans") }
            }
        }
    }
}
// <sample/>
