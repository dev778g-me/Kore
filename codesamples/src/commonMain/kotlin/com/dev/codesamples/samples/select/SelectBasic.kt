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

// <sample id="select-basic">
@Composable
fun SelectBasicSample() {
    val fruits = listOf("Apple", "Banana", "Cherry", "Mango")
    var selected by remember { mutableStateOf(0) }
    var expanded by remember { mutableStateOf(false) }

    Select(
        expanded = expanded,
        onExpandedChange = { expanded = true },
        onDismissRequest = { expanded = false },
        modifier = Modifier.width(240.dp),
        trailingContent = {
            Icon(PhIcons.Regular.CaretDown, contentDescription = null)
        },
        menuContent = {
            SelectGroup {
                fruits.forEachIndexed { index, fruit ->
                    SelectGroupItem(
                        selected = selected == index,
                        onClick = {
                            selected = index
                            expanded = false
                        },
                    ) {
                        Text(fruit)
                    }
                }
            }
        },
    ) {
        Text(fruits[selected])
    }
}
// <sample/>
