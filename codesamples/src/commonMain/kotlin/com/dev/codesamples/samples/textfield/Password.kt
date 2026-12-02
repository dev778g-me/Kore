package com.dev.codesamples.samples.textfield

import androidx.compose.foundation.text.input.OutputTransformation
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.text.input.KeyboardType
import com.dev.kore.components.icon.Icon
import com.dev.kore.components.text.Text
import com.dev.kore.components.textFields.OutlinedTextField
import com.phosphor.icons.PhIcons
import com.phosphor.icons.regular.Eye
import com.phosphor.icons.regular.Lock


// <sample id="textfield-password">

@Composable
fun TextFieldPasswordSample() {
    val password = remember { TextFieldState("") }
    val isError = password.text.isNotEmpty() && password.text.length < 8

    val passwordMask = remember {
        OutputTransformation {
            val len = length
            replace(0, len, "•".repeat(len))
        }
    }

    var showPassword by remember { mutableStateOf(false) }

    OutlinedTextField(
        state = password,
        label = { Text("Password") },
        leadingIcon = {
            Icon(imageVector = PhIcons.Regular.Lock, contentDescription = null)
        },
        trailingIcon = {
            Icon(imageVector = PhIcons.Regular.Eye, contentDescription = "Toggle visibility")
        },
        description = {
            if (isError) {
                Text("Password must be at least 8 characters.")
            } else {
                Text("Use a secure, unique password.")
            }
        },
        isError = isError,
        outputTransformation = if (showPassword) null else passwordMask,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password)
    )
}

// <sample/>
