package com.dev.codesamples.samples.buttongroup

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.dev.kore.components.buttonGroup.ButtonGroup
import com.dev.kore.components.buttonGroup.ClickableButtonItem
import com.dev.kore.components.text.Text

// <sample id="buttongroup-actions">
@Composable
fun ButtonGroupActionSample() {
    var lastAction by remember { mutableStateOf("none") }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.padding(16.dp),
    ) {
        ButtonGroup {
            ClickableButtonItem(onClick = { lastAction = "copied" }) { Text("Copy") }
            ClickableButtonItem(onClick = { lastAction = "shared" }) { Text("Share") }
            ClickableButtonItem(
                onClick = { lastAction = "exported" },
                enabled = false,
                showSeparator = false,
            ) { Text("Export") }
        }

        Text("Last action: $lastAction")
    }
}
// <sample/>
