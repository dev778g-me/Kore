# Snackbar

A Snackbar is a transient message that confirms an action or reports a problem — "Saved successfully", "Something went wrong · Retry". Kore's snackbar comes in four semantic types, can carry an action button and a close icon, auto-dismisses on a timer, and can be swiped away to dismiss.

You can use Snackbar for:
- Confirming a completed action ("Saved", "Deleted").
- Reversible errors with a quick fix ("Couldn't sync · Retry").
- Non-blocking announcements that shouldn't steal focus.

When not to use Snackbar:
- For form validation — put the message next to the field (see `Select`'s `error` state).
- For decisions the user must make — a `Dialog` or `PopOver` won't disappear on a timer.
- As a persistent status — anything that must outlive the timer belongs in the layout.

> For deeper reference check out [Mobbin](https://mobbin.com/glossary/snackbar) guide on Snackbar

## Basic Example

One `SnackHost` renders everything; state comes from a `SnackHostState`, and you show messages from a coroutine:

```kotlin
val hostState = remember { SnackHostState() }
val scope = rememberCoroutineScope()

Box(modifier = Modifier.fillMaxSize()) {
    PrimaryButton(
        onClick = {
            scope.launch {
                hostState.showSnackbar(
                    message = "Saved successfully",
                    type = SnackBarType.Success,
                )
            }
        },
    ) { Text("Save") }

    SnackHost(
        hostState = hostState,
        position = SnackPosition.Bottom,
        modifier = Modifier.align(Alignment.BottomCenter),
    )
}
```

## Styling

### Parameters (`SnackHost`)

| Parameter | Type | Default | Description |
|-----------|------|---------|-------------|
| `hostState` | `SnackHostState` | — | **Required.** Create with `remember { SnackHostState() }`; pass it to every `showSnackbar` call. |
| `position` | `SnackPosition` | `SnackPosition.Bottom` | `Top` or `Bottom` of the screen. |
| `paddingValues` | `PaddingValues` | `PaddingValues(horizontal = 16.dp)` | Insets around the snackbar area. |
| `enter` | `EnterTransition` | `SnackHostDefaults.enterTransition(position)` | Enter animation for the given position. |
| `exit` | `ExitTransition` | `SnackHostDefaults.exitTransition(position)` | Exit animation for the given position. |
| `snackBar` | `@Composable (SnackData) -> Unit` | `{ Snack(it, type = it.visuals.type) }` | Replace to render every snackbar in your own style. |
| `modifier` | `Modifier` | `Modifier` | Applied to the host. |

### Parameters (`SnackHostState.showSnackbar`)

| Parameter | Type | Default | Description |
|-----------|------|---------|-------------|
| `message` | `String` | — | **Required.** The announcement text. |
| `actionLabel` | `String?` | `null` | Shows an action button (e.g. `"Retry"`); tapping it runs the result's action. |
| `type` | `SnackBarType` | `SnackBarType.Normal` | `Normal`, `Success`, `Warning`, `Error` — picks the palette. |
| `leadingIcon` | `@Composable () -> Unit?` | `null` | Icon before the message (a bell for warnings, a check for success). |
| `withCloseIcon` | `Boolean` | `false` | Adds an explicit dismiss "x". |
| `duration` | `SnackDuration` | `SnackDuration.Short` | `Short`, `Long`, or `Indefinite` (until dismissed). |
| **returns** | `SnackResult` | — | Suspends until the snackbar is dismissed or its action is performed. |

### Types

```kotlin
scope.launch { hostState.showSnackbar("Saved successfully", type = SnackBarType.Success) }

scope.launch {
    hostState.showSnackbar(
        message = "Something went wrong",
        type = SnackBarType.Error,
        actionLabel = "Retry",
    )
}

scope.launch {
    hostState.showSnackbar(
        message = "Heads up",
        type = SnackBarType.Warning,
        leadingIcon = { Icon(PhIcons.Regular.Bell, contentDescription = null) },
        withCloseIcon = true,
    )
}
```

Each type sets `containerColor`, `contentColor` and `borderColor` through `SnackBarDefaults.containerColor(type)` — no manual colour wiring needed.

### Handling the result

`showSnackbar` returns when the snackbar goes away. `SnackResult` tells you *how*:

```kotlin
scope.launch {
    val result = hostState.showSnackbar(
        message = "Deleted 3 items",
        actionLabel = "Undo",
        duration = SnackDuration.Long,
    )
    when (result) {
        SnackResult.ActionPerformed -> repository.undo()
        SnackResult.Dismissed -> repository.commit()
    }
}
```

### Indefinite duration

```kotlin
scope.launch {
    hostState.showSnackbar(
        message = "Stays until dismissed",
        duration = SnackDuration.Indefinite,
        withCloseIcon = true,
    )
}
```

### Custom renderer

`snackBar` replaces the built-in surface for *every* message, keeping your state and timing logic intact:

```kotlin
SnackHost(
    hostState = hostState,
    snackBar = { data ->
        MyCustomToast(
            message = data.visuals.message,
            type = data.visuals.type,
            onAction = { data.performAction() },
            onDismiss = { data.dismiss() },
        )
    },
)
```

### Top position

```kotlin
SnackHost(
    hostState = hostState,
    position = SnackPosition.Top,
    paddingValues = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
)
```

## Anatomy

- **Auto-dismiss** runs in a `LaunchedEffect` on the current data, honouring `SnackDuration`, the presence of an action label, and the platform accessibility manager (extended timeouts when touch exploration is on).
- **Swipe to dismiss**: the host attaches a vertical `draggable` state — dragging the snackbar fires `dismiss()`.
- **State preservation**: `currentSnackbarData` clears immediately on dismissal, but the host keeps the *last* data so the exit transition has something to draw — no visual flicker on the way out.
- The default renderer (`Snack`) is a `Row`: leading icon → message (`weight(1f)`) → action button (`GhostButton`) → optional close icon, all clipped with a `2.dp` border and `liveRegion = Polite` semantics so screen readers announce it politely.
- Enter/exit transitions are position-aware (slide up from the bottom, down from the top) and follow the theme's motion.
