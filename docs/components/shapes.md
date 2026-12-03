# Shapes

A Shape defines the corner geometry of every surface in Kore. Instead of hard-coding `RoundedCornerShape(...)` everywhere, components read their radius from `KoreTheme.shapes`, so the whole app keeps one coherent corner language — and a single theme swap re-styles every card, button, sheet and dialog at once.

You can use shapes for:
- Keeping corner radii consistent across components (a `Card`, a `Dialog` and a `BottomSheet` all feel like one family).
- Switching between a rounded theme and a squircle (smooth corner) theme without touching a single component.
- Building custom surfaces that visually match the system components around them.

When not to use shapes:
- For one-off decorative geometry (a custom clip path, an angled divider) — that belongs in your own `Modifier.clip(...)`.
- To encode spacing or sizing — that is what [`sizes`](sizes.md) is for.

> For deeper reference check out [Mobbin](https://mobbin.com/glossary/shape) guide on corner radius

## Basic Example

Every shape token is a plain `Shape`, so you can drop it directly on any composable that accepts a `Shape`:

```kotlin
Box(
    modifier = Modifier
        .fillMaxWidth()
        .height(120.dp)
        .clip(KoreTheme.shapes.lg)
        .background(KoreTheme.colorScheme.surface)
        .padding(KoreTheme.sizes.md)
) {
    Text("Cropped with the lg token", textStyle = KoreTheme.typography.body2)
}
```

Components that already accept a `shape` parameter (`Card`, `Button`, `Select`, `PopOver`, …) resolve their default from the same scale:

```kotlin
Card(
    shape = KoreTheme.shapes.md,
    containerColor = KoreTheme.colorScheme.surface,
) {
    /* content */
}
```

## Styling

### Parameters

`KoreTheme.shapes` is a `KoreShapes` instance with five radius tiers:

| Parameter | Type | Default | Description |
|-----------|------|---------|-------------|
| `xl` | `Shape` | `RoundedCornerShape(34.dp)` | The largest radius — hero surfaces, full-height sheets, onboarding panels. |
| `lg` | `Shape` | `RoundedCornerShape(24.dp)` | Large containers: dialogs, big cards, floating surfaces. |
| `md` | `Shape` | `RoundedCornerShape(16.dp)` | The workhorse radius — standard cards, buttons, menus. |
| `sm` | `Shape` | `RoundedCornerShape(12.dp)` | Medium surfaces: text fields, chips, snackbars. |
| `xs` | `Shape` | `RoundedCornerShape(8.dp)` | Small elements: tooltips, badges, compact list rows. |

```kotlin
KoreShapes(
    xl = RoundedCornerShape(34.dp),
    lg = RoundedCornerShape(24.dp),
    md = RoundedCornerShape(16.dp),
    sm = RoundedCornerShape(12.dp),
    xs = RoundedCornerShape(8.dp),
)
```

### Reading the current shapes

Inside any `KoreTheme` the current tokens are always available:

```kotlin
val corner = KoreTheme.shapes.md
```

### Overriding the theme

Pass your own `KoreShapes` to `KoreTheme` and every component picks it up:

```kotlin
KoreTheme(
    shapes = KoreShapes(
        xl = RoundedCornerShape(40.dp),
        lg = RoundedCornerShape(28.dp),
        md = RoundedCornerShape(18.dp),
        sm = RoundedCornerShape(14.dp),
        xs = RoundedCornerShape(10.dp),
    )
) {
    App()
}
```

### Squircle (smooth corner) shapes

Kore ships a second preset, `KoreDefaults.defaultSmoothCornerShapes`, built from `AbsoluteSmoothCornerShape`. It rounds corners with a continuous, Apple-style squircle curve instead of a circular arc, and falls back gracefully to `RoundedCornerShape` on platforms without smooth-corner support.

```kotlin
KoreTheme(
    shapes = KoreDefaults.defaultSmoothCornerShapes
) {
    App()
}
```
