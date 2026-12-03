package com.dev.codesamples.samples.pageindicator

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import com.dev.kore.components.pageIndicator.DotPageIndicator
import com.dev.kore.themes.KoreTheme

// <sample id="pageindicator-custom">
@Composable
fun PageIndicatorCustomSample() {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        // compact dots
        DotPageIndicator(
            selectedPage = 1,
            pageSize = 4,
            indicatorSize = 6.dp,
            spacing = 4.dp,
        )

        // larger dots with custom colours (read-only: no onPageSelected)
        DotPageIndicator(
            selectedPage = 1,
            pageSize = 4,
            indicatorSize = 10.dp,
            spacing = 6.dp,
            selectedIndicatorColor = KoreTheme.colorScheme.complementary,
            unSelectedIndicatorColor = KoreTheme.colorScheme.disabled,
        )
    }
}
// <sample/>
