package com.dev.codesamples.samples.splitfab

import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.dev.kore.components.floatingActionButton.LeadingItem
import com.dev.kore.components.floatingActionButton.SplitFloatingActionButton
import com.dev.kore.components.floatingActionButton.TrailingItem
import com.dev.kore.components.icon.Icon
import com.dev.kore.components.text.Text
import com.dev.kore.themes.KoreTheme
import com.phosphor.icons.PhIcons
import com.phosphor.icons.regular.CaretDown
import com.phosphor.icons.regular.Plus

// <sample id="splitfab-basic">
@Composable
fun SplitFabBasicSample() {
    SplitFloatingActionButton(
        shape = KoreTheme.shapes.xl,
    ) {
        LeadingItem(onClick = { /* compose */ }) {
            Icon(imageVector = PhIcons.Regular.Plus, contentDescription = "Add")
            Spacer(modifier = Modifier.width(8.dp))
            Text("Add", textStyle = KoreTheme.typography.title2)
        }

        TrailingItem(onClick = { /* more options */ }) {
            Icon(imageVector = PhIcons.Regular.CaretDown, contentDescription = "More")
        }
    }
}
// <sample/>
