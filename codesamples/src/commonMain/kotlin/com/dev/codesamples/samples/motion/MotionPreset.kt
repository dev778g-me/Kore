package com.dev.codesamples.samples.motion

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.dev.kore.components.buttons.PrimaryButton
import com.dev.kore.components.text.Text
import com.dev.kore.motions.KoreMotion
import com.dev.kore.themes.KoreTheme

// <sample id="motion-preset">
@Composable
fun MotionPresetSample() {
    var visible by remember { mutableStateOf(true) }

    // Crisp, utilitarian motion for the whole subtree
    KoreTheme(motion = KoreMotion.Standard) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            PrimaryButton(onClick = { visible = !visible }) {
                Text(if (visible) "Hide" else "Show")
            }

            AnimatedVisibility(
                visible = visible,
                enter = KoreTheme.motion.transitions.sheetIn(),
                exit = KoreTheme.motion.transitions.sheetOut(),
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(96.dp)
                        .clip(KoreTheme.shapes.md)
                        .background(KoreTheme.colorScheme.surface)
                        .padding(KoreTheme.sizes.md),
                    contentAlignment = Alignment.Center,
                ) {
                    Text("KoreMotion.Standard", textStyle = KoreTheme.typography.body2)
                }
            }
        }
    }
}
// <sample/>
