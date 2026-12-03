# Segmented Button

A Segmented Button renders mutually exclusive (single-choice) or multi-toggle (multi-choice) options as connected segments inside one rounded track. Unlike a `Dropdown`, every option is visible at once, and unlike separate buttons, the segments communicate that choosing one deselects the others.

You can use SegmentedButton for:
- Switching between 2–4 related views ("Day" / "Week" / "Month").
- Small option sets where visibility beats dropdown compactness.
- Binary groupings like "iOS" / "Android" previews.

When not to use SegmentedButton:
- For long lists — the segments shrink until labels truncate (use [Select](select.md)).
- When options aren't comparable to each other — use `FilterChip` or buttons.
- When multiple non-exclusive choices are allowed — that's a checkbox/toggle row, not a single-choice track.

> For deeper reference check out [Mobbin](https://mobbin.com/glossary/segmented-control) guide on Segmented Control

## Basic Example

Single choice: one `selected` index, hoisted. `index` and `itemCount` let the track cut the correct corner on each segment:

```kotlin
val presets = listOf("Day", "Week", "Month")
var selected by remember { mutableStateOf(0) }

SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
    presets.forEachIndexed { index, label ->
        SegmentedButtonItem(
            selected = selected == index,
            onSelected = { selected = index },
            index = index,
            itemCount = presets.size,
        ) {
            Text(label)
        }
    }
}
```

Multi choice: selections are a `Set`, and each segment toggles itself:

```kotlin
var enabled = remember { mutableStateOf(setOf("Push")) }

MultiChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
    listOf("Push", "Email", "SMS").forEachIndexed { index, label ->
        SegmentedButtonItem(
            selected = label in enabled.value,
            onSelected = {
                enabled.value = if (label in enabled.value) enabled.value - label
                else enabled.value + label
            },
            index = index,
            itemCount = 3,
        ) {
            Text(label)
        }
    }
}
```

## Styling

### Parameters (rows)

| Row | Description |
|-----|-------------|
| `SingleChoiceSegmentedButtonRow` | The track for mutually exclusive segments. |
| `MultiChoiceSegmentedButtonRow` | The track for independently toggleable segments. |

Both provide the `SingleChoiceSegmentedButtonScope` / `MultiChoiceSegmentedButtonScope` that `SegmentedButtonItem` needs (the scope computes the segment's weight and edge shapes).

### Parameters (`SegmentedButtonItem`)

| Parameter | Type | Default | Description |
|-----------|------|---------|-------------|
| `selected` | `Boolean` | — | **Required.** Whether this segment is the active choice. |
| `onSelected` / `onClick` | `() -> Unit` | — | **Required.** Invoked when the segment is tapped. |
| `index` | `Int` | — | **Required.** This segment's position — drives which corners get rounded. |
| `itemCount` | `Int` | — | **Required.** Total segments — the first/last edges are rounded, inner edges stay square. |
| `weight` | `Float` | `1f` | Flex weight within the row; raise it to let one segment grow. |
| `enabled` | `Boolean` | `true` | Disables the segment. |
| `shape` | `Shape?` | `null` | Override the auto-computed segment shape (`SegmentedButtonDefaults.itemShape(index, itemCount)`). |
| `colors` | `SegmentedButtonColors` | `SegmentedButtonDefaults.defaultSegmentedButtonColors()` | Container/content colours for selected, unselected and disabled. |
| `leadingContent` / `trailingContent` | `@Composable () -> Unit?` | `null` | Icons flanking the label. |
| `interactionSource` | `MutableInteractionSource?` | `null` | Bring your own press stream. |
| `content` | `@Composable () -> Unit` | — | **Required.** The segment's label. |

### With icons and checkmarks

```kotlin
SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
    views.forEachIndexed { index, view ->
        SegmentedButtonItem(
            selected = selectedView == view,
            onSelected = { selectedView = view },
            index = index,
            itemCount = views.size,
        ) {
            Icon(imageVector = view.icon, contentDescription = null)
            Spacer(modifier = Modifier.width(6.dp))
            Text(view.label)
        }
    }
}
```

### Custom colours

```kotlin
SegmentedButtonItem(
    selected = isDark,
    onSelected = { isDark = true },
    index = index,
    itemCount = 2,
    colors = SegmentedButtonDefaults.defaultSegmentedButtonColors(
        selectedContainerColor = KoreTheme.colorScheme.primary,
        selectedContentColor = KoreTheme.colorScheme.onPrimary,
    ),
) {
    Text("Dark")
}
```

### One segment wider

Give the segment a larger `weight` so it claims the extra space while its siblings stay compact:

```kotlin
SingleChoiceSegmentedButtonRow {
    SegmentedButtonItem(
        selected = mode == Mode.Auto,
        onSelected = { mode = Mode.Auto },
        index = 0, itemCount = 3, weight = 2f,
    ) { Text("Auto") }
    // ...two more segments with weight = 1f
}
```

## Anatomy

- The row lays segments side by side and lets the scope compute each segment's shape: outer segments get the track's outer radius, inner segments stay square, so the whole reads as one pill.
- The selected colour transition animates with the theme's effect tier — segments cross-fade instead of popping.
- `Role` and `selectableGroup` semantics are set by the row, so screen readers announce the segments as a single group of radio/checkbox choices.
