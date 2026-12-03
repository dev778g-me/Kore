# Floating Action Button

A Floating Action Button is a prominent, elevated button that floats above the content and represents the primary action of a screen — compose a message, add an item, start a recording. Kore ships the classic square FAB and a **split** variant with a secondary section; both live on their own docs pages.

You can use FloatingActionButton for:
- The single most important action on a screen (Create, Add, Compose).
- Actions that should stay reachable while the user scrolls.
- Pairing with a secondary action via the [Split FAB](split-floating-action-button.md).

When not to use FloatingActionButton:
- For navigation between sibling destinations — use a `NavigationBar` or `TabRow`.
- When there are more than two actions — a FAB stack gets hard to reach and reads as clutter (use a menu or `ButtonGroup` instead).
- For destructive or irreversible actions — a floating, high-emphasis control invites mis-taps.

> For deeper reference check out [Mobbin](https://mobbin.com/glossary/floating-action-button) guide on FAB

## Basic Example

```kotlin
FloatingActionButton(
    onClick = { viewModel.compose() },
) {
    Icon(
        imageVector = PhIcons.Regular.Plus,
        contentDescription = "Compose",
        modifier = Modifier.size(20.dp),
    )
}
```

The FAB's colour animates when it becomes disabled, using the theme's motion tier (`KoreTheme.motion.effects.default()`), so state changes never pop.

## Styling

### Parameters

| Parameter | Type | Default | Description |
|-----------|------|---------|-------------|
| `onClick` | `() -> Unit` | — | **Required.** Called when the FAB is tapped. |
| `enabled` | `Boolean` | `true` | When `false`, the FAB uses the disabled colours and ignores taps. |
| `shape` | `Shape` | `KoreTheme.shapes.sm` | Clipping shape of the container. |
| `contentPaddingValues` | `PaddingValues` | `FloatingActionButtonDefaults.defaultPaddingValues` (`16.dp` horizontal, `12.dp` vertical) | Padding between the shape edge and the content. |
| `colors` | `FloatingActionButtonColors` | `FloatingActionButtonDefaults.defaultFloatingActionButtonColors()` | Container/content colours for enabled and disabled states. |
| `elevation` | `Dp` | `FloatingActionButtonDefaults.defaultFabElevation` (`8.dp`) | Shadow height. |
| `interactionSource` | `MutableInteractionSource?` | `null` | Pass your own to observe presses; one is remembered otherwise. |
| `content` | `@Composable RowScope.() -> Unit` | — | **Required.** The FAB's content — usually an `Icon`. |

### Colours

```kotlin
FloatingActionButton(
    onClick = { /* ... */ },
    colors = FloatingActionButtonDefaults.defaultFloatingActionButtonColors(
        containerColor = KoreTheme.colorScheme.complementary,
        contentColor = KoreTheme.colorScheme.onComplementary,
    ),
) {
    Icon(imageVector = PhIcons.Regular.Camera, contentDescription = "Take photo")
}
```

| State | Default |
|-------|---------|
| enabled container | `colorScheme.primary` |
| enabled content | `colorScheme.onPrimary` |
| disabled container | `colorScheme.disabled` |
| disabled content | `colorScheme.onDisabled` |

### Size and elevation

The FAB has a `56.dp` minimum height (`FloatingActionButtonDefaults.defaultMinFabHeight`). Override the radius and shadow for a softer or flatter look:

```kotlin
FloatingActionButton(
    onClick = { /* ... */ },
    shape = CircleShape,
    elevation = 4.dp,
    contentPaddingValues = PaddingValues(20.dp),
) {
    Icon(imageVector = PhIcons.Regular.Microphone, contentDescription = "Record")
}
```

### Disabled state

```kotlin
FloatingActionButton(
    onClick = { /* never called */ },
    enabled = hasPermission,
) {
    Icon(imageVector = PhIcons.Regular.Microphone, contentDescription = "Record")
}
```

## Anatomy

The container is `clip` → `clickable` → `background` → `padding`, then the content. Content colour and container colour are both provided to the content slot through `LocalContentColor`, so an `Icon` or `Text` inside the FAB picks up the right tint automatically — no need to pass a colour to the icon.
