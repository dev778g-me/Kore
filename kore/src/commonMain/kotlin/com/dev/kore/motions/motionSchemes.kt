package com.dev.kore.motions

import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.Easing
import androidx.compose.animation.core.FiniteAnimationSpec
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.SnapSpec
import androidx.compose.animation.core.SpringSpec
import androidx.compose.animation.core.TweenSpec
import androidx.compose.animation.core.snap
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ProvidableCompositionLocal
import androidx.compose.runtime.staticCompositionLocalOf
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.max
import kotlin.math.roundToInt
import kotlin.math.sign
import kotlin.math.sqrt

/**
 * An [Easing] constrained to `[0f, 1f]` output so bounded properties (alpha, color, elevation,blur) can never overshoot.
 */
@Immutable
sealed class BoundedEasing : Easing {

    /** Cubic Bezier easing with `y1` and `y2` locked to `0f..1f` to guarantee zero overshoot. */
    @Immutable
    data class Cubic(
        val x1: Float,
        val y1: Float,
        val x2: Float,
        val y2: Float,
    ) : BoundedEasing() {
        private val delegate: CubicBezierEasing

        init {
            require(x1.isFinite() && x2.isFinite() && x1 in 0f..1f && x2 in 0f..1f) {
                "Cubic bezier x control points must be in 0..1 (got x1=$x1, x2=$x2)."
            }
            require(y1.isFinite() && y2.isFinite() && y1 in 0f..1f && y2 in 0f..1f) {
                "BoundedEasing y control points must be in 0..1 to prevent overshoot (got y1=$y1, y2=$y2)."
            }
            delegate = CubicBezierEasing(x1, y1, x2, y2)
        }

        override fun transform(fraction: Float): Float = delegate.transform(fraction)
    }

    /** Constant-velocity easing. */
    @Immutable
    data object Linear : BoundedEasing() {
        override fun transform(fraction: Float): Float = LinearEasing.transform(fraction)
    }

    /** Wraps an arbitrary [Easing] and clamps its output to `0f..1f`. */
    @Immutable
    data class Clamped(val easing: Easing) : BoundedEasing() {
        override fun transform(fraction: Float): Float =
            easing.transform(fraction).coerceIn(0f, 1f)
    }
}

/**
 * Easing tokens for fixed-duration tweens (loops, progress indicators, and exits).
 * Prefer springs from [MotionConfig] for interactive state changes.
 */
@Immutable
object KoreEasing {
    /**
     * Strong ease-out (`0.16, 1.0, 0.30, 1.0`).
     * Use for fixed-duration entrances and crisp state feedback that needs instant frame-1 response.
     */
    val Out: BoundedEasing = BoundedEasing.Cubic(0.16f, 1.0f, 0.30f, 1.0f)

    /**
     * Soft-tail ease-out (`0.25, 0.90, 0.40, 1.0`).
     * Use for determinate progress bars, scrims, and gentle background color fades.
     */
    val SoftOut: BoundedEasing = BoundedEasing.Cubic(0.25f, 0.90f, 0.40f, 1.0f)

    /**
     * Symmetric ease-in-out (`0.45, 0.0, 0.55, 1.0`).
     * Use for looping ambient animations (shimmers, breathing pulses) and non-interactive swaps.
     */
    val InOut: BoundedEasing = BoundedEasing.Cubic(0.45f, 0.0f, 0.55f, 1.0f)

    /**
     * Accelerate / exit curve (`0.40, 0.0, 1.0, 1.0`).
     * Use for elements leaving the viewport permanently (dismissed toasts, off-screen exits).
     */
    val Accelerate: BoundedEasing = BoundedEasing.Cubic(0.40f, 0.0f, 1.0f, 1.0f)

    /**
     * Constant velocity.
     * Use for continuous spinners, timers, and media scrubbers.
     */
    val Linear: BoundedEasing = BoundedEasing.Linear
}

/**
 * Spring physics conversion helpers.
 *
 * Springs are authored using `(response, dampingFraction)` assuming unit mass (`m = 1`):
 * `stiffness = (2 * PI / response)^2`, `dampingRatio = dampingFraction`.
 */
