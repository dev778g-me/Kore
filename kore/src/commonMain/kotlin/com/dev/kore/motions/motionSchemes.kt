package com.dev.kore.motions

import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.FiniteAnimationSpec
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.snap
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.TransformOrigin
import kotlin.math.PI

/**
 * A motion primitive that resolves directly into a Compose [FiniteAnimationSpec].
 *
 * Call it like a function at the call site:
 * ```kotlin
 * val scale by animateFloatAsState(
 *     targetValue = if (pressed) 0.96f else 1f,
 *     animationSpec = KoreTheme.motion.spatial.snappy(),
 * )
 * ```
 */
@Immutable
sealed interface MotionToken {
    operator fun <T> invoke(visibilityThreshold: T? = null): FiniteAnimationSpec<T>
}

/**
 * Physics-driven spring defined by perceived settle time ([responseSeconds])
 * and bounciness ([dampingRatio]).
 *
 * - [responseSeconds]: `0.15f` = snappy, `0.26f` = default, `0.38f` = gentle.
 * - [dampingRatio]: `1.0f` = no bounce, `0.85f` = subtle life, `0.72f` = playful.
 */
@Immutable
data class SpringToken(
    val responseSeconds: Float,
    val dampingRatio: Float = Spring.DampingRatioNoBouncy,
) : MotionToken {
    init {
        require(responseSeconds > 0f) { "responseSeconds must be > 0, was $responseSeconds" }
        require(dampingRatio > 0f) { "dampingRatio must be > 0, was $dampingRatio" }
    }

    val stiffness: Float
        get() {
            val omega = (2.0 * PI) / responseSeconds
            return (omega * omega).toFloat()
        }

    override operator fun <T> invoke(visibilityThreshold: T?): FiniteAnimationSpec<T> = spring(
        dampingRatio = dampingRatio,
        stiffness = stiffness,
        visibilityThreshold = visibilityThreshold,
    )
}

/** Instant snap with zero duration. */
@Immutable
data object SnapToken : MotionToken {
    override operator fun <T> invoke(visibilityThreshold: T?): FiniteAnimationSpec<T> = snap()
}

/**
 * Motion for **physical movement**: position, size, scale, shape, rotation.
 * Springs preserve velocity on interruption so rapid taps never feel stiff.
 */
@Immutable
data class SpatialMotion(
    /** Press scale, switches, checkboxes, chips, small exits. */
    val snappy: MotionToken,
    /** Everyday UI: cards, popovers, tab indicators, list items. */
    val default: MotionToken,
    /** Large surfaces: bottom sheets, dialogs, drawers, screen transitions. */
    val gentle: MotionToken,
    /** Gesture releases: drag-to-dismiss, flings, rubber-banding. */
    val gesture: MotionToken,
)

/**
 * Motion for **visual properties**: color, alpha, scrims, elevation.
 * Always critically damped (`dampingRatio = 1f`) so values never overshoot.
 */
@Immutable
data class EffectMotion(
    /** Press/hover tints, icon crossfades, quick exits. */
    val fast: MotionToken,
    /** Standard state color changes, scrims, content fades. */
    val default: MotionToken,
    /** Theme transitions, ambient backdrops, large surface fades. */
    val slow: MotionToken,
)

/**
 * Ready-made [EnterTransition] and [ExitTransition] recipes.
 */
@Immutable
class KoreTransitions internal constructor(
    private val spatial: SpatialMotion,
    private val effects: EffectMotion,
) {
    /** Clean opacity fade. */
    fun fadeIn(): EnterTransition = fadeIn(animationSpec = effects.default())
    fun fadeOut(): ExitTransition = fadeOut(animationSpec = effects.fast())

    /** Popovers, menus, tooltips, dialogs. */
    fun popIn(origin: TransformOrigin = TransformOrigin.Center): EnterTransition =
        fadeIn(effects.default()) + scaleIn(
            animationSpec = spatial.default(),
            initialScale = 0.92f,
            transformOrigin = origin,
        )

    fun popOut(origin: TransformOrigin = TransformOrigin.Center): ExitTransition =
        fadeOut(effects.fast()) + scaleOut(
            animationSpec = spatial.snappy(),
            targetScale = 0.95f,
            transformOrigin = origin,
        )

    /** Bottom sheets, snackbars, floating bars. */
    fun sheetIn(): EnterTransition =
        fadeIn(effects.default()) + slideInVertically(
            animationSpec = spatial.gentle(),
            initialOffsetY = { it / 3 },
        )

    fun sheetOut(): ExitTransition =
        fadeOut(effects.fast()) + slideOutVertically(
            animationSpec = spatial.snappy(),
            targetOffsetY = { it / 4 },
        )
}

/**
 * The motion system for Kore.
 *
 * Access via `KoreTheme.motion`:
 * - `KoreTheme.motion.spatial` for movement, size, and scale.
 * - `KoreTheme.motion.effects` for color, opacity, and elevation.
 * - `KoreTheme.motion.transitions` for `AnimatedVisibility` enter/exit pairs.
 */
@Immutable
data class KoreMotion(
    val spatial: SpatialMotion,
    val effects: EffectMotion,
) {
    val transitions: KoreTransitions = KoreTransitions(spatial, effects)

    companion object {

        private val StandardEffects = EffectMotion(
            fast = SpringToken(responseSeconds = 0.11f, dampingRatio = 1f),
            default = SpringToken(responseSeconds = 0.17f, dampingRatio = 1f),
            slow = SpringToken(responseSeconds = 0.24f, dampingRatio = 1f),
        )

        /**
         * Kore's signature feel: alive, tactile, and responsive.
         * Subtle organic bounce on movement; zero bounce on colors and fades.
         */
        val Expressive = KoreMotion(
            spatial = SpatialMotion(
                snappy = SpringToken(responseSeconds = 0.18f, dampingRatio = 0.80f),
                default = SpringToken(responseSeconds = 0.27f, dampingRatio = 0.78f),
                gentle = SpringToken(responseSeconds = 0.38f, dampingRatio = 0.84f),
                gesture = SpringToken(responseSeconds = 0.32f, dampingRatio = 0.72f),
            ),
            effects = StandardEffects,
        )

        /**
         * Crisp, utilitarian, and poised.
         * Spring-driven for smooth mid-flight interruption, with virtually no overshoot.
         */
        val Standard = KoreMotion(
            spatial = SpatialMotion(
                snappy = SpringToken(responseSeconds = 0.15f, dampingRatio = 0.96f),
                default = SpringToken(responseSeconds = 0.23f, dampingRatio = 0.95f),
                gentle = SpringToken(responseSeconds = 0.34f, dampingRatio = 0.96f),
                gesture = SpringToken(responseSeconds = 0.28f, dampingRatio = 0.86f),
            ),
            effects = StandardEffects,
        )

        /** Zero animation. Every transition and state snaps immediately. */
        val None = KoreMotion(
            spatial = SpatialMotion(SnapToken, SnapToken, SnapToken, SnapToken),
            effects = EffectMotion(SnapToken, SnapToken, SnapToken),
        )
    }
}

/** Prefer `KoreTheme.motion` over reading this directly. */
val LocalKoreMotion = staticCompositionLocalOf { KoreMotion.Expressive }