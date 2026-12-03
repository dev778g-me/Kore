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

// <sample id="carousel-peeking">
@Composable
fun CarouselPeekingSample() {
    val state = rememberCarouselState(initialPage = 0) { 5 }

    CarouselGroup(
        state = state,
        carouselContentWidth = 160.dp,
        fillContainer = false,
        verticalAlignment = Alignment.CenterVertically,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) { page ->
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp)
                .clip(KoreTheme.shapes.md)
                .background(KoreTheme.colorScheme.backGroundVariant),
            contentAlignment = Alignment.Center,
        ) {
            Text("Card $page", textStyle = KoreTheme.typography.body2)
        }
    }
}
// <sample/>
