package com.dev.kore.shared.components.overlays

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.dev.kore.components.avatar.Avatar
import com.dev.kore.components.buttons.GhostButton
import com.dev.kore.components.buttons.PrimaryButton
import com.dev.kore.components.popover.PopOver
import com.dev.kore.components.popover.PopoverPositions
import com.dev.kore.components.text.Text
import com.dev.kore.shared.components.DemoBlock
import com.dev.kore.shared.components.DemoPage
import com.dev.kore.themes.KoreTheme

@Composable
fun PopoverDemo() {
    DemoPage {
        DemoBlock(title = "Basic popover") {
            Column(verticalArrangement = Arrangement.spacedBy(KoreTheme.sizes.sm)) {
                Text(
                    text = "An anchored popup with arbitrary content. Tap the anchor to toggle.",
                    textStyle = KoreTheme.typography.body3,
                    color = KoreTheme.colorScheme.onBackGroundVariant,
                )
                var visible by remember { mutableStateOf(false) }
                Box {
                    PrimaryButton(onClick = { visible = !visible }) { Text("Show popover") }
                    PopOver(
                        visible = visible,
                        onDismissRequest = { visible = false },
                        position = PopoverPositions.Bottom,
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(KoreTheme.sizes.xs)) {
                            Text("Popover title", textStyle = KoreTheme.typography.title3)
                            Text(
                                "This is arbitrary content shown in an anchored popup.",
                                textStyle = KoreTheme.typography.body3,
                                color = KoreTheme.colorScheme.onBackGroundVariant,
                            )
                            Row(horizontalArrangement = Arrangement.spacedBy(KoreTheme.sizes.xs)) {
                                GhostButton(onClick = { visible = false }) { Text("Cancel") }
                                PrimaryButton(onClick = { visible = false }) { Text("Confirm") }
                            }
                        }
                    }
                }
            }
        }

        DemoBlock(title = "Positions") {
            Column(verticalArrangement = Arrangement.spacedBy(KoreTheme.sizes.sm)) {
                Text(
                    text = "Four placement options relative to the anchor.",
                    textStyle = KoreTheme.typography.body3,
                    color = KoreTheme.colorScheme.onBackGroundVariant,
                )
                Row(horizontalArrangement = Arrangement.spacedBy(KoreTheme.sizes.sm)) {
                    listOf(
                        PopoverPositions.Top,
                        PopoverPositions.Bottom,
                        PopoverPositions.Left,
                        PopoverPositions.Right,
                    ).forEach { pos ->
                        var v by remember { mutableStateOf(false) }
                        Box {
                            PrimaryButton(onClick = { v = !v }) { Text(pos.name) }
                            PopOver(
                                visible = v,
                                onDismissRequest = { v = false },
                                position = pos,
                            ) {
                                Text("Positioned $pos", textStyle = KoreTheme.typography.label1)
                            }
                        }
                    }
                }
            }
        }

        DemoBlock(title = "Rich content") {
            var visible by remember { mutableStateOf(false) }
            Box {
                PrimaryButton(onClick = { visible = !visible }) { Text("User card") }
                PopOver(
                    visible = visible,
                    onDismissRequest = { visible = false },
                    position = PopoverPositions.Bottom,
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(KoreTheme.sizes.sm),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Avatar(avatarSize = 40.dp) {
                            Text("AB", textStyle = KoreTheme.typography.label1)
                        }
                        Column(verticalArrangement = Arrangement.spacedBy(KoreTheme.sizes.xxs)) {
                            Text("Alice Brown", textStyle = KoreTheme.typography.title3)
                            Text(
                                "Product designer",
                                textStyle = KoreTheme.typography.body3,
                                color = KoreTheme.colorScheme.onBackGroundVariant,
                            )
                        }
                    }
                }
            }
        }
    }
}
