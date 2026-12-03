# Page Indicator

A Page Indicator is a row (or column) of dots showing how many pages exist and which one is currently active. It's the small "1 / 5" affordance under carousels, onboarding flows and image galleries — and in Kore it's tappable, so users can jump straight to a page.

You can use DotPageIndicator for:
- Companions to [Carousel](carousel.md) or any pager.
- Onboarding screens showing progress through steps.
- Making page position visible when peeking neighbours don't make it obvious.

When not to use PageIndicator:
- When the page count is large — dots become unreadable (show "2 of 12" text instead).
- For continuous/scrollable content without discrete pages — there's no page to point at.
- As a tab bar — use `TabRow`/`NavigationBar`.

## Basic Example

```kotlin
var page by remember { mutableStateOf(0) }

Column(horizontalAlignment = Alignment.CenterHorizontally) {
    // your pager updates `page`
    DotPageIndicator(
        selectedPage = page,
        pageSize = 5,
        onPageSelected = { page = it },
    )
}
```

`onPageSelected` makes each dot a jump target — omit it for a read-only indicator.

## Styling

### Parameters

| Parameter | Type | Default | Description |
|-----------|------|---------|-------------|
| `selectedPage` | `Int` | — | **Required.** Index of the active page (0-based). |
| `pageSize` | `Int` | — | **Required.** Total number of pages — determines how many dots render. |
| `orientation` | `Orientation` | `Orientation.Horizontal` | Stack dots vertically with `Orientation.Vertical`. |
| `indicatorShape` | `Shape` | `PageIndicatorDefaults.defaultPageIndicatorShape` | Shape of each dot — stretch it into a pill to highlight the selected page. |
| `indicatorSize` | `Dp` | `PageIndicatorDefaults.defaultPageIndicatorSize` | Diameter of a dot. |
| `spacing` | `Dp` | `4.dp` | Gap between dots. |
| `selectedIndicatorColor` | `Color` | `KoreTheme.colorScheme.primary` | Colour of the active dot. |
| `unSelectedIndicatorColor` | `Color` | `KoreTheme.colorScheme.backGroundVariant` | Colour of the inactive dots. |
| `onPageSelected` | `((Int) -> Unit)?` | `null` | When set, tapping a dot reports its index. |
| `modifier` | `Modifier` | `Modifier` | Applied to the indicator. |

### Sizes

```kotlin
DotPageIndicator(selectedPage = 1, pageSize = 4, indicatorSize = 6.dp, spacing = 4.dp)
DotPageIndicator(selectedPage = 1, pageSize = 4, indicatorSize = 10.dp, spacing = 6.dp)
```

The shape adapts to the size — bigger dots read as a stronger "you are here".

### Vertical orientation

```kotlin
DotPageIndicator(
    selectedPage = verticalPage,
    pageSize = 4,
    orientation = Orientation.Vertical,
    onPageSelected = { verticalPage = it },
)
```

Use this alongside a vertical pager, typically anchored to the side edge.

### Custom colours

```kotlin
DotPageIndicator(
    selectedPage = page,
    pageSize = 5,
    selectedIndicatorColor = KoreTheme.colorScheme.complementary,
    unSelectedIndicatorColor = KoreTheme.colorScheme.disabled,
)
```

### Read-only (no taps)

```kotlin
DotPageIndicator(selectedPage = page, pageSize = 5)
```

Without `onPageSelected`, the dots are purely visual.

## Pairing with a carousel

```kotlin
var page by remember { mutableStateOf(0) }
val state = rememberCarouselState(initialPage = 0) { 5 }

Column(horizontalAlignment = Alignment.CenterHorizontally) {
    CarouselGroup(
        state = state,
        modifier = Modifier.fillMaxWidth(),
    ) { index ->
        Box(
            modifier = Modifier.fillMaxWidth().height(160.dp),
            contentAlignment = Alignment.Center,
        ) {
            Text("Page $index")
        }
    }

    Spacer(modifier = Modifier.height(KoreTheme.sizes.sm))

    DotPageIndicator(
        selectedPage = page,
        pageSize = 5,
        onPageSelected = { page = it },
    )
}
```

## Anatomy

- `DotPageIndicator` dispatches to an internal horizontal or vertical renderer based on `orientation` — the parameters are identical for both.
- Each dot is a fixed-size, shape-clipped surface; the active one takes `selectedIndicatorColor`, the rest take `unSelectedIndicatorColor`.
- Dots are spaced with the `spacing` parameter rather than theme sizes, so you can tune density independently of the global scale.
