# Button Group

A Button Group binds several buttons into a single bordered row with hairline separators between them. It's the right control when actions belong to one task and should read as one unit — toolbar-style actions, segmented view switches, or a row of related filters.

You can use ButtonGroup for:
- Grouping 2–4 related actions into one visual control ("Copy", "Share", "Export").
- Multi-select or single-select option rows that need to feel connected.
- Toolbars where each item is a labelled button with optional icons.

When not to use ButtonGroup:
- For mutually exclusive choices where a selection must be visible — use [Segmented Button](segmented-button.md) or `Radio`.
- When the actions are unrelated — separate buttons are easier to scan.
- For more than ~5 items — the row gets cramped; use a menu or list instead.

> For deeper reference check out [Mobbin](https://mobbin.com/glossary/button-group) guide on Button Group

## Basic Example

Items are declared in the `ButtonGroupRowScope`, so they can't accidentally escape the group. State that selects an item (`ToggleButtonItem`) is hoisted:

```kotlin
var selected by remember { mutableStateOf(setOf("Bold")) }

ButtonGroup {
    ToggleButtonItem(
        selected = "Bold" in selected,
        onClick = { selected = selected.toggle("Bold") },
    ) {
        Text("Bold")
    }
    ToggleButtonItem(
        selected = "Italic" in selected,
        onClick = { selected = selected.toggle("Italic") },
    ) {
        Text("Italic")
    }
    ToggleButtonItem(
        selected = "Underline" in selected,
        onClick = { selected = selected.toggle("Underline") },
    ) {
        Text("Underline")
    }
}
```

Plain action items only need a click handler:

```kotlin
ButtonGroup {
    ClickableButtonItem(onClick = { copy() }) { Text("Copy") }
    ClickableButtonItem(onClick = { share() }) { Text("Share") }
    ClickableButtonItem(onClick = { export() }, enabled = canExport) { Text("Export") }
}
```

## Styling

### Parameters (container)

| Parameter | Type | Default | Description |
|-----------|------|---------|-------------|
| `modifier` | `Modifier` | `Modifier` | Applied to the row. |
| `shape` | `Shape` | `ButtonGroupDefaults.defaultButtonGroupShape` | Clips the whole group, so separators stay inside the border. |
| `borderStroke` | `BorderStroke` | `1.dp` of `colorScheme.backGroundVariant` | The outer border that visually binds the items. |
| `content` | `@Composable ButtonGroupRowScope.() -> Unit` | — | **Required.** The items. |

### Parameters (`ClickableButtonItem`)

| Parameter | Type | Default | Description |
|-----------|------|---------|-------------|
| `onClick` | `() -> Unit` | — | **Required.** Called when the item is tapped. |
| `enabled` | `Boolean` | `true` | When `false`, the item uses disabled colours and ignores taps. |
| `showSeparator` | `Boolean` | `true` | Draws a vertical hairline on this item's trailing edge. |
| `separatorThickness` | `Dp` | `1.dp` | Width of that hairline. |
| `colors` | `ClickableButtonColors` | `ButtonGroupDefaults.defaultClickableItemColors()` | Container/content colours for enabled and disabled states. |
| `paddingValues` | `PaddingValues` | `ButtonGroupDefaults.defaultButtonGroupContentPadding` | Padding inside the item. |
| `leadingIcon` / `trailingIcon` | `@Composable (() -> Unit)?` | `null` | Icons flanking the label. |
| `interactionSource` | `MutableInteractionSource?` | `null` | Bring your own press stream. |
| `content` | `@Composable () -> Unit` | — | **Required.** The label. |

### Parameters (`ToggleButtonItem`)

`ToggleButtonItem` takes the same shape/separator/padding parameters, plus `selected: Boolean`, and swaps the colours object for `colors: ToggleButtonColors = ButtonGroupDefaults.defaultToggleButtonColors()`. Its `onClick` is a `selectable` toggle (`Role.Checkbox`), so accessibility announces it as a multi-select option rather than a button.

```kotlin
ButtonGroup {
    ToggleButtonItem(
        selected = isPinned,
        onClick = { isPinned = !isPinned },
        showSeparator = false,
        colors = ButtonGroupDefaults.defaultToggleButtonColors(
            selectedContainerColor = KoreTheme.colorScheme.primary,
            selectedContentColor = KoreTheme.colorScheme.onPrimary,
        ),
    ) {
        Icon(imageVector = PhIcons.Regular.PushPin, contentDescription = null)
        Spacer(modifier = Modifier.width(8.dp))
        Text("Pinned")
    }
}
```

### Separators

Separators are drawn per item, not by the container — this keeps the last item from sprouting a line against the border:

```kotlin
ButtonGroup {
    ClickableButtonItem(onClick = { /* ... */ }, showSeparator = true, separatorThickness = 2.dp) {
        Text("One")
    }
    ClickableButtonItem(onClick = { /* ... */ }, showSeparator = false) {
        Text("Two")
    }
}
```

To fully restyle the divider, pass your own composable through the item's separator where supported, or set `showSeparator = false` and compose `VerticalSeparator()` yourself.

### With icons

```kotlin
ButtonGroup {
    ClickableButtonItem(
        onClick = { align(Start) },
        leadingIcon = { Icon(imageVector = PhIcons.Regular.TextAlignLeft, contentDescription = null) },
    ) { Text("Left") }
    ClickableButtonItem(
        onClick = { align(Center) },
        leadingIcon = { Icon(imageVector = PhIcons.Regular.TextAlignCenter, contentDescription = null) },
        showSeparator = false,
    ) { Text("Center") }
}
```

## Anatomy

- The container is a `Row` with `height(IntrinsicSize.Min)`, a `border`, and `clip(shape)` — so separators can't draw outside the rounded corners — followed by `selectableGroup()` to tie the items together for accessibility.
- Each item is `defaultMinSize(minHeight = 48.dp)` → `clickable`/`selectable` → `background` → `padding`, so every section shares one tap target and one baseline.
- Colours animate through `KoreTheme.motion.effects.fast()`, so pressed/selected states transition instead of flashing.
