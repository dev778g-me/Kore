# Shimmer

Shimmer is a draw modifier that sweeps a soft gradient across a composable on an infinite loop. It's the motion behind every skeleton, and you can apply it to any surface of your own to signal "content is loading here".

You can use `Modifier.shimmer()` for:
- Animating custom placeholder shapes that aren't covered by the skeleton components.
- Adding life to a static loading block (images, map previews, media tiles).
- Matching the sweep of nearby `Skeleton` components exactly (same gradient, same speed).

When not to use shimmer:
- For content that's already structured — [Skeleton](skeleton.md) builds text/card/circle layouts for you.
- For determinate progress — use `ProgressIndicator`.
- As a permanent effect — shimmer always reads as "loading".

> The modifier lives on the [Modifier Extensions](modifierExtension.md) page as part of Kore's utility modifiers.

## Basic Example

```kotlin
Box(
    modifier = Modifier
        .fillMaxWidth()
        .height(64.dp)
        .background(KoreTheme.colorScheme.surface, KoreTheme.shapes.md)
        .shimmer(shape = KoreTheme.shapes.md),
)
```

Order matters: put `shimmer()` after your base `background` so the sweep paints on top of it, and give it the same `shape` so the gradient clips to the corners.

## Parameters

| Parameter | Type | Default | Description |
|-----------|------|---------|-------------|
| `colors` | `List<Color>?` | `null` (theme default) | The gradient stops that travel across the surface. Defaults to three `backGroundVariant` stops at `0.7 → 0.3 → 0.7` alpha. |
| `shape` | `Shape?` | `null` → `KoreTheme.shapes.md` | Clips the shimmering gradient to a shape. |

### Custom gradient

Keep the shimmer inside your palette by passing stops from the active color scheme:

```kotlin
Modifier.shimmer(
    colors = listOf(
        KoreTheme.colorScheme.surface,
        KoreTheme.colorScheme.backGroundVariant,
        KoreTheme.colorScheme.surface,
    ),
    shape = CircleShape,
)
```

### Shimmering a circular tile

```kotlin
Box(
    modifier = Modifier
        .size(96.dp)
        .shimmer(shape = CircleShape),
)
```

## Anatomy

- The modifier is `composed`, so each call site gets its own `rememberInfiniteTransition`.
- It measures itself (`onGloballyPositioned`) and slides the gradient's start/end offsets from `-2 × width` to `2 × width`, repeating every `2000 ms` with a plain `tween` — the sweep covers the surface and re-enters from the opposite side.
- The gradient is applied through `Modifier.background(brush, shape)`, which is why the shape clips it and why the shimmer sits *under* any content you draw after it.
- Colours default to `KoreTheme.colorScheme.backGroundVariant`, so the effect follows your theme automatically — no extra wiring when the palette changes.

## Shimmer vs. Skeleton

| | [Skeleton](skeleton.md) | `Modifier.shimmer()` |
|---|---|---|
| Gives you | Ready-made layouts: box, text lines, circle, card | Just the animated gradient |
| Shape | Handled for you (delegates to `shimmer(shape)`) | You pass `shape` yourself |
| Best for | Loading states for typical content | Custom or branded placeholder surfaces |

If you find yourself laying out several `SkeletonBox`es by hand, reach for `SkeletonCard`/`SkeletonText` first and keep `shimmer()` for the cases they don't cover.
