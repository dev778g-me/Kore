package com.dev.codesamples.samples.select

import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.dev.kore.components.icon.Icon
import com.dev.kore.components.select.Select
import com.dev.kore.components.text.Text
import com.phosphor.icons.PhIcons
import com.phosphor.icons.regular.CaretDown

// <sample id="select-error">
@Composable
fun SelectErrorSample() {
    Select(
        expanded = false,
        onExpandedChange = {},
        onDismissRequest = {},
        modifier = Modifier.width(240.dp),
        error = true,
        trailingContent = { Icon(PhIcons.Regular.CaretDown, contentDescription = null) },
        menuContent = {},
    ) {
        Text("Pick a required value")
    }
}
// <sample/>
