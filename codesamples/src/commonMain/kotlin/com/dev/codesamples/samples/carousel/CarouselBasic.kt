package com.dev.codesamples.samples.carousel

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.dev.kore.components.carousel.CarouselGroup
import com.dev.kore.components.carousel.rememberCarouselState
import com.dev.kore.components.text.Text
import com.dev.kore.themes.KoreTheme

// <sample id="carousel-basic">
@Composable
fun CarouselBasicSample() {
    val state = rememberCarouselState(initialPage = 0) { 3 }

    CarouselGroup(
        state = state,
        verticalAlignment = Alignment.CenterVertically,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) { page ->
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(160.dp)
                .padding(KoreTheme.sizes.sm),
            contentAlignment = Alignment.Center,
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(140.dp)
                    .padding(0.dp),
                contentAlignment = Alignment.Center,
            ) {
                Text("Page $page", textStyle = KoreTheme.typography.title3)
            }
        }
    }
}
// <sample/>
