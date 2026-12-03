package com.dev.codesamples.samples.actionchip

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import com.dev.kore.components.chip.ActionChip
import com.dev.kore.components.chip.ChipDefaults
import com.dev.kore.components.text.Text
import com.dev.kore.themes.KoreTheme

// <sample id="actionchip-custom">
@Composable
fun ActionChipCustomSample() {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        ActionChip(
            onClick = { /* join */ },
            colors = ChipDefaults.defaultActionChipColors(
                containerColor = KoreTheme.colorScheme.primary,
                contentColor = KoreTheme.colorScheme.onPrimary,
                borderColor = androidx.compose.ui.graphics.Color.Transparent,
            ),
        ) {
            Text("Join")
        }

        ActionChip(
            onClick = { /* disabled-style usage still clickable */ },
            elevation = 0.dp,
            borderWidth = 0.dp,
        ) {
            Text("Flat")
        }
    }
}
// <sample/>