@Immutable
object KoreSprings {
    private const val TWO_PI = 2.0 * PI

    /** Converts undamped spring period [responseSeconds] to Compose stiffness (mass = 1). */
    fun responseToStiffness(responseSeconds: Float): Float {
        require(responseSeconds.isFinite() && responseSeconds > 0f) {
            "Spring response must be a finite positive duration in seconds (got $responseSeconds)."
        }
        val omega = TWO_PI / responseSeconds.toDouble()
        return (omega * omega).toFloat()
    }

    /** Converts Compose [stiffness] (mass = 1) back to an equivalent response in seconds. */
    fun stiffnessToResponse(stiffness: Float): Float {
        require(stiffness.isFinite() && stiffness > 0f) {
            "Spring stiffness must be finite and positive (got $stiffness)."
        }
        return (TWO_PI / sqrt(stiffness.toDouble())).toFloat()
    }

    /**
     * Converts a SwiftUI-style [bounce] in `(-1f, 1f)` to a damping fraction
     * (`0.0 -> 1.0`, `0.15 -> 0.85`, `0.30 -> 0.70`).
     */
    fun bounceToDampingFraction(bounce: Float): Float {
        require(bounce.isFinite() && bounce > -1f && bounce < 1f) {
            "Bounce must be strictly between -1 and 1 (got $bounce)."
        }
        return if (bounce >= 0f) 1f - bounce else 1f / (1f + bounce)
    }
}

/**
 * Core animation curve primitive convertible to a Compose [FiniteAnimationSpec].
 *
 * Call [spec] with no arguments for standard animations, or [withThreshold] when animating
 * `Dp`, `IntOffset`, or pixel values that need a custom settle cutoff.
 */
@Immutable
sealed interface MotionCurve {

    /** Returns a Compose [FiniteAnimationSpec] with default settle behavior. */
    fun <T> spec(): FiniteAnimationSpec<T>

    /**
     * Returns a Compose [FiniteAnimationSpec] using [visibilityThreshold] to stop spring tails
     * early on `Dp`, `IntOffset`, or pixel targets. No-op for tweens and snaps.
     */
    fun <T> withThreshold(visibilityThreshold: T): FiniteAnimationSpec<T>

    /**
     * Returns a no-overshoot [EffectCurve] preserving the same timing.
     * Use on edge-anchored surfaces (bottom sheets, side drawers) where overshoot would reveal
     * empty background behind the surface.
     */
    fun settled(): EffectCurve

    /**
     * Scales curve duration or spring response by [timeScale] (e.g. `0.75f` for faster exits).
     */
    fun scaled(timeScale: Float): MotionCurve

    /**
     * Interruptible physics spring defined by undamped period [response] (seconds) and
     * [dampingFraction] (`< 1f` bounces, `1f` critically damped, `> 1f` overdamped).
     */
    @Immutable
    data class Spring(
        val response: Float,
        val dampingFraction: Float,
    ) : MotionCurve {
        /** Equivalent Compose stiffness (`(2 * PI / response)^2`). */
        val stiffness: Float = KoreSprings.responseToStiffness(response)

        init {
            require(dampingFraction.isFinite() && dampingFraction > 0f) {
                "Spring dampingFraction must be finite and > 0 (got $dampingFraction)."
            }
        }

        override fun <T> spec(): SpringSpec<T> = spring(
            dampingRatio = dampingFraction,
            stiffness = stiffness,
        )

        override fun <T> withThreshold(visibilityThreshold: T): SpringSpec<T> = spring(
            dampingRatio = dampingFraction,
            stiffness = stiffness,
            visibilityThreshold = visibilityThreshold,
        )

        override fun settled(): SettledSpring = SettledSpring(
            response = response,
            dampingFraction = max(dampingFraction, 1f),
        )

        override fun scaled(timeScale: Float): Spring {
            require(timeScale.isFinite() && timeScale > 0f) {
                "timeScale must be finite and > 0 (got $timeScale)."
            }
            return copy(response = response * timeScale)
        }

        companion object {
            /** Creates a [Spring] from [response] (seconds) and SwiftUI-style [bounce] in `(-1f, 1f)`. */
            fun fromBounce(response: Float, bounce: Float): Spring = Spring(
                response = response,
                dampingFraction = KoreSprings.bounceToDampingFraction(bounce),
            )
        }
    }

