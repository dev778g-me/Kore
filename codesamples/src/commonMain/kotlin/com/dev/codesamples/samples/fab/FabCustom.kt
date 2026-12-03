package com.dev.codesamples.samples.fab

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.dev.kore.components.floatingActionButton.FloatingActionButton
import com.dev.kore.components.floatingActionButton.FloatingActionButtonDefaults
import com.dev.kore.components.icon.Icon
import com.dev.kore.components.text.Text
import com.dev.kore.themes.KoreTheme
import com.phosphor.icons.PhIcons
import com.phosphor.icons.regular.Plus

// <sample id="fab-custom">
@Composable
fun FabCustomSample() {
    FloatingActionButton(
        onClick = { /* compose */ },
        shape = CircleShape,
        elevation = 4.dp,
        colors = FloatingActionButtonDefaults.defaultFloatingActionButtonColors(
            containerColor = KoreTheme.colorScheme.complementary,
            contentColor = KoreTheme.colorScheme.onComplementary,
        ),
    ) {
        Icon(
            imageVector = PhIcons.Regular.Plus,
            contentDescription = null,
            modifier = Modifier.padding(end = 8.dp),
        )
        Text("New note")
    }
}
// <sample/>
