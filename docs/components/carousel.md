# Carousel

A Carousel horizontally (or vertically) pages through a set of items with snapping, optional peeking neighbours, and an autoplay mode. You manage the count and the content; Kore provides the paging state, the fling behaviour and the loop logic.

You can use Carousel for:
- Onboarding flows and hero image galleries.
- Shelves of cards that should page one-at-a-time ("Recommended for you").
- Auto-rotating banners that advance on a timer.

When not to use Carousel:
- For long lists — a `LazyColumn`/`LazyRow` is cheaper and supports variable heights.
- When all content must be visible at once — paging hides items by definition.
- For a single item — skip the pager entirely.

## Basic Example

Create the state with a `pageCount` lambda, then feed pages to the group:

```kotlin
val state = rememberCarouselState(initialPage = 0) { 3 }

CarouselGroup(
    state = state,
    verticalAlignment = Alignment.CenterVertically,
    horizontalAlignment = Alignment.CenterHorizontally,
) { page ->
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(160.dp),
    ) {
        Text("Page $page")
    }
}
```

## Autoplay

Turn on `autoPlay` and the group advances every `autoPLayDuration` milliseconds, skipping the timer while the user is dragging:

```kotlin
CarouselGroup(
    state = rememberCarouselState(initialPage = 0) { 3 },
    autoPlay = true,
    autoPLayDuration = 2000f, // ms between page advances
    verticalAlignment = Alignment.CenterVertically,
    horizontalAlignment = Alignment.CenterHorizontally,
) { page ->
    Box(
        modifier = Modifier.fillMaxWidth().height(160.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text("Page $page")
    }
}
```

- The loop wraps around (`currentPage + 1) % pageCount`).
- Pauses while `pagerState.isScrollInProgress` is true — your swipe always wins over the timer.
- Does nothing when there's one page or fewer.

## Styling

### Parameters (`CarouselGroup`)

| Parameter | Type | Default | Description |
|-----------|------|---------|-------------|
| `state` | `CarouselState` | — | **Required.** From `rememberCarouselState(initialPage, pageCount)`. |
| `carouselContentWidth` | `Dp` | `CarouselDefaults.defaultCarouselItemWidth` (`300.dp`) | Width of each item when `fillContainer = false`. |
| `autoPlay` | `Boolean` | `false` | Automatically advance pages on a timer. |
| `autoPLayDuration` | `Float` | `CarouselDefaults.defaultAutoPlayDuration` (`300f`) | Milliseconds between advances (note the capital `P` in the API name). |
| `fillContainer` | `Boolean` | `true` | Items fill the carousel's width; set `false` for fixed-width peeking cards. |
| `orientation` | `Orientation` | `Orientation.Horizontal` | `Vertical` pages top-to-bottom instead. |
| `verticalAlignment` | `Alignment.Vertical` | — | Cross-axis alignment of items (horizontal carousels). |
| `horizontalAlignment` | `Alignment.Horizontal` | — | Cross-axis alignment of items (vertical carousels). |
| `contentPaddingValues` | `PaddingValues` | `CarouselDefaults.defaultCarouselContentPaddingValues` (`8.dp`) | Padding around the whole pager area. |
| `carouselItemSpacing` | `Dp` | `CarouselDefaults.defaultCarouselItemSpacing` (`KoreTheme.sizes.sm`) | Gap between adjacent items. |
| `filingBehavior` | `TargetedFlingBehavior` | `PagerDefaults.flingBehavior(state.pagerState)` | Snap strength of the fling. |
| `carouselItems` | `@Composable PagerScope.(page: Int) -> Unit` | — | **Required.** Renders the content for each page index. |

### Parameters (`rememberCarouselState`)

| Parameter | Type | Default | Description |
|-----------|------|---------|-------------|
| `initialPage` | `Int` | — | **Required.** Page shown first. |
| `pageCount` | `() -> Int` | — | **Required.** Live page count — a lambda so it can change with data. |

State is saved/restored via `rememberSaveable`, so configuration changes keep the current page.

### Fixed-width peeking cards

Neighbours stay partially visible on both sides instead of one full-bleed page:

```kotlin
val state = rememberCarouselState(initialPage = 0) { 5 }

CarouselGroup(
    state = state,
    carouselContentWidth = 140.dp,
    fillContainer = false,
    verticalAlignment = Alignment.CenterVertically,
    horizontalAlignment = Alignment.CenterHorizontally,
) { page ->
    Card(modifier = Modifier.height(120.dp)) {
        Text("Card $page", modifier = Modifier.padding(8.dp))
    }
}
```

### Vertical orientation

```kotlin
CarouselGroup(
    state = rememberCarouselState(initialPage = 0) { 4 },
    orientation = Orientation.Vertical,
    verticalAlignment = Alignment.CenterVertically,
    horizontalAlignment = Alignment.CenterHorizontally,
) { page ->
    Card(modifier = Modifier.fillMaxWidth().height(200.dp)) { Text("Page $page") }
}
```

### With a page indicator

Pair the carousel with [`DotPageIndicator`](page-indicator.md), sharing the page index:

```kotlin
var page by remember { mutableStateOf(0) }
val state = rememberCarouselState(initialPage = 0) { 5 }

Column(horizontalAlignment = Alignment.CenterHorizontally) {
    CarouselGroup(state = state) { index -> /* ... */ }
    DotPageIndicator(
        selectedPage = page,
        pageSize = 5,
        onPageSelected = { page = it },
    )
}
```

## Anatomy

- `CarouselGroup` is built on an internal pager (`CarouselPagerState`) exposing Compose's `ScrollableState` — flings, drag and programmatic scrolls all go through it.
- The group dispatches to `HorizontalCarouselGroup` / `VerticalCarouselGroup` based on `orientation`.
- Autoplay runs in a `LaunchedEffect(autoPlay, pageCount)` keyed loop, calling `animateScrollToPage` on the pager's own coroutine scope, so it cancels cleanly when the composable leaves composition.
- Content colour and spacing follow the theme (`KoreTheme.sizes.sm` gap), so carousels stay aligned with the rest of your layout.