    /**
     * Critically damped or overdamped spring (`dampingFraction >= 1f`).
     * Guaranteed never to overshoot; implements [EffectCurve].
     */
    @Immutable
    data class SettledSpring(
        val response: Float,
        val dampingFraction: Float = 1f,
    ) : EffectCurve {
        /** Equivalent Compose stiffness (`(2 * PI / response)^2`). */
        val stiffness: Float = KoreSprings.responseToStiffness(response)

        init {
            require(dampingFraction.isFinite() && dampingFraction >= 1f) {
                "SettledSpring dampingFraction must be >= 1.0 to guarantee zero overshoot (got $dampingFraction)."
            }
        }

        override fun <T> spec(): SpringSpec<T> = spring(
            dampingRatio = dampingFraction,
            stiffness = stiffness,
        )

        override fun <T> withThreshold(visibilityThreshold: T): SpringSpec<T> = spring(
            dampingRatio = dampingFraction,
            stiffness = stiffness,
            visibilityThreshold = visibilityThreshold,
        )

        override fun settled(): SettledSpring = this

        override fun scaled(timeScale: Float): SettledSpring {
            require(timeScale.isFinite() && timeScale > 0f) {
                "timeScale must be finite and > 0 (got $timeScale)."
            }
            return copy(response = response * timeScale)
        }
    }

    /** Fixed-duration tween accepting any Compose [Easing]. */
    @Immutable
    data class Tween(
        val durationMillis: Int,
        val easing: Easing = KoreEasing.Out,
        val delayMillis: Int = 0,
    ) : MotionCurve {
        init {
            require(durationMillis >= 0) { "durationMillis must be >= 0 (got $durationMillis)." }
            require(delayMillis >= 0) { "delayMillis must be >= 0 (got $delayMillis)." }
        }

        override fun <T> spec(): TweenSpec<T> = tween(
            durationMillis = durationMillis,
            delayMillis = delayMillis,
            easing = easing,
        )

        override fun <T> withThreshold(visibilityThreshold: T): TweenSpec<T> = spec()

        override fun settled(): BoundedTween = BoundedTween(
            durationMillis = durationMillis,
            easing = easing as? BoundedEasing ?: BoundedEasing.Clamped(easing),
            delayMillis = delayMillis,
        )

        override fun scaled(timeScale: Float): Tween {
            require(timeScale.isFinite() && timeScale > 0f) {
                "timeScale must be finite and > 0 (got $timeScale)."
            }
            val scaledDuration = if (durationMillis == 0) 0 else (durationMillis * timeScale).roundToInt().coerceAtLeast(1)
            return copy(durationMillis = scaledDuration)
        }
    }

    /** Fixed-duration tween restricted to a [BoundedEasing] so output stays within `0f..1f`. */
    @Immutable
    data class BoundedTween(
        val durationMillis: Int,
        val easing: BoundedEasing = KoreEasing.Out,
        val delayMillis: Int = 0,
    ) : EffectCurve {
        init {
            require(durationMillis >= 0) { "durationMillis must be >= 0 (got $durationMillis)." }
            require(delayMillis >= 0) { "delayMillis must be >= 0 (got $delayMillis)." }
        }

        override fun <T> spec(): TweenSpec<T> = tween(
            durationMillis = durationMillis,
            delayMillis = delayMillis,
            easing = easing,
        )

        override fun <T> withThreshold(visibilityThreshold: T): TweenSpec<T> = spec()

        override fun settled(): BoundedTween = this

        override fun scaled(timeScale: Float): BoundedTween {
            require(timeScale.isFinite() && timeScale > 0f) {
                "timeScale must be finite and > 0 (got $timeScale)."
            }
            val scaledDuration = if (durationMillis == 0) 0 else (durationMillis * timeScale).roundToInt().coerceAtLeast(1)
            return copy(durationMillis = scaledDuration)
        }
    }

