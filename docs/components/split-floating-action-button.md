# Split Floating Action Button

A Split Floating Action Button divides the FAB into two tappable regions: a large primary section and a smaller secondary section separated by a hairline. It lets you expose a secondary action without adding a second floating button to the screen — think "Compose" + a dropdown arrow, or "Capture" + "Upload".

You can use SplitFloatingActionButton for:
- Pairing a primary action with one related secondary action.
- Replacing a small FAB stack with a single floating control.
- Keeping the secondary action one thumb-reach away from the primary one.

When not to use SplitFloatingActionButton:
- For more than two actions — use a menu instead.
- When the two actions aren't related — two separate buttons communicate that better.
- For navigation — keep FABs for actions.

## Basic Example

The content runs in a `SplitFloatingActionButtonScope`, which is a `RowScope`. `LeadingItem` starts the pill, `TrailingItem` ends it, and a vertical separator (on by default) divides them:

```kotlin
SplitFloatingActionButton(
    shape = KoreTheme.shapes.xl,
) {
    LeadingItem(
        onClick = { viewModel.capture() },
    ) {
        Icon(imageVector = PhIcons.Regular.Camera, contentDescription = "Capture")
        Spacer(modifier = Modifier.width(8.dp))
        Text("Capture", textStyle = KoreTheme.typography.title2)
    }

    TrailingItem(
        onClick = { viewModel.openGallery() },
    ) {
        Icon(imageVector = PhIcons.Regular.Images, contentDescription = "Gallery")
    }
}
```

## Styling

### Container

| Parameter | Type | Default | Description |
|-----------|------|---------|-------------|
| `modifier` | `Modifier` | `Modifier` | Applied to the outer row. |
| `shape` | `Shape` | `KoreTheme.shapes.xl` | Clips the whole group — use a large radius so the ends stay pill-shaped. |
| `content` | `@Composable SplitFloatingActionButtonScope.() -> Unit` | — | **Required.** The items; use `LeadingItem`, `TrailingItem` or `Item`. |

### Items (`LeadingItem` / `TrailingItem` / `Item`)

| Parameter | Type | Default | Description |
|-----------|------|---------|-------------|
| `onClick` | `() -> Unit` | — | **Required.** Called when this section is tapped. |
| `enabled` | `Boolean` | `true` | When `false`, the section uses disabled colours and ignores taps. |
| `showSeparator` | `Boolean` | `true` for `LeadingItem`, `false` for `TrailingItem` | Draws a vertical separator on the trailing edge of the item. |
| `shape` | `Shape` | `FloatingActionButtonDefaults.itemShape(isStart)` | Rounded on the outer edge, square on the seam: `defaultStartFabShape` / `defaultEndFabShape` (28.dp outer radius). |
| `contentPaddingValues` | `PaddingValues` | `FloatingActionButtonDefaults.defaultSplitFloatingActionButtonItemPaddingValues` (`16.dp` horizontal) | Horizontal padding inside the section. |
| `colors` | `FloatingActionButtonColors` | `FloatingActionButtonDefaults.defaultFloatingActionButtonColors()` | Container/content colours for enabled and disabled. |
| `separator` | `@Composable () -> Unit` | `FloatingActionButtonDefaults.DefaultSeparator()` | Replace to customise the divider (it's just a `VerticalSeparator`). |
| `content` | `@Composable RowScope.() -> Unit` | — | **Required.** The section's content. |

`Item` is the underlying primitive both named helpers delegate to — use it directly when you need both sections custom-shaped:

```kotlin
SplitFloatingActionButton {
    Item(
        onClick = { primary() },
        showSeparator = true,
        shape = FloatingActionButtonDefaults.defaultStartFabShape,
    ) {
        Icon(imageVector = PhIcons.Regular.Plus, contentDescription = "Add")
        Spacer(modifier = Modifier.width(8.dp))
        Text("Add", textStyle = KoreTheme.typography.title2)
    }
    Item(
        onClick = { secondary() },
        showSeparator = false,
        shape = FloatingActionButtonDefaults.defaultEndFabShape,
    ) {
        Icon(imageVector = PhIcons.Regular.CaretDown, contentDescription = "More")
    }
}
```

### Flat / custom sections

```kotlin
SplitFloatingActionButton(shape = RoundedCornerShape(24.dp)) {
    LeadingItem(
        onClick = { /* ... */ },
        colors = FloatingActionButtonDefaults.defaultFloatingActionButtonColors(
            containerColor = KoreTheme.colorScheme.surface,
            contentColor = KoreTheme.colorScheme.onSurface,
        ),
        separator = { VerticalSeparator() },
    ) {
        Text("Save as draft", textStyle = KoreTheme.typography.title2)
    }
    TrailingItem(onClick = { /* ... */ }) {
        Icon(imageVector = PhIcons.Regular.DotsThree, contentDescription = "More options")
    }
}
```

## Anatomy

- Each section is `clip` → `clickable` → `background` → `padding`, with a `56.dp` minimum height so both halves match the standard FAB.
- `LeadingItem` gets `defaultStartFabShape` (rounded on the left, flat on the seam) and `TrailingItem` gets `defaultEndFabShape` (flat on the seam, rounded on the right) — together they read as one pill split down the middle.
- Section colours and content colour are provided via `LocalContentColor`, so icons and text inside tint themselves.
