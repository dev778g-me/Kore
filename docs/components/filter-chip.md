# Filter Chip

A Filter Chip is a compact, self-contained toggle used to filter content or express an optional choice. Chips sit in wrapping rows: tapping one selects or deselects it, and the surrounding list updates immediately. Selected state is carried on the chip itself, so multiple chips can be active at once.

You can use FilterChip for:
- Toggling optional facets ("Unread", "Starred", "Attachments").
- Multi-select tags, categories or attribute filters.
- Compact settings where a checkbox list would take too much space.

When not to use FilterChip:
- For mutually exclusive choices — use [Segmented Button](segmented-button.md) or `Radio`.
- When choices must stay visible with long labels — a `Select` scales better than a chip row.
- For an action that happens once (rather than toggling state) — use [Action Chip](action-chip.md).

> For deeper reference check out [Mobbin](https://mobbin.com/glossary/filter-chip) guide on Filter Chip

## Basic Example

Chips usually live in a flow of `FlowRow`; selection is hoisted as a `Set`:

```kotlin
val filters = listOf("Unread", "Starred", "Attachments")
var selected by remember { mutableStateOf(setOf<String>()) }

FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
    filters.forEach { filter ->
        FilterChip(
            selected = filter in selected,
            onClick = {
                selected = if (filter in selected) selected - filter else selected + filter
            },
        ) {
            Text(filter)
        }
    }
}
```

## Styling

### Parameters

| Parameter | Type | Default | Description |
|-----------|------|---------|-------------|
| `selected` | `Boolean` | — | **Required.** Whether the chip is active — drives the container/content colours. |
| `onClick` | `() -> Unit` | — | **Required.** Toggle handler; add/remove from your selection set here. |
| `enabled` | `Boolean` | `true` | When `false`, the chip ignores taps and uses disabled colours. |
| `leadingIcon` | `@Composable () -> Unit?` | `null` | Icon before the label (a check on a selected filter reads well). |
| `trailingIcon` | `@Composable () -> Unit?` | `null` | Icon after the label (e.g. a small "x" for removable chips). |
| `shape` | `Shape` | `ChipDefaults.defaultActionChipShape` | Clipping shape — the pill radius. |
| `colors` | `FilterChipColors` | `ChipDefaults.defaultFilterChipColors()` | Container/content colours across selected, unselected and disabled states. |
| `elevation` | `Dp` | `ChipDefaults.defaultChipElevation` | Shadow height. |
| `border` | `BorderStroke?` | `null` | Outline drawn around the chip. |
| `itemSpacing` | `Dp` | `ChipDefaults.defaultChipSpacing` | Gap between the icons and the label. |
| `paddingValues` | `PaddingValues` | `ChipDefaults.defaultChipPaddingValues` | Padding inside the chip. |
| `interactionSource` | `MutableInteractionSource?` | `null` | Bring your own press stream. |
| `label` | `@Composable () -> Unit` | — | **Required.** The chip's text. |

### With icons

A trailing check makes the selected state unmistakable without relying on colour alone:

```kotlin
FilterChip(
    selected = isSelected,
    onClick = { onToggle() },
    trailingIcon = if (isSelected) {
        { Icon(PhIcons.Regular.Check, contentDescription = "Active") }
    } else null,
) {
    Text(label)
}
```

### With a border and no fill

```kotlin
FilterChip(
    selected = isSelected,
    onClick = { onToggle() },
    border = BorderStroke(1.dp, KoreTheme.colorScheme.backGroundVariant),
    colors = ChipDefaults.defaultFilterChipColors(
        selectedContainerColor = KoreTheme.colorScheme.primary.copy(alpha = 0.12f),
        selectedContentColor = KoreTheme.colorScheme.primary,
    ),
) {
    Text(label)
}
```

### Disabled

```kotlin
FilterChip(
    selected = false,
    onClick = { /* never called */ },
    enabled = isFeatureAvailable,
) {
    Text("Beta")
}
```

### Removable chips (trailing x)

```kotlin
FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
    activeTags.forEach { tag ->
        FilterChip(
            selected = true,
            onClick = { activeTags = activeTags - tag },
            trailingIcon = {
                Icon(PhIcons.Regular.X, contentDescription = "Remove $tag")
            },
        ) {
            Text(tag)
        }
    }
}
```

## Anatomy

- Container and content colours animate toward their target with `animateColorAsState`, so selecting a chip cross-fades through the theme's effect tier rather than snapping.
- The chip uses `Modifier.selectable(role = Role.Checkbox)` — screen readers announce it as a checkable option, which is correct for filters and wrong for buttons (that's [Action Chip](action-chip.md)'s `Role.Button`).
- The layout is `defaultMinSize(minHeight = ChipDefaults.defaultMinChipHeight)` → `shadow` → `clip` → interaction → label, so every chip shares one comfortable touch target.
