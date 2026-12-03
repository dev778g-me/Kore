package com.dev.codesamples.samples.select

import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.dev.kore.components.icon.Icon
import com.dev.kore.components.select.Select
import com.dev.kore.components.select.SelectGroup
import com.dev.kore.components.select.SelectGroupItem
import com.dev.kore.components.text.Text
import com.phosphor.icons.PhIcons
import com.phosphor.icons.regular.CaretDown
import com.phosphor.icons.regular.Globe

// <sample id="select-leading-icon">
@Composable
fun SelectLeadingIconSample() {
    val timezones = listOf("UTC−05:00", "UTC+00:00", "UTC+05:30", "UTC+09:00")
    var timezone by remember { mutableStateOf("UTC+05:30") }
    var expanded by remember { mutableStateOf(false) }

    Select(
        expanded = expanded,
        onExpandedChange = { expanded = true },
        onDismissRequest = { expanded = false },
        modifier = Modifier.width(240.dp),
        leadingContent = { Icon(PhIcons.Regular.Globe, contentDescription = null) },
        trailingContent = { Icon(PhIcons.Regular.CaretDown, contentDescription = null) },
        menuContent = {
            SelectGroup {
                timezones.forEach { zone ->
                    SelectGroupItem(
                        selected = timezone == zone,
                        onClick = {
                            timezone = zone
                            expanded = false
                        },
                    ) {
                        Text(zone)
                    }
                }
            }
        },
    ) {
        Text(timezone)
    }
}
// <sample/>
