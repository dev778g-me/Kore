package com.dev.codesamples.samples.fab

import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.dev.kore.components.floatingActionButton.FloatingActionButton
import com.dev.kore.components.icon.Icon
import com.phosphor.icons.PhIcons
import com.phosphor.icons.regular.Plus

// <sample id="fab-disabled">
@Composable
fun FabDisabledSample() {
    FloatingActionButton(
        onClick = { /* never called */ },
        enabled = false,
    ) {
        Icon(
            imageVector = PhIcons.Regular.Plus,
            contentDescription = "Add",
            modifier = Modifier.size(20.dp),
        )
    }
}
// <sample/>
