package com.dev.codesamples.samples.textfield

import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import com.dev.kore.components.text.Text
import com.dev.kore.components.textFields.OutlinedTextField


// <sample id="textfield-basic">

@Composable
fun TextFieldBasicSample() {
    val email = remember { TextFieldState("") }
    OutlinedTextField(
        state = email,
        label = { Text("Email Address") },
        placeholder = { Text("example@domain.com") }
    )
}

// <sample/>
