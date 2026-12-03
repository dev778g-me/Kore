package com.dev.codesamples.samples.carousel

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.dev.kore.components.carousel.CarouselGroup
import com.dev.kore.components.carousel.rememberCarouselState
import com.dev.kore.components.text.Text
import com.dev.kore.themes.KoreTheme

// <sample id="carousel-autoplay">
@Composable
fun CarouselAutoplaySample() {
    val state = rememberCarouselState(initialPage = 0) { 3 }

    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        CarouselGroup(
            state = state,
            autoPlay = true,
            autoPLayDuration = 2000f,
            verticalAlignment = Alignment.CenterVertically,
            horizontalAlignment = Alignment.CenterHorizontally,
        ) { page ->
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp)
                    .clip(KoreTheme.shapes.md)
                    .background(KoreTheme.colorScheme.primary),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    "Banner ${page + 1}",
                    color = KoreTheme.colorScheme.onPrimary,
                    textStyle = KoreTheme.typography.title3,
                )
            }
        }

        Text(
            "Advances every 2s, pauses while you drag",
            textStyle = KoreTheme.typography.body3,
            color = KoreTheme.colorScheme.onBackGroundVariant,
            modifier = Modifier.padding(top = 8.dp),
        )
    }
}
// <sample/>
