package com.dev.kore.shared.components.inputs

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.input.OutputTransformation
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.dev.kore.components.buttons.GhostIconButton
import com.dev.kore.components.icon.Icon
import com.dev.kore.components.text.Text
import com.dev.kore.components.textFields.OutlinedTextField
import com.dev.kore.shared.components.DemoBlock
import com.dev.kore.shared.components.DemoPage
import com.dev.kore.themes.KoreTheme
import com.phosphor.icons.PhIcons
import com.phosphor.icons.regular.Envelope
import com.phosphor.icons.regular.Eye
import com.phosphor.icons.regular.User

@Composable
fun TextFieldDemo() {
    val name = remember { TextFieldState("") }
    val email = remember { TextFieldState("ada@kore.dev") }
    val invalidEmail = remember { TextFieldState("ada@") }
    val password = remember { TextFieldState("hunter2") }
    var showPassword by remember { mutableStateOf(false) }
    val bio = remember { TextFieldState("") }
    val disabled = remember { TextFieldState("Read only") }

    val passwordMask = remember {
        OutputTransformation {
            val len = length
            replace(0, len, "•".repeat(len))
        }
    }

    DemoPage {
        DemoBlock(title = "Basic") {
            OutlinedTextField(
                state = name,
                label = { Text("Full name") },
                placeholder = { Text("Ada Lovelace") },
                modifier = Modifier.fillMaxWidth(),
            )
        }

        DemoBlock(title = "With description and leading icon") {
            OutlinedTextField(
                state = email,
                label = { Text("Email") },
                description = { Text("We only use it for receipts.") },
                leadingIcon = {
                    Icon(PhIcons.Regular.Envelope, contentDescription = null)
                },
                modifier = Modifier.fillMaxWidth(),
            )
        }

        DemoBlock(title = "Password with trailing action") {
            OutlinedTextField(
                state = password,
                label = { Text("Password") },
                lineLimits = TextFieldLineLimits.SingleLine,
                outputTransformation = if (showPassword) null else passwordMask,
                trailingIcon = {
                    GhostIconButton(onClick = { showPassword = !showPassword }) {
                        Icon(
                            imageVector = PhIcons.Regular.Eye,
                            contentDescription = if (showPassword) "Hide password" else "Show password",
                        )
                    }
                },
                modifier = Modifier.fillMaxWidth(),
            )
        }

        DemoBlock(title = "Error") {
            OutlinedTextField(
                state = invalidEmail,
                label = { Text("Email") },
                isError = true,
                description = { Text("Enter a valid email address.") },
                modifier = Modifier.fillMaxWidth(),
            )
        }

        DemoBlock(title = "Multiline") {
            OutlinedTextField(
                state = bio,
                label = { Text("Bio") },
                placeholder = { Text("Tell us something about yourself") },
                lineLimits = TextFieldLineLimits.MultiLine(minHeightInLines = 3, maxHeightInLines = 5),
                modifier = Modifier.fillMaxWidth(),
            )
        }

        DemoBlock(title = "Disabled and read only") {
            Column(verticalArrangement = Arrangement.spacedBy(KoreTheme.sizes.sm)) {
                OutlinedTextField(
                    state = disabled,
                    label = { Text("Disabled") },
                    enabled = false,
                    modifier = Modifier.fillMaxWidth(),
                )
                OutlinedTextField(
                    state = disabled,
                    label = { Text("Read only") },
                    readOnly = true,
                    modifier = Modifier.fillMaxWidth(),
                )
            }
        }

        DemoBlock(title = "Live value") {
            Text(
                text = "name = \"${name.text}\" · email = \"${email.text}\"",
                textStyle = KoreTheme.typography.body3,
                color = KoreTheme.colorScheme.onBackGroundVariant,
            )
        }
    }
}
