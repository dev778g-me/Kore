# Avatar

An Avatar represents a person, team or entity — a circle (or rounded square) containing an image, initials or an icon, with an optional badge overlay for presence, counts or status. Two overloads let you pass just content, or content plus a fallback when the image fails to load.

You can use Avatars for:
- Comment threads, chat lists, member rosters.
- Initials when you have a name but no photo.
- Status/presence indicators via the `badge` slot (online dot, notification count).
- Tappable profile chips (`onClick`).

When not to use Avatars:
- For team/product identity — use `Icon` or a logo composable.
- When the visual isn't person-shaped (a file, a location) — use a `Card`/`Icon` in a circle instead.

> For deeper reference check out [Mobbin](https://mobbin.com/glossary/avatar) guide on Avatar

## Basic Example

Initials are the common case — sizing, clipping and centring are all handled:

```kotlin
Avatar { Text("AL") }
```

Sizes follow a `Dp` parameter, so one avatar line can scale from compact rows to a profile header:

```kotlin
Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
    Avatar(avatarSize = 32.dp) { Text("K") }
    Avatar(avatarSize = 40.dp) { Text("Ko") }
    Avatar(avatarSize = 56.dp) { Text("Kor") }
    Avatar(avatarSize = 72.dp) { Text("Kore") }
}
```

## Styling

### Parameters (content overload)

| Parameter | Type | Default | Description |
|-----------|------|---------|-------------|
| `content` | `@Composable () -> Unit` | — | **Required.** What's drawn inside — initials, an `Icon`, or an `AsyncImage`. |
| `avatarSize` | `Dp` | `AvatarDefaults.defaultAvatarSize.dp` (`AvatarSize.Medium` = `48.dp`) | Diameter of the avatar. The `AvatarSize` enum maps `ExtraSmall 24`, `Small 32`, `Medium 48`, `Large 56`, `ExtraLarge 80`. |
| `shape` | `Shape` | `AvatarDefaults.defaultAvatarShape` (`CircleShape`) | Clip shape — square tokens work too: `KoreTheme.shapes.md`. |
| `contentAlignment` | `Alignment` | `AvatarDefaults.defaultContentAlignment` (`Center`) | How `content` is placed inside the avatar. |
| `badgeAlignment` | `Alignment` | `AvatarDefaults.defaultBadgeAlignment` (`BottomEnd`) | Where the `badge` slot anchors. |
| `contentDescription` | `String?` | `null` | Accessibility label. Set it for meaningful avatars; also enables `Role.Image`. |
| `containerColor` | `Color` | `colorScheme.surface` | Background behind the content. |
| `contentColor` | `Color` | `colorScheme.onBackGround` | Tint provided to the content. |
| `onClick` | `(() -> Unit)?` | `null` | When set, the avatar becomes tappable (tap feedback comes from the theme [indication](indication.md)). |
| `badge` | `@Composable BoxScope.() -> Unit?` | `null` | Overlay anchored to `badgeAlignment` — typically a `Badge`. |

### Parameters (fallback overload)

Adds:

| Parameter | Type | Default | Description |
|-----------|------|---------|-------------|
| `showFallback` | `Boolean` | `false` | Render `fallback` when there's no/failed image. |
| `fallback` | `@Composable BoxScope.() -> Unit?` | `null` | Usually the initials or a user icon — drawn inside the same shape. |

`showFallback = true` swaps `content` for `fallback` — you decide when to flip it (typically from your image loader's failure callback):

```kotlin
var imageFailed by remember { mutableStateOf(false) }

Avatar(
    avatarSize = 56.dp,
    showFallback = imageFailed,
    fallback = { Icon(PhIcons.Regular.User, contentDescription = null) },
    contentDescription = "Profile photo",
) {
    AsyncImage(
        model = user.photoUrl,
        contentDescription = null,
        onError = { imageFailed = true },
    )
}
```

### Colours and shapes

```kotlin
Avatar(
    containerColor = KoreTheme.colorScheme.primaryContainer,
    contentColor = KoreTheme.colorScheme.onPrimaryContainer,
) {
    Text("KO")
}
```

```kotlin
Avatar(shape = CircleShape) { Text("C") }
Avatar(shape = KoreTheme.shapes.md) { Text("md") }
Avatar(shape = KoreTheme.shapes.xs) { Text("xs") }
```

### Badge overlay

```kotlin
Avatar(
    avatarSize = 56.dp,
    badge = { PrimaryBadge(content = { Text("3") }) },
) {
    Text("AL")
}
```

### Tappable avatar

```kotlin
Avatar(
    onClick = { navigateToProfile(userId) },
    contentDescription = "Open profile",
) {
    AsyncImage(model = photoUrl, contentDescription = null)
}
```

## Anatomy

- The avatar is a fixed `Box(size(avatarSize))`: background layer (`matchParentSize` → `clip(shape)` → `containerColor`), content layer, then the badge layer anchored to `badgeAlignment`.
- `contentColor` is provided to the content slot, so an `Icon` or `Text` inside tints itself — no explicit colour needed.
- Accessibility: with `contentDescription` the avatar announces as `Role.Image`; with `onClick` the label announces as a button; with neither, semantics are cleared so decorative avatars don't pollute the tree.
