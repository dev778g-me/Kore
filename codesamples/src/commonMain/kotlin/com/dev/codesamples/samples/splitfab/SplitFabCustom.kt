package com.dev.codesamples.samples.splitfab

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.dev.kore.components.floatingActionButton.FloatingActionButtonDefaults
import com.dev.kore.components.floatingActionButton.Item
import com.dev.kore.components.floatingActionButton.SplitFloatingActionButton
import com.dev.kore.components.icon.Icon
import com.dev.kore.components.text.Text
import com.dev.kore.themes.KoreTheme
import com.phosphor.icons.PhIcons
import com.phosphor.icons.regular.DotsThree
import com.phosphor.icons.regular.Plus

// <sample id="splitfab-custom">
@Composable
fun SplitFabCustomSample() {
    SplitFloatingActionButton(shape = KoreTheme.shapes.xl) {
        Item(
            onClick = { /* primary action */ },
            showSeparator = true,
            shape = FloatingActionButtonDefaults.defaultStartFabShape,
            colors = FloatingActionButtonDefaults.defaultFloatingActionButtonColors(
                containerColor = KoreTheme.colorScheme.surface,
                contentColor = KoreTheme.colorScheme.onSurface,
            ),
        ) {
            Icon(imageVector = PhIcons.Regular.Plus, contentDescription = null)
            Spacer(modifier = Modifier.width(8.dp))
            Text("Save as draft", textStyle = KoreTheme.typography.title2)
        }

        Item(
            onClick = { /* more options */ },
            showSeparator = false,
            shape = FloatingActionButtonDefaults.defaultEndFabShape,
            colors = FloatingActionButtonDefaults.defaultFloatingActionButtonColors(
                containerColor = KoreTheme.colorScheme.surface,
                contentColor = KoreTheme.colorScheme.onSurface,
            ),
        ) {
            Icon(imageVector = PhIcons.Regular.DotsThree, contentDescription = "More options")
        }
    }
}
// <sample/>
