package com.dev.kore.shared.screens.foundations

import androidx.compose.animation.core.Animatable
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Popup
import com.dev.kore.components.floatingActionButton.FloatingActionButton
import com.dev.kore.components.icon.Icon
import com.dev.kore.components.segmentedButton.SegmentedButtonItem
import com.dev.kore.components.segmentedButton.SingleChoiceSegmentedButtonRow
import com.dev.kore.components.text.Text
import com.dev.kore.motions.MotionCurve
import com.dev.kore.motions.MotionPreset
import com.dev.kore.shared.components.DemoBlock
import com.dev.kore.shared.components.DemoPage
import com.dev.kore.shared.theme.AppSettings
import com.dev.kore.shared.theme.LocalAppSettings
import com.dev.kore.themes.KoreTheme
import com.phosphor.icons.PhIcons
import com.phosphor.icons.regular.Play

/**
 * The motion foundation screen.
 *
 * The preset segmented button switches the app wide motion config: every tier
 * track below animates with the newly selected curves and replays as soon as
 * the preset changes. The floating play button replays the tracks on demand.
 */
@Composable
fun MotionDemo() {
    val settings = LocalAppSettings.current
    var isPlaying by remember { mutableStateOf(false) }
    var lastMotion by remember { mutableStateOf(settings.motion) }

    // Replay the tracks whenever the app motion changes so the new curves are
    // visible immediately, even if playback was stopped.
    LaunchedEffect(settings.motion) {
        if (settings.motion != lastMotion) {
            lastMotion = settings.motion
            isPlaying = true
        }
    }

    DemoPage {
        TierOverview(settings = settings, isPlaying = isPlaying)
    }

    Popup(
        alignment = Alignment.BottomEnd,
        offset = IntOffset(-24, -24),
    ) {
        FloatingActionButton(
            modifier = Modifier.padding(bottom = 16.dp),
            onClick = { isPlaying = !isPlaying }) {
            Icon(
                imageVector = PhIcons.Regular.Play,
                contentDescription = if (isPlaying) "Reset" else "Play",
            )
        }
    }
}

/**
 * The motion tiers of the active preset.
 *
 * Spatial tiers (`quick`, `standard`, `gentle`) drive movement, size and scale
 * and may carry spring personality. Effects tiers (`quick`, `standard`) are
 * settled springs or bounded tweens so color, alpha and elevation never
 * overshoot. Gesture `tracking` follows the finger while dragging; the rubber
 * band resistance backs it up at the edges.
 */
@Composable
private fun TierOverview(settings: AppSettings, isPlaying: Boolean) {
    val motion = settings.motion
    val presets = MotionPreset.entries.map { it.name to it.toConfig() }

    DemoBlock(title = "App motion") {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {

            val selectedPreset = presets.firstOrNull { it.second == motion }?.first ?: "Custom"
            val presetDescription = when (selectedPreset) {
                "Fluid" -> "Default iOS-like feel: responsive momentum, subtle cushion on spatial motion, settled effects."
                "Expressive" -> "Playful, noticeably bouncy spatial motion with strictly settled effects."
                "Still" -> "Instant state swaps with all spatial, ambient and elastic motion disabled."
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
                        selected = config == motion,
                        onSelected = { settings.onMotionChange(config) },
                        index = index,
                        itemCount = presets.size,
                    ) {
                        Text(label, textStyle = KoreTheme.typography.body3)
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
                title = "quick",
                subtitle = "press · toggle · checkbox · chips",
                curve = motion.spatial.quick,
                isPlaying = isPlaying,
            )
            Tier(
                title = "standard",
                subtitle = "cards · popovers · tab indicators",
                curve = motion.spatial.standard,
                isPlaying = isPlaying,
            )
            Tier(
                title = "gentle",
                subtitle = "sheets · dialogs · drawers · pages",
                curve = motion.spatial.gentle,
                isPlaying = isPlaying,
            )

            Text(
                text = "Effects — color, opacity, elevation. Never overshoots.",
                textStyle = KoreTheme.typography.label2,
                color = KoreTheme.colorScheme.onBackGroundVariant,
            )
            Tier(
                title = "effects · quick",
                subtitle = "press tints · icon crossfades",
                curve = motion.effects.quick,
                isPlaying = isPlaying,
            )
            Tier(
                title = "effects · standard",
                subtitle = "state shifts · scrims · fades",
                curve = motion.effects.standard,
                isPlaying = isPlaying,
            )

            Text(
                text = "Gesture — tracking smooths the finger while dragging; the rubber band resistance backs it up at the edges.",
                textStyle = KoreTheme.typography.label2,
                color = KoreTheme.colorScheme.onBackGroundVariant,
            )
            Tier(
                title = "tracking",
                subtitle = "follow the finger during drag",
                curve = motion.gesture.tracking,
                isPlaying = isPlaying,
            )
        }
    }
}