    /** Instant state change with optional [delayMillis]. Never overshoots. */
    @Immutable
    data class Snap(
        val delayMillis: Int = 0,
    ) : EffectCurve {
        init {
            require(delayMillis >= 0) { "delayMillis must be >= 0 (got $delayMillis)." }
        }

        override fun <T> spec(): SnapSpec<T> = snap(delayMillis = delayMillis)

        override fun <T> withThreshold(visibilityThreshold: T): SnapSpec<T> = spec()

        override fun settled(): Snap = this

        override fun scaled(timeScale: Float): Snap {
            require(timeScale.isFinite() && timeScale > 0f) {
                "timeScale must be finite and > 0 (got $timeScale)."
            }
            return this
        }
    }
}

/**
 * A [MotionCurve] guaranteed never to overshoot. Enforced at compile time on [EffectsMotion]
 * so alpha, color, elevation, and blur animations cannot receive bouncy springs.
 */
@Immutable
sealed interface EffectCurve : MotionCurve {
    override fun scaled(timeScale: Float): EffectCurve
}

/**
 * Geometry and layout motion tiers (offset, size, scale, rotation, corner shape).
 * May overshoot depending on the active preset; call `.settled()` for edge-anchored surfaces.
 */
@Immutable
data class SpatialMotion(
    /**
     * Small controls and micro-interactions.
     * Use for switches, checkboxes, chips, icon morphs, press scale recovery, and magnetic detents.
     */
    val quick: MotionCurve,
    /**
     * Default spatial curve (~80% of UI).
     * Use for cards, dialogs, menus, popovers, tab/segmented indicators, and swipe-card releases.
     */
    val standard: MotionCurve,
    /**
     * Large surfaces covering a significant share of the viewport.
     * Use for bottom sheets, side drawers, expanding panels, and full-screen route transitions.
     * Call `.settled()` when the surface is pinned flush to a screen edge.
     */
    val gentle: MotionCurve,
)

/**
 * Non-spatial visual property tiers (alpha, color, elevation, blur).
 * Typed as [EffectCurve] so overshoot is impossible at compile time.
 */
@Immutable
data class EffectsMotion(
    /**
     * Fast micro-state feedback.
     * Use for hover/focus tints, press highlights, badge fades, and small elevation shifts.
     */
    val quick: EffectCurve,
    /**
     * Standard visual transitions.
     * Use for backdrop scrims, surface/theme color changes, blur ramps, and opacity cross-fades.
     */
    val standard: EffectCurve,
)

/**
 * Asymptotic edge rubber-banding modeled on `UIScrollView`:
 * `resisted = sign(x) * (c * |x| * ceiling) / (ceiling + c * |x|)` where
 * `ceiling = dimension * maxTravelFraction`.
 */
@Immutable
data class RubberBandSpec(
    /** Initial drag slope at the boundary (iOS default `0.55f`; `0f` = hard stop). */
    val coefficient: Float,
    /** Maximum asymptotic overscroll as a fraction of container [dimension] (`0f..1f`). */
    val maxTravelFraction: Float,
) {
    init {
        require(coefficient.isFinite() && coefficient >= 0f) {
            "coefficient must be finite and >= 0 (got $coefficient)."
        }
        require(maxTravelFraction.isFinite() && maxTravelFraction in 0f..1f) {
            "maxTravelFraction must be in 0..1 (got $maxTravelFraction)."
        }
    }

    /**
     * Maps raw [overscroll] past an edge to visually resisted travel for a container of size
     * [dimension] (matching units). Preserves sign.
     */
    fun resist(overscroll: Float, dimension: Float): Float {
        if (overscroll == 0f || dimension <= 0f || coefficient <= 0f || maxTravelFraction <= 0f) {
            return 0f
        }
        val distance = abs(overscroll)
        val ceiling = dimension * maxTravelFraction
        val scaled = coefficient * distance
        val resisted = (scaled * ceiling) / (ceiling + scaled)
        return sign(overscroll) * resisted
    }

    companion object {
        /** Hard stop with zero elastic stretch. */
        val None = RubberBandSpec(coefficient = 0f, maxTravelFraction = 0f)
    }
}

