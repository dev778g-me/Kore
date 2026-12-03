package com.dev.codesamples.samples.motion

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.dev.kore.components.text.Text
import com.dev.kore.themes.KoreTheme
import kotlin.math.roundToInt

// <sample id="motion-spring">
@Composable
fun MotionSpringSample() {
    var expanded by remember { mutableStateOf(false) }

    val offsetY by animateFloatAsState(
        targetValue = if (expanded) 0f else 64f,
        animationSpec = KoreTheme.motion.spatial.gentle(),
        label = "sheet",
    )

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Box(
            modifier = Modifier
                .size(120.dp)
                .offset { IntOffset(0, offsetY.roundToInt()) }
                .background(KoreTheme.colorScheme.primary, KoreTheme.shapes.md)
                .clickable { expanded = !expanded },
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = if (expanded) "Shown" else "Hidden",
                color = KoreTheme.colorScheme.onPrimary,
            )
        }
        Text("Tap the box — movement springs, colours don't", textStyle = KoreTheme.typography.label2)
    }
}
// <sample/>
