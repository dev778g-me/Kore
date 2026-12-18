# Motion

Motion is Kore's animation system. Instead of scattering raw `spring(...)` and `tween(...)` specs through the codebase, you read a token from the theme (`KoreTheme.motion.spatial.standard`) and convert it to a `FiniteAnimationSpec` with `.spec()`. Movement can bounce, because spatial curves are springs. Colors and opacity cannot overshoot, because effects curves are typed `EffectCurve`. That guarantee is enforced by the type system, not by convention.

You can use motion for:
- Animating state changes (press scale, offsets, progress) with the app's shared spring feel.
- Enter and exit transitions for popovers, sheets and dialogs, composed from the same tokens.
- Switching the entire app between presets (`Fluid`, `Expressive`, `Still`) from one `KoreTheme` parameter.
- Dragging and overscroll, via the gesture tracker and rubber-band resistance tokens.

When not to use motion:
- For one-off, non-themeable animations (a loading loop with its own duration), use a local spec, or a `KoreEasing` tween token (see [Easings](#easings)).
- In tests and screenshot runs, prefer the `Still` preset over bypassing tokens: components read `KoreTheme.motion`, so the preset applies everywhere automatically.

## Basic example

Tokens are properties on `KoreTheme.motion`. Call `.spec()` to get the animation spec:

```kotlin
var expanded by remember { mutableStateOf(false) }

val offsetY by animateFloatAsState(
    targetValue = if (expanded) 0f else 64f,
    animationSpec = KoreTheme.motion.spatial.gentle.spec(),
    label = "sheet",
)
```

Press feedback uses the `pressScale` token, so it collapses to a no-op (scale `1f`) under the `Still` preset:

```kotlin
val scale by animateFloatAsState(
    targetValue = if (pressed) KoreTheme.motion.pressScale else 1f,
    animationSpec = KoreTheme.motion.spatial.quick.spec(),
    label = "press",
)
```

## Styling

### Motion tiers

`KoreTheme.motion` is a `MotionConfig` with two curve tiers plus gesture physics. Each curve is a `MotionCurve`: call `.spec()` for the standard spec, or `.withThreshold(...)` when animating `Dp` or pixel values that need a custom settle cutoff.

| Tier | Token | Intended for |
|------|-------|--------------|
| `spatial` | `quick` | Switches, checkboxes, chips, icon morphs, press recovery, detents: anything small under the finger. |
| `spatial` | `standard` | Cards, dialogs, menus, popovers, tab indicators, swipe releases: about 80% of UI. |
| `spatial` | `gentle` | Bottom sheets, drawers, expanding panels, route transitions. Call `.settled()` when the surface is pinned flush to a screen edge. |
| `effects` | `quick` | Hover and focus tints, press highlights, badge fades, small elevation shifts. |
| `effects` | `standard` | Scrims, surface and theme color changes, blur ramps, opacity cross-fades. |
| `gesture` | `tracking` | Active finger-follow while a pointer is down (draggable sheets, sliders, swipeable cards). |
| `gesture` | `rubberBand` | Resistance past scroll, sheet or carousel bounds: a `RubberBandSpec`, applied with `resist(overscroll, dimension)`. |

`spatial` curves may carry a subtle spring personality (the `Expressive` preset bounces noticeably). `effects` curves are typed `EffectCurve`, critically damped or tween based, so alpha, color, elevation and blur can never overshoot, at compile time.

```kotlin
// Movement can spring
val offsetX by animateFloatAsState(
    targetValue = targetX,
    animationSpec = KoreTheme.motion.gesture.tracking.spec(),
    label = "drag",
)

// Colors never overshoot
val containerColor by animateColorAsState(
    targetValue = if (selected) primary else surface,
    animationSpec = KoreTheme.motion.effects.standard.spec(),
    label = "tint",
)

// Stop the spring tail earlier on pixel and `Dp` targets
animateDpAsState(
    targetValue = width,
    animationSpec = KoreTheme.motion.spatial.standard.withThreshold(0.5.dp),
    label = "width",
)

// Elastic edge resistance while dragging past a bound
val resisted = KoreTheme.motion.gesture.rubberBand.resist(overscrollPx, containerHeightPx)
```

Two curve operations cover most special cases:

- `.settled()` gives the same timing with overshoot removed. Use it for edge-anchored surfaces (bottom sheets, snackbars, drawers) where a spatial bounce would reveal empty background behind the surface.
- `.scaled(timeScale)` scales duration or spring response. Exits should run faster than enters: `curve.scaled(KoreTheme.motion.exitSpeedMultiplier)` (x0.75 under `Fluid`, x0.80 under `Expressive`).

### Transitions

There are no preset transition recipes. Compose them from tokens at the call site. Every Kore component does exactly this internally:

| Property | Token |
|----------|-------|
| Fade in | `effects.standard` |
| Fade out | `effects.quick`, scaled by `exitSpeedMultiplier` |
| Scale in | `spatial.quick`, starting from `motion.enterScale` |
| Slide a sheet or snackbar in | `spatial.gentle.settled()` (no overshoot past the screen edge) |
| Slide out | `spatial.standard.scaled(exitSpeedMultiplier).settled()` |

```kotlin
AnimatedVisibility(
    visible = visible,
    enter = fadeIn(animationSpec = KoreTheme.motion.effects.standard.spec()) +
        scaleIn(
            animationSpec = KoreTheme.motion.spatial.quick.spec(),
            initialScale = KoreTheme.motion.enterScale,
        ),
    exit = fadeOut(
        animationSpec = KoreTheme.motion.effects.quick.spec(),
    ) + scaleOut(
        animationSpec = KoreTheme.motion.spatial.quick
            .scaled(KoreTheme.motion.exitSpeedMultiplier)
            .spec(),
    ),
)
```

Edge-anchored surfaces settle instead of bouncing:

```kotlin
AnimatedVisibility(
    visible = visible,
    enter = fadeIn(animationSpec = KoreTheme.motion.effects.standard.spec()) +
        slideInVertically(animationSpec = KoreTheme.motion.spatial.gentle.settled().spec()),
    exit = fadeOut(
        animationSpec = KoreTheme.motion.effects.quick
            .scaled(KoreTheme.motion.exitSpeedMultiplier)
            .spec(),
    ) + slideOutVertically(
        animationSpec = KoreTheme.motion.spatial.standard
            .scaled(KoreTheme.motion.exitSpeedMultiplier)
            .settled()
            .spec(),
    ),
) {
    SnackbarSurface(message = message)
}
```

### Presets

A `MotionPreset` is a named personality you can store in settings and serialize. `.toConfig()` resolves it to a `MotionConfig`:

| Preset | Feel |
|--------|------|
| `Fluid` | Default iOS-like feel: responsive momentum, a subtle cushion on spatial motion, strictly settled effects. |
| `Expressive` | Playful: noticeably bouncy spatial motion, strictly settled effects. This is the `KoreTheme` default. |
| `Still` | Zero motion: every curve is an instant `Snap`, spatial and ambient motion are disabled, and press and enter scale are `1f`. Useful for tests, screenshots and reduced-motion settings. |

| | `Fluid` | `Expressive` | `Still` |
|---|---|---|---|
| `pressScale` | 0.96 | 0.94 | 1.0 |
| `enterScale` | 0.94 | 0.90 | 1.0 |
| `exitSpeedMultiplier` | 0.75 | 0.80 | 1.0 |
| `staggerStepMillis` | 32 | 42 | 0 |

Pick the preset once, at the root:

```kotlin
KoreTheme(motion = MotionPreset.Fluid.toConfig()) {
    // Every component in this subtree animates with Fluid tokens.
}
```

To honor platform accessibility settings, resolve the effective config once and pass it to `KoreTheme`:

```kotlin
val motion = resolveMotionConfig(
    preferred = MotionPreset.Fluid.toConfig(),
    reduceMotion = /* platform setting */,
    animationsDisabled = /* platform setting */,
)
KoreTheme(motion = motion) { /* ... */ }
```

`resolveMotionConfig` returns `MotionConfig.Still` when either flag is set.

### Curves

Every token is a `MotionCurve`. There are five implementations. `spec()` converts any of them to a Compose `FiniteAnimationSpec<T>`:

| Curve | What it is |
|-------|------------|
| `MotionCurve.Spring(response, dampingFraction)` | Physics spring authored by undamped period (`response`, in seconds) and damping fraction. Below `1f` it bounces; `1f` is critically damped. `spatial` tokens are springs. |
| `MotionCurve.SettledSpring(response, dampingFraction)` | Spring with damping clamped to at least `1f`, so it is guaranteed never to overshoot. It implements `EffectCurve`; `effects` tokens are settled springs. |
| `MotionCurve.Tween(durationMillis, easing, delayMillis)` | Fixed-duration tween. Defaults to the `KoreEasing.Out` curve. |
| `MotionCurve.BoundedTween(durationMillis, easing, delayMillis)` | Tween restricted to a `BoundedEasing`, so output stays in `0f..1f`. |
| `MotionCurve.Snap(delayMillis)` | Instant swap. Every curve in the `Still` preset is a `Snap`. |

Springs are authored SwiftUI-style, as `(response, dampingFraction)` with unit mass, and converted with `stiffness = (2 * PI / response)²`. `KoreSprings` exposes the conversions (`responseToStiffness`, `stiffnessToResponse`), and `MotionCurve.Spring.fromBounce(response, bounce)` builds a spring from a SwiftUI-style bounce value in `(-1f, 1f)`:

```kotlin
val spring = MotionCurve.Spring.fromBounce(response = 0.4f, bounce = 0.2f)
```

For reference, here is what the `Fluid` preset is made of. You rarely build a `MotionConfig` yourself:

```kotlin
MotionConfig(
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
```

### Easings

For fixed-duration work (loops, determinate progress, exits), `KoreEasing` provides `BoundedEasing` tokens whose output is clamped to `0f..1f`, so bounded properties (alpha, color, elevation, blur) can never overshoot even under a tween:

| Token | Curve | Intended for |
|-------|-------|--------------|
| `KoreEasing.Out` | `0.16, 1.0, 0.30, 1.0` | Fixed-duration entrances, crisp state feedback. |
| `KoreEasing.SoftOut` | `0.25, 0.90, 0.40, 1.0` | Progress bars, scrims, gentle background fades. |
| `KoreEasing.InOut` | `0.45, 0.0, 0.55, 1.0` | Looping ambient motion (shimmers, pulses), non-interactive swaps. |
| `KoreEasing.Accelerate` | `0.40, 0.0, 1.0, 1.0` | Elements leaving the viewport for good (dismissed toasts, off-screen exits). |
| `KoreEasing.Linear` | constant velocity | Spinners, timers, media scrubbers. |

```kotlin
val spec = MotionCurve.Tween(durationMillis = 2_000, easing = KoreEasing.InOut).spec<Float>()
```

Prefer springs from `MotionConfig` for interactive state changes. Reach for easings when the animation is ambient or fixed-duration by nature.

### Anatomy of a `MotionConfig`

Beyond the curve tiers, `MotionConfig` carries the behavioral switches components read alongside the curves:

- `spatialMotionEnabled`: when `false`, components skip translation, scale and rotation, and swap state directly.
- `ambientMotionEnabled`: controls continuous decorative motion (shimmers, pulsing indicators, loading loops).
- `exitSpeedMultiplier`: timescale for dismissals relative to enters; apply it with `.scaled(...)`.
- `staggerStepMillis`: per-item delay step for staggered list and grid reveals (`0` means off).
- `pressScale`: target scale while pressing tactile controls.
- `enterScale`: starting scale for entering popovers, menus and dialogs (never `0f`).

### Global scope

The active config is app-wide. `KoreTheme` provides it through `LocalMotionConfig`, exposed as `KoreTheme.motion`, and uses the `Expressive` preset by default. Every Kore component (`Button`, `PopOver`, `Carousel`, `Select`, and so on) reads its curves and switches from there, so changing `motion` at the root re-times the entire UI consistently. Prefer reading `KoreTheme.motion` over constructing a `MotionConfig` yourself.
