package com.dev.kore.shared.components.overlays

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.layout
import androidx.compose.ui.unit.dp
import com.dev.kore.components.buttons.ButtonDefaults
import com.dev.kore.components.buttons.PrimaryButton
import com.dev.kore.components.icon.Icon
import com.dev.kore.components.scaffold.Scaffold
import com.dev.kore.components.snackbar.SnackDuration
import com.dev.kore.components.snackbar.SnackBarType
import com.dev.kore.components.snackbar.SnackHost
import com.dev.kore.components.snackbar.SnackHostState
import com.dev.kore.components.snackbar.SnackPosition
import com.dev.kore.components.text.Text
import com.dev.kore.shared.components.DemoBlock
import com.dev.kore.shared.components.DemoPage
import com.dev.kore.themes.KoreTheme
import com.phosphor.icons.PhIcons
import com.phosphor.icons.regular.Bell
import kotlinx.coroutines.launch

@Composable
fun SnackbarDemo() {
    val hostState = remember { SnackHostState() }
    val scope = rememberCoroutineScope()

    Scaffold(

        snackBar = {
            SnackHost(hostState = hostState, position = SnackPosition.Bottom, paddingValues = PaddingValues(0.dp))
        },
        snackBarAlignment = Alignment.BottomCenter,
    ) { padding ->
        DemoPage {
            DemoBlock(title = "Snackbar") {
                Column(
                    verticalArrangement = Arrangement.spacedBy(KoreTheme.sizes.sm),
                    modifier = Modifier.padding(padding),
                ) {
                    Text(
                        text = "A short message at the bottom of the screen, with optional action and dismiss.",
                        textStyle = KoreTheme.typography.body3,
                        color = KoreTheme.colorScheme.onBackGroundVariant,
                    )
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally,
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
                        }) { Text("Success") }
                        PrimaryButton(
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.primaryButtonColors(
                                containerColor = KoreTheme.colorScheme.error,
                                contentColor = KoreTheme.colorScheme.onError
                            ),
                            onClick = {
                            scope.launch {
                                hostState.showSnackbar(
                                    message = "Something went wrong",
                                    type = SnackBarType.Error,
                                    actionLabel = "Retry",
                                )
                            }
                        }) { Text("Error + action") }
                        PrimaryButton(
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.primaryButtonColors(
                                containerColor = KoreTheme.colorScheme.complementary,
                                contentColor = KoreTheme.colorScheme.onComplementary
                            ),
                            onClick = {
                            scope.launch {
                                hostState.showSnackbar(
                                    message = "Heads up",
                                    type = SnackBarType.Warning,
                                    leadingIcon = { Icon(PhIcons.Regular.Bell, contentDescription = null) },
                                    withCloseIcon = true,
                                )
                            }
                        }) { Text("Warning + icon") }
                        PrimaryButton(
                            modifier = Modifier.fillMaxWidth(),

                            onClick = {
                            scope.launch {
                                hostState.showSnackbar(
                                    message = "Stays until dismissed",
                                    duration = SnackDuration.Indefinite,
                                    withCloseIcon = true,
                                )
                            }
                        }) { Text("Indefinite") }
                    }
                }
            }
        }
    }
}
