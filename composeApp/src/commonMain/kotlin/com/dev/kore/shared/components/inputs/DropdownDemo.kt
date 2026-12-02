package com.dev.kore.shared.components.inputs

import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.dev.kore.components.buttons.GhostIconButton
import com.dev.kore.components.buttons.OutlinedIconButton
import com.dev.kore.components.dropdown.DropDown
import com.dev.kore.components.dropdown.ClickableItem
import com.dev.kore.components.dropdown.SelectableItem
import com.dev.kore.components.icon.Icon
import com.dev.kore.components.separators.HorizontalSeparator
import com.dev.kore.components.text.Text
import com.dev.kore.shared.components.DemoBlock
import com.dev.kore.shared.components.DemoPage
import com.dev.kore.themes.KoreTheme
import com.phosphor.icons.PhIcons
import com.phosphor.icons.regular.Copy
import com.phosphor.icons.regular.DotsThreeVertical
import com.phosphor.icons.regular.PencilLine
import com.phosphor.icons.regular.ShareNetwork
import com.phosphor.icons.regular.Trash
import com.phosphor.icons.regular.User

@Composable
fun DropdownDemo() {
    var expanded by remember { mutableStateOf(false) }
    var lastAction by remember { mutableStateOf("none") }

    fun choose(action: String) {
        lastAction = action
        expanded = false
    }

    DemoPage {
        DemoBlock(title = "Context menu") {
            Box {
                OutlinedIconButton(onClick = { expanded = true }) {
                    Icon(PhIcons.Regular.DotsThreeVertical, contentDescription = "More options")
                }

                DropDown(
                    expanded = expanded,
                    onDismissRequest = { expanded = false },
                ) {
                    ClickableItem(
                        title = { Text("My profile") },
                        onClick = { choose("My profile") },
                        leading = { Icon(PhIcons.Regular.User, contentDescription = null) },
                    )
                    ClickableItem(
                        title = { Text("Edit") },
                        onClick = { choose("Edit") },
                        leading = { Icon(PhIcons.Regular.PencilLine, contentDescription = null) },
                    )
                    ClickableItem(
                        title = { Text("Share") },
                        onClick = { choose("Share") },
                        leading = { Icon(PhIcons.Regular.ShareNetwork, contentDescription = null) },
                    )
                    HorizontalSeparator()
                    ClickableItem(
                        title = { Text("Delete") },
                        onClick = { choose("Delete") },
                        leading = { Icon(PhIcons.Regular.Trash, contentDescription = null) },
                    )
                }
            }
        }

        DemoBlock(title = "Plain actions") {
            var plainExpanded by remember { mutableStateOf(false) }
            var plainAction by remember { mutableStateOf("none") }

            Box {
                OutlinedIconButton(onClick = { plainExpanded = true }) {
                    Icon(PhIcons.Regular.DotsThreeVertical, contentDescription = "More options")
                }

                DropDown(
                    expanded = plainExpanded,
                    onDismissRequest = { plainExpanded = false },
                ) {
                    ClickableItem(
                        title = { Text("Copy link") },
                        onClick = {
                            plainAction = "Copy link"
                            plainExpanded = false
                        },
                    )
                    ClickableItem(
                        title = { Text("Duplicate") },
                        onClick = {
                            plainAction = "Duplicate"
                            plainExpanded = false
                        },
                    )
                    ClickableItem(
                        title = { Text("Disabled") },
                        onClick = {},
                        enabled = false,
                    )
                }
            }

            Text(
                text = "last action = $plainAction",
                textStyle = KoreTheme.typography.body3,
                color = KoreTheme.colorScheme.onBackGroundVariant,
            )
        }

        DemoBlock(title = "Trailing icon") {
            var trailingExpanded by remember { mutableStateOf(false) }

            Box {
                GhostIconButton(onClick = { trailingExpanded = true }) {
                    Icon(PhIcons.Regular.Copy, contentDescription = "Open menu")
                }

                DropDown(
                    expanded = trailingExpanded,
                    onDismissRequest = { trailingExpanded = false },
                ) {
                    ClickableItem(
                        title = { Text("Copy") },
                        onClick = { trailingExpanded = false },
                        trailing = { Icon(PhIcons.Regular.Copy, contentDescription = null) },
                    )
                    ClickableItem(
                        title = { Text("Share") },
                        onClick = { trailingExpanded = false },
                        trailing = { Icon(PhIcons.Regular.ShareNetwork, contentDescription = null) },
                    )
                }
            }
        }

        DemoBlock(title = "Selectable items") {
            var selExpanded by remember { mutableStateOf(false) }
            var selected by remember { mutableStateOf(0) }
            val options = listOf("Small", "Medium", "Large")

            Box {
                OutlinedIconButton(onClick = { selExpanded = true }) {
                    Icon(PhIcons.Regular.DotsThreeVertical, contentDescription = "Size")
                }

                DropDown(
                    expanded = selExpanded,
                    onDismissRequest = { selExpanded = false },
                ) {
                    options.forEachIndexed { index, label ->
                        SelectableItem(
                            showCheckIcon = true,
                            selected = selected == index,
                            onSelected = {
                                selected = index
                              //  selExpanded = false
                            },
                            title = { Text(label) },
                        )
                    }
                }
            }

            Text(
                text = "selected = ${options[selected]}",
                textStyle = KoreTheme.typography.body3,
                color = KoreTheme.colorScheme.onBackGroundVariant,
            )
        }

        DemoBlock(title = "Live value") {
            Text(
                text = "last action = $lastAction",
                textStyle = KoreTheme.typography.body3,
                color = KoreTheme.colorScheme.onBackGroundVariant,
            )
        }
    }
}
