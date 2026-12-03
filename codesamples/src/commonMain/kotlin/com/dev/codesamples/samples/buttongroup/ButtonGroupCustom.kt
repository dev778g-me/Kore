package com.dev.codesamples.samples.buttongroup

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.dev.kore.components.buttonGroup.ButtonGroup
import com.dev.kore.components.buttonGroup.ButtonGroupDefaults
import com.dev.kore.components.buttonGroup.ToggleButtonItem
import com.dev.kore.components.icon.Icon
import com.dev.kore.components.text.Text
import com.dev.kore.themes.KoreTheme
import com.phosphor.icons.PhIcons
import com.phosphor.icons.regular.Star

// <sample id="buttongroup-custom">
@Composable
fun ButtonGroupCustomSample() {
    var pinned by remember { mutableStateOf(false) }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        ButtonGroup {
            ToggleButtonItem(
                selected = pinned,
                onClick = { pinned = !pinned },
                showSeparator = false,
                colors = ButtonGroupDefaults.defaultToggleButtonColors(
                    selectedContainerColor = KoreTheme.colorScheme.primary,
                    selectedContentColor = KoreTheme.colorScheme.onPrimary,
                ),
            ) {
                Icon(imageVector = PhIcons.Regular.Star, contentDescription = null)
                Text(
                    text = "Starred",
                    modifier = Modifier.padding(start = 4.dp),
                )
            }
        }
    }
}
// <sample/>
