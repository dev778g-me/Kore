# Tooltip

A Tooltip is a small popup that appears near an element to explain what it does — "Copy link", "Settings", a shortcut hint. Kore's tooltip wraps its child, triggering on mouse hover and long-press on touch, and animates in with the theme's `popIn`-style spring.

You can use Tooltip for:
- Explaining icon-only buttons (a bare glyph is often ambiguous).
- Revealing secondary metadata on hover ("Liked by 128 people").
- Hints that appear before a first-time action.

When not to use Tooltip:
- For essential information — hover doesn't exist on touch-only devices, so anything required must be visible without it.
- As a persistent label — if the text must always show, put the text in the UI.
- For rich, interactive content — use [PopOver](popover.md).

> For deeper reference check out [Mobbin](https://mobbin.com/glossary/tooltip) guide on Tooltip

## Basic Example

Wrap the anchor; the tooltip lives inside:

```kotlin
Tooltip(
    tooltipContent = { Text("Copy link") },
    position = TooltipPositions.Top,
) {
    GhostIconButton(onClick = { copyLink() }) {
        Icon(PhIcons.Regular.Copy, contentDescription = "Copy link")
    }
}
```

Trigger: hover with a mouse, long-press on a touch screen. It stays visible for a short moment after the pointer leaves (`TooltipDefaults.defaultVisibleDurationMillis`).

## Styling

### Parameters

| Parameter | Type | Default | Description |
|-----------|------|---------|-------------|
| `tooltipContent` | `@Composable () -> Unit` | — | **Required.** The bubble's contents — usually one short `Text`. |
| `content` | `@Composable () -> Unit` | — | **Required.** The anchor the tooltip attaches to. |
| `toolTipState` | `ToolTipState` | `rememberTooltipState()` | Visibility state; hold it if you want to show/dismiss programmatically. |
| `position` | `TooltipPositions` | `TooltipPositions.Top` | `Top`, `Bottom`, `Left`, `Right`. |
| `positionProvider` | `PopupPositionProvider` | `TooltipDefaults.rememberTooltipPosition(position)` | Override for fully custom placement. |
| `containerColor` | `Color` | `KoreTheme.colorScheme.surface` | Bubble background. |
| `contentColor` | `Color` | `KoreTheme.colorScheme.onSurface` | Text/icon colour inside the bubble. |
| `shape` | `Shape` | `KoreTheme.shapes.xs` | Bubble radius. |
| `elevation` | `Dp` | `TooltipDefaults.defaultTooltipElevation` | Shadow height. |
| `borderStroke` | `BorderStroke?` | `null` | Optional outline. |
| `modifier` | `Modifier` | `Modifier` | Applied to the wrapper. |

### Positions

```kotlin
Tooltip(tooltipContent = { Text("Copy link") }, position = TooltipPositions.Top) { /* anchor */ }
Tooltip(tooltipContent = { Text("This action cannot be undone") }, position = TooltipPositions.Bottom) {
    PrimaryButton(onClick = { delete() }) { Text("Delete") }
}
```

### Custom surface

```kotlin
Tooltip(
    tooltipContent = { Text("Primary colored tooltip") },
    containerColor = KoreTheme.colorScheme.primary,
    contentColor = KoreTheme.colorScheme.onPrimary,
    shape = KoreTheme.shapes.sm,
    position = TooltipPositions.Top,
) {
    PrimaryButton(onClick = { /* ... */ }) { Text("Hover me") }
}
```

### Programmatic control (`ToolTipState`)

```kotlin
val tooltipState = rememberTooltipState(isPersistent = true)

Tooltip(
    toolTipState = tooltipState,
    tooltipContent = { Text("Step 1 of 3") },
) {
    Badge(content = { Text("1") })
}

// from a coroutine:
tooltipState.show()     // suspend — animates it open
tooltipState.dismiss()  // close immediately
```

| Parameter (`rememberTooltipState`) | Default | Description |
|------------------------------------|---------|-------------|
| `initialIsVisible` | `false` | Start open (useful for first-run coach marks). |
| `isPersistent` | `false` | Keep it open until explicitly dismissed instead of auto-hiding. |
| `mutatorMutex` | `null` | Bring your own mutex to serialise show/dismiss calls. |

### Bare content anchor

Tooltips aren't limited to buttons — any composable can carry one:

```kotlin
Row(verticalAlignment = Alignment.CenterVertically) {
    Tooltip(tooltipContent = { Text("Liked by 128 people") }) {
        Icon(
            imageVector = PhIcons.Regular.Heart,
            contentDescription = "Like",
            modifier = Modifier.padding(4.dp),
        )
    }
}
```

## Anatomy

- The anchor gets two `pointerInput` detectors: one for hover/press-and-release, one for long-press (using `viewConfiguration.longPressTimeoutMillis` as the press timeout).
- The bubble renders in a `Popup` positioned by `positionProvider`, so it can escape the parent's bounds — no clipping issues inside scrollable rows.
- Enter/exit animate scale (`0.85 → 1`) and alpha with spring specs: medium-bouncy on the way in, no-bouncy on the way out — the same language as [PopOver](popover.md).
- `shape`, `containerColor`, `contentColor` and `elevation` all come from the theme, so tooltips track your palette automatically.
