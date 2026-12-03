# Action Chip

An Action Chip is a compact, outlined control that triggers an action — not a choice. Think "Add tag", "Reply", "Today", "Share". It looks like a [Filter Chip](filter-chip.md) but behaves like a button: one tap, one result, no selected state.

You can use ActionChip for:
- Inline, low-emphasis actions next to content ("Reply" on a message).
- Quick-pick actions with an icon ("Today", "Nearby", "Share").
- Action toolbars where a full button would dominate the row.

When not to use ActionChip:
- For toggling selection — use [Filter Chip](filter-chip.md), which carries `selected` state.
- For the primary action of a screen — use a `PrimaryButton`.
- When the action is destructive — colour and placement need to make that obvious; a neutral chip hides it.

> For deeper reference check out [Mobbin](https://mobbin.com/glossary/action-chip) guide on Action Chip

## Basic Example

```kotlin
ActionChip(onClick = { viewModel.addTag() }) {
    Text("Add tag")
}
```

## Styling

### Parameters

| Parameter | Type | Default | Description |
|-----------|------|---------|-------------|
| `onClick` | `() -> Unit` | — | **Required.** Called when the chip is tapped. |
| `leadingIcon` | `@Composable () -> Unit?` | `null` | Icon before the label. |
| `trailingIcon` | `@Composable () -> Unit?` | `null` | Icon after the label. |
| `shape` | `Shape` | `ChipDefaults.defaultActionChipShape` (`KoreTheme.shapes.xs`) | Clipping shape. |
| `colors` | `ActionChipColors` | `ChipDefaults.defaultActionChipColors()` | Container/content/border colours. Defaults: `surface` / `onSurface` / border `backGroundVariant`. |
| `elevation` | `Dp` | `ChipDefaults.defaultChipElevation` (`2.dp`) | Shadow height. |
| `borderWidth` | `Dp` | `1.dp` | Outline thickness. |
| `itemSpacing` | `Dp` | `ChipDefaults.defaultChipSpacing` (`4.dp`) | Gap between icon and label. |
| `paddingValues` | `PaddingValues` | `ChipDefaults.defaultChipPaddingValues` (`horizontal = KoreTheme.sizes.sm`) | Padding inside the chip. |
| `interactionSource` | `MutableInteractionSource?` | `null` | Bring your own press stream. |
| `label` | `@Composable () -> Unit` | — | **Required.** The chip's text. |

### With a leading icon

```kotlin
ActionChip(
    onClick = { pickDate() },
    leadingIcon = {
        Icon(
            imageVector = PhIcons.Regular.Calendar,
            contentDescription = null,
            modifier = Modifier.padding(end = 4.dp),
        )
    },
) {
    Text("Today")
}
```

### Icon-only row

```kotlin
Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
    ActionChip(onClick = { reply() }) {
        Icon(
            imageVector = PhIcons.Regular.ArrowLeft,
            contentDescription = "Reply",
        )
    }
    ActionChip(onClick = { share() }) {
        Icon(
            imageVector = PhIcons.Regular.ShareNetwork,
            contentDescription = "Share",
        )
    }
}
```

### Custom colours

```kotlin
ActionChip(
    onClick = { join() },
    colors = ChipDefaults.defaultActionChipColors(
        containerColor = KoreTheme.colorScheme.primary,
        contentColor = KoreTheme.colorScheme.onPrimary,
        borderColor = Color.Transparent,
    ),
) {
    Text("Join")
}
```

## Anatomy

- The chip is `defaultMinSize(minHeight = 32.dp)` → `shadow` → `clip` → `clickable(role = Role.Button)` → `background` → `padding`, with the label rendered through `LocalContentColor`.
- The outline (`borderWidth`) and background are drawn in the same shape token, so the border hugs the corners exactly.
- Because it declares `Role.Button`, screen readers say "button, Add tag" — correctly distinguishing it from the `Role.Checkbox` used by [Filter Chip](filter-chip.md).
- Minimum height is `ChipDefaults.defaultMinChipHeight` (`32.dp`) — visually compact; if it sits in a touch-critical row, add vertical padding around it rather than inflating the chip.
