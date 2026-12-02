package com.dev.kore.shared.screens.foundations

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.window.Popup
import com.dev.kore.components.floatingActionButton.FloatingActionButton
import com.dev.kore.components.icon.Icon
import com.dev.kore.components.segmentedButton.SegmentedButtonItem
import com.dev.kore.components.segmentedButton.SingleChoiceSegmentedButtonRow
import com.dev.kore.components.text.Text
import com.dev.kore.motions.KoreMotion
import com.dev.kore.motions.MotionToken
import com.dev.kore.shared.components.DemoBlock
import com.dev.kore.shared.components.DemoPage
import com.dev.kore.shared.theme.LocalAppSettings
import com.dev.kore.themes.KoreTheme
import com.phosphor.icons.PhIcons
import com.phosphor.icons.regular.Play

/**
 * The motion tiers rendered once per preset so the difference between them is
 * visible side by side.
 *
 * Spatial tiers (`snappy`, `default`, `gentle`, `gesture`) drive movement, size and
 * scale and may carry spring personality. Effects tiers (`fast`, `default`, `slow`)
 * are critically damped so color, alpha and elevation never overshoot.
 *
 * The preset segmented button switches the app wide motion config: every component of the
 * showcase reacts to it immediately. The floating play button toggles the preview
 * animation of the tiers on or off.
 */
@Composable
fun MotionDemo() {
    val settings = LocalAppSettings.current
    var isPlaying by remember { mutableStateOf(false) }

    val presets = listOf(
        "Expressive" to KoreMotion.Expressive,
        "Standard" to KoreMotion.Standard,
        "None" to KoreMotion.None,
    )

    DemoPage {
        DemoBlock(title = "App motion") {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {

                val selectedPreset = presets.firstOrNull { it.second == settings.motion }?.first ?: "Custom"
                val presetDescription = when (selectedPreset) {
                    "Expressive" -> "Alive, tactile, responsive. Signature feel with subtle bounce."
                    "Standard" -> "Crisp, utilitarian, poised. Virtually no overshoot."
                    "None" -> "Zero animation. Every tier and effect snaps immediately."
                    else -> ""
                }
                Text(
                    text = selectedPreset,
                    textStyle = KoreTheme.typography.title3,
                    color = KoreTheme.colorScheme.onBackGround,
                )
                Text(
                    text = presetDescription,
                    textStyle = KoreTheme.typography.body3,
                    color = KoreTheme.colorScheme.onBackGroundVariant,
                )
                SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                    presets.forEachIndexed { index, (label, config) ->
                        SegmentedButtonItem(
                            selected = config == settings.motion,
                            onSelected = { settings.onMotionChange(config) },
                            index = index,
                            itemCount = presets.size,
                        ) {
                            Text(label)
                        }
                    }
                }
                Text(
                    text = "This changes the app level animation for the whole showcase.",
                    textStyle = KoreTheme.typography.label2,
                    color = KoreTheme.colorScheme.onBackGroundVariant,
                )
            }
        }

        DemoBlock(title = "Tiers") {
            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                Text(
                    text = "Spatial — position, size, scale, shape. May carry spring personality.",
                    textStyle = KoreTheme.typography.label2,
                    color = KoreTheme.colorScheme.onBackGroundVariant,
                )
                Tier(
                    title = "snappy",
                    subtitle = "press · toggle · checkbox · chips",
                    configs = presets,
                    isPlaying = isPlaying,
                ) { it.spatial.snappy }
                Tier(
                    title = "default",
                    subtitle = "cards · popovers · tab indicators",
                    configs = presets,
                    isPlaying = isPlaying,
                ) { it.spatial.default }
                Tier(
                    title = "gentle",
                    subtitle = "sheets · dialogs · drawers · pages",
                    configs = presets,
                    isPlaying = isPlaying,
                ) { it.spatial.gentle }
                Tier(
                    title = "gesture",
                    subtitle = "drag release · fling · swipe",
                    configs = presets,
                    isPlaying = isPlaying,
                ) { it.spatial.gesture }

                Text(
                    text = "Effects — color, opacity, elevation. Never overshoots.",
                    textStyle = KoreTheme.typography.label2,
                    color = KoreTheme.colorScheme.onBackGroundVariant,
                )
                Tier(
                    title = "effects · fast",
                    subtitle = "press tints · icon crossfades",
                    configs = presets,
                    isPlaying = isPlaying,
                ) { it.effects.fast }
                Tier(
                    title = "effects · default",
                    subtitle = "state shifts · scrims · fades",
                    configs = presets,
                    isPlaying = isPlaying,
                ) { it.effects.default }
                Tier(
                    title = "effects · slow",
                    subtitle = "theme switches · large fades",
                    configs = presets,
                    isPlaying = isPlaying,
                ) { it.effects.slow }

                Spacer(modifier = Modifier.size(250.dp))
            }
        }
    }

    Popup(
        alignment = Alignment.BottomEnd,
        offset = IntOffset(-24, -24),
    ) {
        FloatingActionButton(onClick = { isPlaying = !isPlaying }) {
            Icon(
                imageVector = PhIcons.Regular.Play,
                contentDescription = if (isPlaying) "Reset" else "Play",
                modifier = Modifier.size(20.dp),
            )
        }
    }
}

@Composable
private fun Tier(
    title: String,
    subtitle: String,
    configs: List<Pair<String, KoreMotion>>,
    isPlaying: Boolean,
    tokenOf: (KoreMotion) -> MotionToken,
) {
    Column(verticalArrangement = Arrangement.spacedBy(KoreTheme.sizes.xs)) {
        Text(title, textStyle = KoreTheme.typography.title3, color = KoreTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
        Text(
            text = subtitle,
            textStyle = KoreTheme.typography.label3,
            color = KoreTheme.colorScheme.onBackGroundVariant,
        )
        configs.forEach { (label, config) ->
            MotionTrack(label = label, token = tokenOf(config), isPlaying = isPlaying)
        }
    }
}

@Composable
private fun MotionTrack(label: String, token: MotionToken, isPlaying: Boolean) {
    val progress by animateFloatAsState(
        targetValue = if (isPlaying) 1f else 0f,
        animationSpec = token(),
        label = "motion-$label",
    )

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Text(
            text = label,
            textStyle = KoreTheme.typography.label3,
            modifier = Modifier.width(64.dp),
        )
        BoxWithConstraints(
            modifier = Modifier
                .weight(1f)
                .height(28.dp)
                .clip(CircleShape)
                .background(KoreTheme.colorScheme.backGroundVariant),
        ) {
            Box(
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .offset(x = (maxWidth - 20.dp) * progress)
                    .size(20.dp)
                    .clip(CircleShape)
                    .background(KoreTheme.colorScheme.primary),
            )
        }

    }
}
