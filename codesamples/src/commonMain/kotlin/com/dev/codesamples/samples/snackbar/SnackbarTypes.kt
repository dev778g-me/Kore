package com.dev.codesamples.samples.snackbar

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.dev.kore.components.buttons.PrimaryButton
import com.dev.kore.components.icon.Icon
import com.dev.kore.components.snackbar.SnackHost
import com.dev.kore.components.snackbar.SnackHostState
import com.dev.kore.components.snackbar.SnackPosition
import com.dev.kore.components.snackbar.SnackBarType
import com.dev.kore.components.text.Text
import com.dev.kore.themes.KoreTheme
import com.phosphor.icons.PhIcons
import com.phosphor.icons.regular.Bell
import kotlinx.coroutines.launch

// <sample id="snackbar-types">
@Composable
fun SnackbarTypesSample() {
    val hostState = remember { SnackHostState() }
    val scope = rememberCoroutineScope()

    Box(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.align(Alignment.Center),
            verticalArrangement = Arrangement.spacedBy(KoreTheme.sizes.sm),
        ) {
            PrimaryButton(
                modifier = Modifier.fillMaxWidth(),
                onClick = {
                    scope.launch {
                        hostState.showSnackbar(
                            message = "Saved successfully",
                            type = SnackBarType.Success,
                        )
                    }
                },
            ) { Text("Success") }

            PrimaryButton(
                modifier = Modifier.fillMaxWidth(),
                onClick = {
                    scope.launch {
                        hostState.showSnackbar(
                            message = "Something went wrong",
                            type = SnackBarType.Error,
                            actionLabel = "Retry",
                        )
                    }
                },
            ) { Text("Error + action") }

            PrimaryButton(
                modifier = Modifier.fillMaxWidth(),
                onClick = {
                    scope.launch {
                        hostState.showSnackbar(
                            message = "Heads up",
                            type = SnackBarType.Warning,
                            leadingIcon = { Icon(PhIcons.Regular.Bell, contentDescription = null) },
                            withCloseIcon = true,
                        )
                    }
                },
            ) { Text("Warning + icon") }
        }

        SnackHost(
            hostState = hostState,
            position = SnackPosition.Bottom,
            modifier = Modifier.align(Alignment.BottomCenter),
        )
    }
}
// <sample/>
