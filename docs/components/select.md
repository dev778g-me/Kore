# Select

A Select is a closed text field that expands into an options menu when tapped — the standard control for choosing one value from a known set (country, timezone, category). The collapsed field, the menu, and the option rows all come from Kore, while the value and the expanded state stay hoisted in your code.

You can use Select for:
- Choosing one option from a list of 5–30 known values.
- Forms where the current choice must be visible at a glance.
- Field groups (e.g. a menu of timezones with a leading icon).

When not to use Select:
- For 2–4 options that should all stay visible — use [Segmented Button](segmented-button.md) or [Filter Chip](filter-chip.md).
- For free-form input — use a `TextField`.
- For toggling a single boolean — use `Switch` or `Checkbox`.

> For deeper reference check out [Mobbin](https://mobbin.com/glossary/select) guide on Select

## Basic Example

Select owns the surface and the popup; you own the value, the expanded flag, and what goes in the menu:

```kotlin
val fruits = listOf("Apple", "Banana", "Cherry", "Mango")
var selected by remember { mutableStateOf(0) }
var expanded by remember { mutableStateOf(false) }

Select(
    expanded = expanded,
    onExpandedChange = { expanded = true },
    onDismissRequest = { expanded = false },
    modifier = Modifier.width(240.dp),
    trailingContent = {
        Icon(PhIcons.Regular.CaretDown, contentDescription = null)
    },
    menuContent = {
        SelectGroup {
            fruits.forEachIndexed { index, fruit ->
                SelectGroupItem(
                    selected = selected == index,
                    onClick = {
                        selected = index
                        expanded = false
                    },
                ) {
                    Text(fruit)
                }
            }
        }
    },
) {
    Text(fruits[selected])
}
```

## Styling

### Parameters (Select)

| Parameter | Type | Default | Description |
|-----------|------|---------|-------------|
| `expanded` | `Boolean` | — | **Required.** Whether the menu is open. |
| `onExpandedChange` | `() -> Unit` | — | **Required.** Invoked when the user taps the field (set `true` to open). |
| `onDismissRequest` | `() -> Unit` | — | **Required.** Invoked when the menu should close (outside tap). |
| `enabled` | `Boolean` | `true` | When `false`, the field is non-interactive and uses disabled colours. |
| `error` | `Boolean` | `false` | Switches the border/label into the error palette. |
| `shape` | `Shape` | `SelectDefaults.defaultSelectShape` | Clipping shape of the field. |
| `colors` | `SelectColors` | `SelectDefaults.defaultSelectColors()` | Container/content/border colours for the enabled, focused and error states. |
| `borderWidth` | `Dp` | `1.dp` | Stroke width of the outline. |
| `contentPadding` | `PaddingValues` | `SelectDefaults.defaultSelectContainerPaddingValues` | Padding inside the field. |
| `leadingContent` | `@Composable () -> Unit?` | `null` | Icon or text shown before the value (e.g. a globe for timezones). |
| `trailingContent` | `@Composable () -> Unit?` | `null` | Usually the caret: `Icon(PhIcons.Regular.CaretDown, ...)`. |
| `menuContent` | `@Composable () -> Unit` | — | **Required.** The popup contents — typically a `SelectGroup` of `SelectGroupItem`s. |
| `content` | `@Composable () -> Unit` | — | **Required.** The collapsed field's contents — the current value. |

### Parameters (SelectGroup / SelectGroupItem)

| Parameter | Type | Default | Description |
|-----------|------|---------|-------------|
| `SelectGroup.shape` | `Shape` | `KoreTheme.shapes.sm` | Menu container radius. |
| `SelectGroup.containerColor` | `Color` | `colorScheme.surface` | Menu background. |
| `SelectGroup.border` | `BorderStroke?` | `1.dp` of `backGroundVariant` | Menu outline; `null` removes it. |
| `SelectGroupItem.selected` | `Boolean` | — | **Required.** Whether the row is the active choice. |
| `SelectGroupItem.onClick` | `() -> Unit` | — | **Required.** Typically updates the value *and* sets `expanded = false`. |
| `SelectGroupItem.enabled` | `Boolean` | `true` | Disables the row. |
| `SelectGroupItem.colors` | `SelectItemColors` | `SelectDefaults.defaultSelectItemColors()` | Row colours for the selected/disabled states. |
| `SelectGroupItem.leadingContent` / `trailingContent` | `@Composable () -> Unit?` | `null` | Icons flanking the label (a check on the trailing edge reads well). |

### With a leading icon

```kotlin
var timezone by remember { mutableStateOf("UTC+05:30") }
var timezoneExpanded by remember { mutableStateOf(false) }

Select(
    expanded = timezoneExpanded,
    onExpandedChange = { timezoneExpanded = true },
    onDismissRequest = { timezoneExpanded = false },
    modifier = Modifier.width(240.dp),
    leadingContent = { Icon(PhIcons.Regular.Globe, contentDescription = null) },
    trailingContent = { Icon(PhIcons.Regular.CaretDown, contentDescription = null) },
    menuContent = {
        SelectGroup {
            timezones.forEach { zone ->
                SelectGroupItem(
                    selected = timezone == zone,
                    onClick = {
                        timezone = zone
                        timezoneExpanded = false
                    },
                ) {
                    Text(zone)
                }
            }
        }
    },
) {
    Text(timezone)
}
```

### Error state

Set `error = true` when validation fails — the border switches to the error palette while keeping the rest of the field intact:

```kotlin
Select(
    expanded = false,
    onExpandedChange = {},
    onDismissRequest = {},
    error = true,
    modifier = Modifier.width(240.dp),
    trailingContent = { Icon(PhIcons.Regular.CaretDown, contentDescription = null) },
    menuContent = {},
) {
    Text("Pick a required value")
}
```

### Disabled state

```kotlin
Select(
    expanded = false,
    onExpandedChange = {},
    onDismissRequest = {},
    enabled = false,
    modifier = Modifier.width(240.dp),
    trailingContent = { Icon(PhIcons.Regular.CaretDown, contentDescription = null) },
    menuContent = {},
) {
    Text("Disabled select")
}
```

## Anatomy

- The field is a `Box` with `defaultMinSize(...)` and `width(IntrinsicSize.Max)` — it grows to its content instead of always filling the row, so pass `Modifier.width(...)` when you want a fixed width.
- Container, content and border colours are each animated from the current `error`/`enabled`/`focused` combination using `KoreTheme.motion.effects.fast()`, so focus and error changes fade rather than flash.
- Focus is tracked through the field's own `interactionSource`, so keyboard focus (D-pad/Tab) is reflected in the border colour without extra wiring.
