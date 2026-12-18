# Indication

Indication is the visual feedback a surface gives when it's pressed or clicked — Kore ships two flavours: a classic **Ripple** that spreads from the touch point, and a subtle **Scale** press that shrinks the whole surface. You choose the flavour on `KoreTheme`, and every clickable component in the app follows along.

You can use indication for:
- Choosing app-wide press feedback: ripple vs. scale.
- Tuning how strongly surfaces shrink on press with `koreScaleIndication(pressedScale = ...)`.
- Supplying a fully custom `IndicationNodeFactory` for brand-specific feedback.

When not to use indication:
- For hover/focus rings or selection checkmarks — that's `border`/`colors` on the component.
- To animate content *inside* a surface — indication is a draw node on the surface itself, applied after `clip`, `clickable` and `background`.

> For deeper reference check out [Indication in Compose](https://developer.android.com/develop/ui/compose/graphics/draw/modifiers#indication)

## Basic Example

The default theme uses ripples. Switch the whole app to scale press with one parameter:

```kotlin
KoreTheme(
    indicationType = IndicationType.Scale,
) {
    App()
}
```

Both flavours are automatically bounded by the component's shape — the feedback scales or ripples inside the corner radius instead of leaking outside it.

## Styling

### Parameters

| Parameter | Type | Default | Description |
|-----------|------|---------|-------------|
| `indicationType` | `IndicationType` | `KoreDefaults.defaultIndicationType` (`IndicationType.Ripple`) | Which press feedback every clickable surface uses: `Ripple` or `Scale`. |
| `indication` | `IndicationNodeFactory?` | `null` | Escape hatch — a fully custom indication. When set, it wins over `indicationType`. |

```kotlin
KoreTheme(
    indicationType = IndicationType.Ripple,
) {
    App()
}
```

### Ripple vs. Scale

```kotlin
// Ripple — a wave of colour spreads from the touch point
KoreTheme(indicationType = IndicationType.Ripple) { App() }

// Scale — the whole surface dips to 97% while pressed
KoreTheme(indicationType = IndicationType.Scale) { App() }

// Scale with a stronger dip
KoreTheme(
    indication = koreScaleIndication(pressedScale = 0.93f)
) { App() }
```

`pressedScale` defaults to `0.97f`. Values closer to `1f` are subtler (`0.97f` = 3% shrink); lower values are more tactile (`0.9f` = 10% shrink). The slider range used by the showcase is `0.5f..1f`.

### Scoping indication to a subtree

Because it's just another `KoreTheme` parameter, you can wrap part of the UI in its own theme to preview or override the feedback locally:

```kotlin
@Composable
private fun ScopedIndication(
    type: IndicationType,
    pressScale: Float,
    content: @Composable () -> Unit,
) {
    KoreTheme(
        typography = KoreTheme.typography,
        sizes = KoreTheme.sizes,
        shapes = KoreTheme.shapes,
        colorScheme = KoreTheme.colorScheme,
        motion = KoreTheme.motion,
        indicationType = type,
        indication = if (type == IndicationType.Scale) {
            koreScaleIndication(pressedScale = pressScale)
        } else {
            null
        },
    ) {
        Box { content() }
    }
}
```

### Custom indication builders

Kore exposes the two factories it uses, so you can tweak them or supply your own:

```kotlin
// Ripple with a custom colour and no bounds
KoreTheme(
    indication = koreRipple(
        color = KoreTheme.colorScheme.primary,
        bounded = false,
        radius = 120.dp,
    )
) {
    App()
}
```

```kotlin
// Scale press with a stronger dip than the theme default
KoreTheme(
    indication = koreScaleIndication(pressedScale = 0.93f)
) {
    App()
}
```

| Builder | Parameters | Description |
|---------|-----------|-------------|
| `koreRipple(color, bounded, radius)` | `color: Color = Color.Black`, `bounded: Boolean = true`, `radius: Dp = Dp.Unspecified` | Foundation-style ripple. `bounded = true` clips it to the surface shape; `false` lets it bleed past the edges (useful for circular icon buttons). |
| `koreScaleIndication(pressedScale, pressAnimationSpec, releaseAnimationSpec)` | `pressedScale: Float = 0.97f`, `pressAnimationSpec: FiniteAnimationSpec<Float>`, `releaseAnimationSpec: FiniteAnimationSpec<Float>` | Scale-only feedback: the surface shrinks to `pressedScale` while pressed. The animation specs default to the quick spatial motion tier and its scaled exit variant. |

### How it works

Indication is a draw modifier node, so it only affects content drawn *after* it. Kore applies `clip`, then `clickable`, then `background` in that order — which is why the press effect scales or ripples the whole surface instead of leaking outside the corner radius. Keep the same ordering (`clip` → interaction → `background`) in your own composables and the theme indication will behave identically.

When using `KoreTheme(indicationType = IndicationType.Scale)`, pressing animates with `KoreTheme.motion.spatial.quick` and releasing uses that tier scaled by `KoreTheme.motion.exitSpeedMultiplier`. Under the `Still` motion preset both collapse to a snap.
