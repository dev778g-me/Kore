package com.dev.codesamples.samples.textfield

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import com.dev.kore.components.text.Text
import com.dev.kore.components.textFields.OutlinedTextField


// <sample id="textfield-multiline">

@Composable
fun TextFieldMultilineSample() {
    val bio = remember { TextFieldState("") }
    OutlinedTextField(
        state = bio,
        label = { Text("About Me") },
        placeholder = { Text("Tell us something about yourself") },
        lineLimits = TextFieldLineLimits.MultiLine(minHeightInLines = 4, maxHeightInLines = 10),
        modifier = Modifier.fillMaxWidth()
    )
}

// <sample/>
