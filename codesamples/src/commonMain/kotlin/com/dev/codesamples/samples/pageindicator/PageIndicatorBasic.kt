package com.dev.codesamples.samples.pageindicator

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import com.dev.kore.components.pageIndicator.DotPageIndicator
import com.dev.kore.components.text.Text
import com.dev.kore.themes.KoreTheme

// <sample id="pageindicator-basic">
@Composable
fun PageIndicatorBasicSample() {
    var page by remember { mutableStateOf(0) }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        DotPageIndicator(
            selectedPage = page,
            pageSize = 5,
            onPageSelected = { page = it },
        )
        Text(
            text = "page ${page + 1} of 5 · tap a dot to jump",
            textStyle = KoreTheme.typography.body3,
            color = KoreTheme.colorScheme.onBackGroundVariant,
        )
    }
}
// <sample/>
