package com.dev.codesamples.samples.pageindicator

import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.dev.kore.components.pageIndicator.DotPageIndicator
import com.dev.kore.components.text.Text
import com.dev.kore.themes.KoreTheme

// <sample id="pageindicator-vertical">
@Composable
fun PageIndicatorVerticalSample() {
    var page by remember { mutableStateOf(0) }

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        modifier = Modifier.padding(16.dp),
    ) {
        DotPageIndicator(
            selectedPage = page,
            pageSize = 4,
            orientation = Orientation.Vertical,
            onPageSelected = { page = it },
        )
        Text(
            text = "page ${page + 1} of 4",
            textStyle = KoreTheme.typography.body3,
            color = KoreTheme.colorScheme.onBackGroundVariant,
        )
    }
}
// <sample/>
