# Motion

Motion is Kore's animation system. Instead of scattering raw `spring(...)` and `tween(...)` specs through the codebase, you ask the theme for a token — `KoreTheme.motion.spatial.snappy()` — and get back a `FiniteAnimationSpec` that already matches the app's personality. Movement can bounce; colors never do.

You can use motion for:
- Animating state changes (press scale, offsets, progress) with the app's shared spring feel.
- Enter/exit animations for popovers, sheets and dialogs via ready-made transition recipes.
- Switching the entire app between presets (`Expressive`, `Standard`, `None`) from one `KoreTheme` parameter.

When not to use motion:
- For one-off, non-themeable animations (a loading shimmer with its own timing) — use a local spec.
- For `KoreMotion.None`-sensitive UI where you *want* the animation to snap in tests — read a token instead of hard-coding, so the preset still applies.

## Basic Example

Tokens are `invoke` operators: call them like a function to get the spec.

```kotlin
var expanded by remember { mutableStateOf(false) }

val offsetY by animateFloatAsState(
    targetValue = if (expanded) 0f else 64f,
    animationSpec = KoreTheme.motion.spatial.gentle(),
    label = "sheet",
)
```

Press feedback uses the same token language:

```kotlin
val scale by animateFloatAsState(
    targetValue = if (pressed) 0.96f else 1f,
    animationSpec = KoreTheme.motion.spatial.snappy(),
    label = "press",
)
```

## Styling

### Motion tiers

`KoreTheme.motion` exposes two tiers. Each field is a `MotionToken` you call at the animation site.

| Tier | Token | Intended for |
|------|-------|--------------|
| `spatial` | `snappy` | Presses, toggles, checkboxes, chips — anything under the finger. |
| `spatial` | `default` | Cards, popovers, tab indicators — standard movement. |
| `spatial` | `gentle` | Sheets, dialogs, drawers, pages — large, calm movement. |
| `spatial` | `gesture` | Drag release, fling, swipe — follows the user's momentum. |
| `effects` | `fast` | Press tints, icon crossfades, quick exits. |
| `effects` | `default` | State color shifts, scrims, fades. |
| `effects` | `slow` | Theme switches, large ambient fades. |

`spatial` tokens may carry a subtle spring personality (`Expressive` bounces). `effects` tokens are always critically damped — color and opacity never overshoot.

```kotlin
// Movement can spring
val offsetX by animateFloatAsState(
    targetValue = targetX,
    animationSpec = KoreTheme.motion.spatial.gesture(),
    label = "fling",
)

// Colors never overshoot
val containerColor by animateColorAsState(
    targetValue = if (selected) primary else surface,
    animationSpec = KoreTheme.motion.effects.default(),
    label = "tint",
)
```

Each token accepts an optional visibility threshold:

```kotlin
animateFloatAsState(
    targetValue = progress,
    animationSpec = KoreTheme.motion.spatial.default(visibilityThreshold = 0.01f),
)
```

### Transition recipes

`KoreTheme.motion.transitions` provides ready-made `EnterTransition` / `ExitTransition` pairs for `AnimatedVisibility`:

| Recipe | Pair | Intended for |
|--------|------|--------------|
| `fadeIn()` / `fadeOut()` | plain opacity fade | Replacing content in place. |
| `popIn()` / `popOut()` | fade + scale (0.92 → 1) | Popovers, menus, tooltips, dialogs. |
| `sheetIn()` / `sheetOut()` | fade + vertical slide | Bottom sheets, snackbars, floating bars. |

```kotlin
AnimatedVisibility(
    visible = expanded,
    enter = KoreTheme.motion.transitions.popIn(),
    exit = KoreTheme.motion.transitions.popOut(),
) {
    MenuSurface { /* ... */ }
}
```

```kotlin
AnimatedVisibility(
    visible = visible,
    enter = KoreTheme.motion.transitions.sheetIn(),
    exit = KoreTheme.motion.transitions.sheetOut(),
) {
    SnackbarSurface(message = message)
}
```

### Presets

| Preset | Feel |
|--------|------|
| `KoreMotion.Expressive` | Kore's signature feel — alive, tactile, responsive. Subtle organic bounce on movement; zero bounce on colors and fades. The default. |
| `KoreMotion.Standard` | Crisp, utilitarian, poised. Spring-driven but with virtually no overshoot. |
| `KoreMotion.None` | Zero animation — every transition and state snaps immediately. Useful for tests and screenshot runs. |

Pick the preset once, at the root:

```kotlin
KoreTheme(motion = KoreMotion.Standard) {
    App()
}
```

### Anatomy of a token

Tokens are either physics-driven springs or an immediate snap, resolved to a `FiniteAnimationSpec<T>` when you call them:

- `SpringToken(responseSeconds, dampingRatio)` — a damped spring. `dampingRatio < 1` introduces bounce (used by `spatial`); `1f` is critically damped (used by `effects`).
- `SnapToken` — resolves to `snap()`, i.e. no animation.

```kotlin
// Where the tokens come from — for reference, not daily use
EffectMotion(
    fast = SpringToken(responseSeconds = 0.11f, dampingRatio = 1f),
    default = SpringToken(responseSeconds = 0.17f, dampingRatio = 1f),
    slow = SpringToken(responseSeconds = 0.24f, dampingRatio = 1f),
)
```

Prefer `KoreTheme.motion` over constructing `KoreMotion` yourself — the composition local (`LocalKoreMotion`) is what keeps every component in sync.

### Global scope

The active preset is app-wide, provided by `KoreTheme` through `LocalKoreMotion`. Every Kore component (`Button`, `PopOver`, `Carousel`, `Select`, …) animates from the same tokens, so changing `motion` at the root re-times the entire UI consistently.
