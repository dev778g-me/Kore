package com.dev.codesamples.samples.actionchip

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.dev.kore.components.chip.ActionChip
import com.dev.kore.components.icon.Icon
import com.dev.kore.components.text.Text
import com.phosphor.icons.PhIcons
import com.phosphor.icons.regular.Calendar
import com.phosphor.icons.regular.MapPin
import com.phosphor.icons.regular.Sparkle

// <sample id="actionchip-icon">
@Composable
fun ActionChipIconSample() {
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        ActionChip(
            onClick = { /* pick date */ },
            leadingIcon = {
                Icon(
                    imageVector = PhIcons.Regular.Calendar,
                    contentDescription = null,
                    modifier = Modifier.padding(end = 4.dp),
                )
            },
        ) {
            Text("Today")
        }

        ActionChip(
            onClick = { /* nearby */ },
            leadingIcon = {
                Icon(
                    imageVector = PhIcons.Regular.MapPin,
                    contentDescription = null,
                    modifier = Modifier.padding(end = 4.dp),
                )
            },
        ) {
            Text("Nearby")
        }

        ActionChip(onClick = { /* sparkle */ }) {
            Icon(imageVector = PhIcons.Regular.Sparkle, contentDescription = null)
        }
    }
}
// <sample/>