/**
 * Direct-manipulation physics while a pointer is actively dragging.
 * On pointer release, hand off the gesture's fling velocity to [SpatialMotion.quick],
 * [SpatialMotion.standard], or [SpatialMotion.gentle] (with `.settled()` if edge-pinned).
 */
@Immutable
data class GestureMotion(
    /**
     * Active finger-follow spring while dragging.
     * Use to smooth touch jitter on draggable sheets, sliders, and swipeable cards without lag.
     */
    val tracking: MotionCurve,
    /**
     * Resistance curve when dragging past scroll, sheet, or carousel bounds.
     */
    val rubberBand: RubberBandSpec,
)

/** Built-in motion personalities for user settings or theme serialization. */
enum class MotionPreset {
    /** Default iOS-like feel: responsive momentum, subtle cushion on spatial motion, settled effects. */
    Fluid,

    /** Playful, noticeably bouncy spatial motion with strictly settled effects. */
    Expressive,

    /** Instant state swaps with all spatial, ambient, and elastic motion disabled. */
    Still,
    ;

    fun toConfig(): MotionConfig = when (this) {
        Fluid -> MotionConfig.Fluid
        Expressive -> MotionConfig.Expressive
        Still -> MotionConfig.Still
    }
}

/**
 * Root motion tokens provided via [LocalMotionConfig] (exposed as `KoreTheme.motion`).
 *
 * | Spec | Use Case |
 * |---|---|
 * | `spatial.quick` | Switches, checkboxes, chips, icon morphs, press recovery, detents |
 * | `spatial.standard` | Cards, dialogs, menus, popovers, tab indicators, swipe releases |
 * | `spatial.gentle` | Bottom sheets, drawers, route transitions (`.settled()` if edge-pinned) |
 * | `effects.quick` | Hover/focus tints, press highlights, badge fades, subtle elevation |
 * | `effects.standard` | Scrims, surface/theme color transitions, blur ramps, cross-fades |
 * | `gesture.tracking` | Active finger-follow while pointer is down |
 * | `gesture.rubberBand` | Elastic overscroll resistance at scroll/sheet/carousel edges |
 */