@Composable
private fun Tier(
    title: String,
    subtitle: String,
    curve: MotionCurve,
    isPlaying: Boolean,
) {
    Column(verticalArrangement = Arrangement.spacedBy(KoreTheme.sizes.xs)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(title, textStyle = KoreTheme.typography.title3, color = KoreTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
            Text(
                text = curve.describe(),
                textStyle = KoreTheme.typography.label3,
                color = KoreTheme.colorScheme.onBackGroundVariant,
            )
        }
        Text(
            text = subtitle,
            textStyle = KoreTheme.typography.label3,
            color = KoreTheme.colorScheme.onBackGroundVariant,
        )
        MotionTrack(curve = curve, isPlaying = isPlaying)
    }
}

@Composable
private fun MotionTrack(curve: MotionCurve, isPlaying: Boolean) {
    val progress = remember { Animatable(0f) }

    // Restarts from the start whenever playback toggles or the curve changes
    // (a preset switch), so the new motion is always shown in full.
    LaunchedEffect(isPlaying, curve) {
        if (isPlaying) {
            progress.snapTo(0f)
            progress.animateTo(targetValue = 1f, animationSpec = curve.spec())
        } else {
            progress.animateTo(targetValue = 0f, animationSpec = curve.spec())
        }
    }

    TrackBar(progress = progress.value, modifier = Modifier.fillMaxWidth())
}

/**
 * A pill track whose dot travels to the marker, the last 60% of the width
 * leaving room for a spring to visibly overshoot and come back.
 */
@Composable
private fun TrackBar(progress: Float, modifier: Modifier = Modifier) {
    BoxWithConstraints(
        modifier = modifier
            .fillMaxWidth()
            .height(28.dp)
            .clip(CircleShape)
            .background(KoreTheme.colorScheme.backGroundVariant),
    ) {
        val travel = maxWidth * 0.6f
        Box(
            modifier = Modifier
                .align(Alignment.CenterStart)
                .offset(x = travel)
                .width(1.dp)
                .fillMaxHeight()
                .background(KoreTheme.colorScheme.onBackGroundVariant.copy(alpha = 0.35f)),
        )
        Box(
            modifier = Modifier
                .align(Alignment.CenterStart)
                .padding(2.dp)
                .offset(x = travel * progress)
                .size(24.dp)
                .clip(CircleShape)
                .background(KoreTheme.colorScheme.primary),
        )
    }
}

/**
 * A short human readable summary of a curve, shown next to each tier.
 */
private fun MotionCurve.describe(): String = when (this) {
    is MotionCurve.Spring -> "Spring ${response}s · ${dampingFraction}"
    is MotionCurve.SettledSpring -> "SettledSpring ${response}s"
    is MotionCurve.Tween -> "Tween ${durationMillis} ms"
    is MotionCurve.BoundedTween -> "BoundedTween ${durationMillis} ms"
    is MotionCurve.Snap -> "Snap"
}
