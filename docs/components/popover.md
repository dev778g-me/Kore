# PopOver

A PopOver is an anchored popup surface for rich, interactive content — a small form, a confirmation with buttons, a user card. Unlike a [Tooltip](tooltip.md) (passive hint) or a [Dialog](dialog.md) (blocks the screen), a PopOver floats next to its trigger and lets the rest of the UI stay live.

You can use PopOver for:
- Anchored detail panels (tap an avatar → show a mini profile card).
- Inline confirmations with Cancel/Confirm actions.
- Small secondary forms that belong next to their trigger.

When not to use PopOver:
- For blocking decisions — use a `Dialog`, which enforces focus.
- For a single line of help text — a [Tooltip](tooltip.md) is lighter.
- For long content that needs scrolling — use a sheet or dialog.

> For deeper reference check out [Mobbin](https://mobbin.com/glossary/popover) guide on Popover

## Basic Example

You own the visibility; `PopOver` renders the surface at the anchor:

```kotlin
var visible by remember { mutableStateOf(false) }

Box {
    PrimaryButton(onClick = { visible = !visible }) { Text("Show popover") }

    PopOver(
        visible = visible,
        onDismissRequest = { visible = false },
        position = PopoverPositions.Bottom,
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(KoreTheme.sizes.xs)) {
            Text("Popover title", textStyle = KoreTheme.typography.title3)
            Text(
                "This is arbitrary content shown in an anchored popup.",
                textStyle = KoreTheme.typography.body3,
                color = KoreTheme.colorScheme.onBackGroundVariant,
            )
            Row(horizontalArrangement = Arrangement.spacedBy(KoreTheme.sizes.xs)) {
                GhostButton(onClick = { visible = false }) { Text("Cancel") }
                PrimaryButton(onClick = { visible = false }) { Text("Confirm") }
            }
        }
    }
}
```

## Styling

### Parameters

| Parameter | Type | Default | Description |
|-----------|------|---------|-------------|
| `visible` | `Boolean` | — | **Required.** Whether the surface is shown. |
| `onDismissRequest` | `() -> Unit` | — | **Required.** Called when the user taps outside (or focus is lost) — set `visible = false` here. |
| `content` | `@Composable () -> Unit` | — | **Required.** The surface's contents — any layout you like. |
| `position` | `PopoverPositions` | `PopoverPositions.Bottom` | `Top`, `Bottom`, `Left`, `Right`. |
| `positionProvider` | `PopupPositionProvider` | `PopoverDefaults.rememberPopoverPosition(position)` | Override for custom placement/offset. |
| `containerColor` | `Color` | `KoreTheme.colorScheme.surface` | Surface background. |
| `contentColor` | `Color` | `KoreTheme.colorScheme.onSurface` | Default text colour inside. |
| `shape` | `Shape` | `KoreTheme.shapes.sm` | Surface radius. |
| `elevation` | `Dp` | `PopoverDefaults.defaultPopoverElevation` | Shadow height. |
| `borderStroke` | `BorderStroke` | `1.dp` of `colorScheme.backGroundVariant` | Outline around the surface. |
| `modifier` | `Modifier` | `Modifier` | Applied to the surface container. |

### Positions

```kotlin
PopOver(
    visible = visible,
    onDismissRequest = { visible = false },
    position = PopoverPositions.Right,
) {
    UserProfileCard(user = user, onMessage = { visible = false })
}
```

Show the popover on whichever side fits — anchor it below a trigger with `Bottom`, beside it with `Left`/`Right`.

### Custom surface

```kotlin
PopOver(
    visible = visible,
    onDismissRequest = { visible = false },
    containerColor = KoreTheme.colorScheme.primary,
    contentColor = KoreTheme.colorScheme.onPrimary,
    shape = KoreTheme.shapes.lg,
    elevation = 16.dp,
) {
    Column(
        modifier = Modifier.padding(KoreTheme.sizes.md),
        verticalArrangement = Arrangement.spacedBy(KoreTheme.sizes.sm),
    ) {
        Text("Upgrade required", textStyle = KoreTheme.typography.title3)
        PrimaryButton(onClick = { visible = false }) { Text("See plans") }
    }
}
```

### Nested content with actions

Because `content` is arbitrary, interactive children (buttons, fields, lists) work normally — tap handling inside the surface won't trigger the outside-dismiss:

```kotlin
var choice by remember { mutableStateOf("Option A") }

PopOver(
    visible = visible,
    onDismissRequest = { visible = false },
    position = PopoverPositions.Bottom,
) {
    Column(verticalArrangement = Arrangement.spacedBy(KoreTheme.sizes.xs)) {
        listOf("Option A", "Option B").forEach { option ->
            SelectGroupItem(
                selected = choice == option,
                onClick = {
                    choice = option
                    visible = false
                },
            ) {
                Text(option)
            }
        }
    }
}
```

## Anatomy

- `PopOver` renders into a `Popup` with `focusable = true`, so outside taps and back/dismiss gestures route to `onDismissRequest`.
- The surface animates in with the theme's motion language: scale `0.85 → 1` with a medium-bouncy spring on enter (no-bouncy on exit), plus an alpha fade.
- It stays mounted while either the current state or the target state is visible, so the exit transition finishes before the content disappears.
- Defaults (`surface`/`onSurface`, `KoreTheme.shapes.sm`, `backGroundVariant` border) match the rest of the system surfaces — cards, menus and dialogs share one look.

## PopOver vs. Tooltip vs. Dialog

|  | Trigger | Interaction | Blocks screen |
|---|---|---|---|
| [Tooltip](tooltip.md) | hover / long-press | passive hint | No |
| **PopOver** | your state | full interactive content | No |
| `Dialog` | your state | modal decision | Yes |
