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
import com.dev.kore.components.snackbar.SnackHost
import com.dev.kore.components.snackbar.SnackHostState
import com.dev.kore.components.snackbar.SnackPosition
import com.dev.kore.components.snackbar.SnackBarType
import com.dev.kore.components.text.Text
import kotlinx.coroutines.launch

// <sample id="snackbar-basic">
@Composable
fun SnackbarBasicSample() {
    val hostState = remember { SnackHostState() }
    val scope = rememberCoroutineScope()

    Box(modifier = Modifier.fillMaxWidth()) {
        PrimaryButton(
            modifier = Modifier.align(Alignment.Center),
            onClick = {
                scope.launch {
                    hostState.showSnackbar(
                        message = "Saved successfully",
                        type = SnackBarType.Success,
                    )
                }
            },
        ) { Text("Save") }

        SnackHost(
            hostState = hostState,
            position = SnackPosition.Bottom,
            modifier = Modifier.align(Alignment.BottomCenter),
        )
    }
}
// <sample/>
