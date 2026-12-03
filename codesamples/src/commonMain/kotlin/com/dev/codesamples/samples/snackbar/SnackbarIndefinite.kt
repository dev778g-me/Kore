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
import com.dev.kore.components.snackbar.SnackDuration
import com.dev.kore.components.snackbar.SnackHost
import com.dev.kore.components.snackbar.SnackHostState
import com.dev.kore.components.snackbar.SnackPosition
import com.dev.kore.components.snackbar.SnackResult
import com.dev.kore.components.text.Text
import com.dev.kore.themes.KoreTheme
import kotlinx.coroutines.launch

// <sample id="snackbar-indefinite">
@Composable
fun SnackbarIndefiniteSample() {
    val hostState = remember { SnackHostState() }
    val scope = rememberCoroutineScope()

    Box(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(KoreTheme.sizes.sm),
        ) {
            PrimaryButton(
                onClick = {
                    scope.launch {
                        hostState.showSnackbar(
                            message = "Stays until dismissed",
                            duration = SnackDuration.Indefinite,
                            withCloseIcon = true,
                        )
                    }
                },
            ) { Text("Indefinite") }

            PrimaryButton(
                onClick = {
                    scope.launch {
                        val result = hostState.showSnackbar(
                            message = "Deleted 3 items",
                            actionLabel = "Undo",
                            duration = SnackDuration.Long,
                        )
                        if (result == SnackResult.ActionPerformed) {
                            // user tapped Undo
                        }
                    }
                },
            ) { Text("With Undo result") }
        }

        SnackHost(
            hostState = hostState,
            position = SnackPosition.Bottom,
            modifier = Modifier.align(Alignment.BottomCenter),
        )
    }
}
// <sample/>