@Immutable
data class MotionConfig(
    val spatial: SpatialMotion,
    val effects: EffectsMotion,
    val gesture: GestureMotion,
    /** When `false`, components must skip translation/scale/rotation and swap state directly. */
    val spatialMotionEnabled: Boolean,
    /** Controls continuous decorative motion such as shimmers and pulsing indicators. */
    val ambientMotionEnabled: Boolean,
    /**
     * Speed multiplier for dismissals relative to enters (e.g. `0.75f` runs exits 25% faster).
     * Apply via `curve.scaled(motion.exitSpeedMultiplier)`.
     */
    val exitSpeedMultiplier: Float,
    /** Millisecond delay between successive items in staggered list/grid reveals (`0` = off). */
    val staggerStepMillis: Int,
    /** Target scale while pressing tactile controls (e.g. `0.96f`; `1.0f` when still). */
    val pressScale: Float,
    /** Starting scale for entering popovers, menus, and dialogs (never `0f`; `1.0f` when still). */
    val enterScale: Float,
) {
    init {
        require(exitSpeedMultiplier.isFinite() && exitSpeedMultiplier > 0f) {
            "exitSpeedMultiplier must be finite and > 0 (got $exitSpeedMultiplier)."
        }
        require(staggerStepMillis >= 0) {
            "staggerStepMillis must be >= 0 (got $staggerStepMillis)."
        }
        require(pressScale.isFinite() && pressScale in 0.5f..1.0f) {
            "pressScale must be in 0.5..1.0 (got $pressScale)."
        }
        require(enterScale.isFinite() && enterScale in 0.5f..1.0f) {
            "enterScale must be in 0.5..1.0 (got $enterScale)."
        }
    }

    companion object {
        /** Default iOS-inspired preset: physical momentum, subtle cushion, settled effects. */
        val Fluid: MotionConfig = MotionConfig(
            spatial = SpatialMotion(
                quick = MotionCurve.Spring(response = 0.22f, dampingFraction = 0.80f),
                standard = MotionCurve.Spring(response = 0.29f, dampingFraction = 0.82f),
                gentle = MotionCurve.Spring(response = 0.40f, dampingFraction = 0.86f),
            ),
            effects = EffectsMotion(
                quick = MotionCurve.SettledSpring(response = 0.14f),
                standard = MotionCurve.SettledSpring(response = 0.24f),
            ),
            gesture = GestureMotion(
                tracking = MotionCurve.Spring(response = 0.14f, dampingFraction = 0.88f),
                rubberBand = RubberBandSpec(coefficient = 0.55f, maxTravelFraction = 0.35f),
            ),
            spatialMotionEnabled = true,
            ambientMotionEnabled = true,
            exitSpeedMultiplier = 0.75f,
            staggerStepMillis = 32,
            pressScale = 0.96f,
            enterScale = 0.94f,
        )

        /** Playful preset with noticeable spatial bounce and strictly settled effects. */
        val Expressive: MotionConfig = MotionConfig(
            spatial = SpatialMotion(
                quick = MotionCurve.Spring(response = 0.25f, dampingFraction = 0.65f),
                standard = MotionCurve.Spring(response = 0.35f, dampingFraction = 0.70f),
                gentle = MotionCurve.Spring(response = 0.46f, dampingFraction = 0.74f),
            ),
            effects = EffectsMotion(
                quick = MotionCurve.SettledSpring(response = 0.16f),
                standard = MotionCurve.SettledSpring(response = 0.27f),
            ),
            gesture = GestureMotion(
                tracking = MotionCurve.Spring(response = 0.16f, dampingFraction = 0.80f),
                rubberBand = RubberBandSpec(coefficient = 0.65f, maxTravelFraction = 0.42f),
            ),
            spatialMotionEnabled = true,
            ambientMotionEnabled = true,
            exitSpeedMultiplier = 0.80f,
            staggerStepMillis = 42,
            pressScale = 0.94f,
            enterScale = 0.90f,
        )

        /** Zero-motion preset: every curve settles instantaneously via `Snap`. */
        val Still: MotionConfig = MotionConfig(
            spatial = SpatialMotion(
                quick = MotionCurve.Snap(),
                standard = MotionCurve.Snap(),
                gentle = MotionCurve.Snap(),
            ),
            effects = EffectsMotion(
                quick = MotionCurve.Snap(),
                standard = MotionCurve.Snap(),
            ),
            gesture = GestureMotion(
                tracking = MotionCurve.Snap(),
                rubberBand = RubberBandSpec.None,
            ),
            spatialMotionEnabled = false,
            ambientMotionEnabled = false,
            exitSpeedMultiplier = 1.0f,
            staggerStepMillis = 0,
            pressScale = 1.0f,
            enterScale = 1.0f,
        )
    }
}

/**
 * Resolves the effective [MotionConfig] from platform accessibility flags.
 * Returns [MotionConfig.Still] if either [animationsDisabled] or [reduceMotion] is `true`.
 */
fun resolveMotionConfig(
    preferred: MotionConfig = MotionConfig.Fluid,
    reduceMotion: Boolean = false,
    animationsDisabled: Boolean = false,
): MotionConfig = if (animationsDisabled || reduceMotion) MotionConfig.Still else preferred

/** Provides the active [MotionConfig] to the composition tree. Defaults to [MotionConfig.Fluid]. */
val LocalMotionConfig: ProvidableCompositionLocal<MotionConfig> =
    staticCompositionLocalOf { MotionConfig.Fluid }