# Sizes

Sizes is Kore's spacing scale — six `Dp` tokens that drive padding, gaps and small dimensions across the whole design system. Components use these tokens internally, so when you change the scale, list rows, cards, sheets and menus all breathe in the same rhythm.

You can use sizes for:
- Spacing between items (`Arrangement.spacedBy(KoreTheme.sizes.sm)`).
- Internal padding of custom surfaces so they line up with system components.
- Small fixed dimensions (avatar fallbacks, icon paddings, skeleton line heights).

When not to use sizes:
- For corner radius — that is [`shapes`](shapes.md).
- For typography metrics — that lives in `KoreTheme.typography`.
- For values outside the scale (a specific `36.dp` button height) — pass the literal instead of forcing a token to fit.

## Basic Example

Read the current scale from the theme and use it for both padding and spacing:

```kotlin
Column(
    modifier = Modifier
        .fillMaxWidth()
        .clip(KoreTheme.shapes.md)
        .background(KoreTheme.colorScheme.surface)
        .padding(KoreTheme.sizes.md),
    verticalArrangement = Arrangement.spacedBy(KoreTheme.sizes.sm),
) {
    Text("Title", textStyle = KoreTheme.typography.title3)
    Text("Body text sits one spacing step below the title.", textStyle = KoreTheme.typography.body2)
}
```

Nested surfaces step down the scale so hierarchy stays visible:

```kotlin
Box(
    modifier = Modifier
        .padding(KoreTheme.sizes.lg)  // outer gutter
        .clip(KoreTheme.shapes.md)
        .background(KoreTheme.colorScheme.backGroundVariant)
        .padding(KoreTheme.sizes.md)  // inner padding
)
```

## Styling

### Parameters

`KoreTheme.sizes` is a `KoreSizes` instance with six steps:

| Parameter | Type | Default | Typical use |
|-----------|------|---------|-------------|
| `xl` | `Dp` | `34.dp` | Large gutters, floating offsets, hero spacing. |
| `lg` | `Dp` | `24.dp` | Screen-level padding, dialog gutters. |
| `md` | `Dp` | `16.dp` | Card and sheet internal padding. |
| `sm` | `Dp` | `12.dp` | Gap between rows, compact padding. |
| `xs` | `Dp` | `8.dp` | Gap between sibling text and icons. |
| `xxs` | `Dp` | `4.dp` | Tightest gap — skeleton line spacing, dot separators. |

```kotlin
KoreSizes(
    xl = 34.dp,
    lg = 24.dp,
    md = 16.dp,
    sm = 12.dp,
    xs = 8.dp,
    xxs = 4.dp,
)
```

### Reading the current sizes

```kotlin
val gutter = KoreTheme.sizes.lg
val gap = KoreTheme.sizes.xs
```

### Overriding the theme

Pass a custom `KoreSizes` to `KoreTheme`. Go up a step for a more spacious UI, down a step for dense data screens:

```kotlin
KoreTheme(
    sizes = KoreSizes(
        xl = 40.dp,
        lg = 28.dp,
        md = 18.dp,
        sm = 14.dp,
        xs = 10.dp,
        xxs = 5.dp,
    )
) {
    App()
}
```

### Spacing between items

The most common use is a spaced column or row. Because the token is a `Dp`, it composes with any `Arrangement`:

```kotlin
Row(
    modifier = Modifier.fillMaxWidth(),
    horizontalArrangement = Arrangement.spacedBy(KoreTheme.sizes.xs),
    verticalAlignment = Alignment.CenterVertically,
) {
    Avatar(content = { /* ... */ })
    Text("Row item", modifier = Modifier.weight(1f))
}
```
