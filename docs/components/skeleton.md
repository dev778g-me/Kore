# Skeleton

Skeletons are shimmering placeholder shapes shown while content loads. Instead of a bare spinner, a screen composed of `SkeletonBox`, `SkeletonText`, `SkeletonCircle` and `SkeletonCard` mirrors the layout the content will occupy, so nothing jumps when the real data arrives.

You can use Skeletons for:
- List/feed rows while the first page loads.
- Profile headers (avatar + name + stats) while fetching.
- Replacing a blocking spinner on first paint with a shape that previews the layout.

When not to use Skeletons:
- For short, near-instant waits — a simple progress indicator is less distracting.
- For actions the user initiated (submit, refresh) — use a progress indicator so the feedback is tied to the action.
- For indefinite background sync — skeletons imply "content is coming", so a stale skeleton becomes a lie.

## Basic Example

Swap skeleton → content once loading finishes:

```kotlin
var loading by remember { mutableStateOf(true) }

if (loading) {
    SkeletonCard(lines = 3)
} else {
    Card { /* real content */ }
}
```

A custom layout — avatar, two lines of text, a button — built entirely from skeletons:

```kotlin
Row(
    modifier = Modifier.fillMaxWidth(),
    horizontalArrangement = Arrangement.spacedBy(KoreTheme.sizes.sm),
    verticalAlignment = Alignment.CenterVertically,
) {
    SkeletonCircle(size = 48.dp)
    Column(verticalArrangement = Arrangement.spacedBy(KoreTheme.sizes.xxs)) {
        SkeletonBox(
            modifier = Modifier.width(140.dp).height(14.dp),
            shape = KoreTheme.shapes.xs,
        )
        SkeletonText(lines = 2, lineHeight = 12.dp)
    }
}
```

## Parameters

### `SkeletonBox`

The primitive everything else is built on — a plain rounded placeholder.

| Parameter | Type | Default | Description |
|-----------|------|---------|-------------|
| `modifier` | `Modifier` | `Modifier` | Size it here (`fillMaxWidth()`, `width(...)`, `height(...)`). |
| `shape` | `Shape` | `KoreTheme.shapes.md` | Corner radius of the shimmering block. |
| `content` | `(@Composable () -> Unit)?` | `null` | Optional overlay drawn on top of the placeholder. |

### `SkeletonText`

A stack of text-sized lines; the last line is shorter so it reads as prose.

| Parameter | Type | Default | Description |
|-----------|------|---------|-------------|
| `modifier` | `Modifier` | `Modifier` | Applied to the whole stack. |
| `lines` | `Int` | `1` | Number of placeholder lines. |
| `lineHeight` | `Dp` | `14.dp` | Height of each line. |
| `shape` | `Shape` | `KoreTheme.shapes.xs` | Radius of each line. |
| `lastLineWidth` | `Float` | `0.6f` | Width fraction of the final line (only when `lines > 1`). |

### `SkeletonCircle`

| Parameter | Type | Default | Description |
|-----------|------|---------|-------------|
| `modifier` | `Modifier` | `Modifier` | Applied to the circle. |
| `size` | `Dp` | `40.dp` | Diameter. |
| `shape` | `Shape` | `CircleShape` | Override to make it non-circular. |

### `SkeletonCard`

A ready-made card skeleton: optional avatar + header lines, body lines, optional button.

| Parameter | Type | Default | Description |
|-----------|------|---------|-------------|
| `modifier` | `Modifier` | `Modifier` | Applied to the card container. |
| `showAvatar` | `Boolean` | `true` | Renders a `SkeletonCircle(48.dp)` beside the header text. |
| `lines` | `Int` | `3` | Number of body text lines. |
| `showButton` | `Boolean` | `true` | Renders a `SkeletonBox` button placeholder (40% width, 36.dp tall) at the bottom. |

## Styling

### Matching your real layout

Skeletons look best when they occupy exactly what the content will:

```kotlin
Column(verticalArrangement = Arrangement.spacedBy(KoreTheme.sizes.md)) {
    repeat(5) {
        SkeletonCard(lines = 2, showAvatar = it % 2 == 0, showButton = false)
    }
}
```

### Card without a button

```kotlin
SkeletonCard(
    modifier = Modifier.fillMaxWidth(),
    showAvatar = false,
    lines = 4,
    showButton = false,
)
```

### Isolated shimmer on any composable

`SkeletonBox` is just a container whose modifier runs `Modifier.shimmer(...)` — see [Shimmer](shimmer.md) if you want the sweep effect on your own composable instead of a skeleton shape.

## Anatomy

Every skeleton ultimately delegates to `SkeletonBox`, which applies `Modifier.shimmer(shape)`:

- Sizes and gaps come from the theme (`KoreTheme.sizes.xxs` for text line spacing, `KoreTheme.sizes.sm`/`md` for card padding), so skeletons stay aligned with the loaded content around them.
- Radii come from `KoreTheme.shapes` (`xs` for lines, `md` for blocks/cards), matching the real surfaces they stand in for.
- Because the shimmer is a draw modifier, it clips to the skeleton's shape — a `SkeletonCircle` shimmers inside its circle.
