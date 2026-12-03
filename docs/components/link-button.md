# Link Text

`LinkText` renders a clickable link inside text — a short phrase styled in the theme's primary colour that opens a URL when tapped. It comes in two flavours: a standalone link, and a link embedded in a sentence with a prefix/suffix ("By signing up you agree to our **Terms**").

You can use LinkText for:
- Inline links inside legal/consent copy ("Read our Privacy Policy").
- Standalone call-to-action text where a full button would be too heavy.
- Footer links, help references, "learn more" affordances.

When not to use LinkText:
- For the main action on a screen — use a `PrimaryButton`/`GhostButton` instead; a link reads as secondary.
- For a large tappable area — pair with a button if the touch target must be bigger than the text itself.

## Basic Example

The whole `linkText` becomes the tap target and opens `link` (via the platform's `openLink` — an intent on Android, the browser elsewhere):

```kotlin
LinkText(
    link = "https://kore.dev",
    linkText = "Read the docs",
)
```

## Embedding a link in a sentence

The second overload wraps the link with surrounding text, so one line reads naturally as prose:

```kotlin
LinkText(
    prefix = "By signing up you agree to our ",
    link = "https://kore.dev/terms",
    linkText = "Terms of Service",
    suffix = ".",
)
```

## Styling

### Parameters

Standalone overload:

| Parameter | Type | Default | Description |
|-----------|------|---------|-------------|
| `linkText` | `String` | — | **Required.** The visible, clickable text. |
| `link` | `String` | `""` | The URL opened when the link is tapped. |
| `linkColor` | `Color` | `KoreTheme.colorScheme.primary` | Colour of the link text. |
| `textStyle` | `TextStyle` | `KoreTheme.typography.label2` | Style applied to the link text. |
| `onClick` | `() -> Unit` | `{}` | Optional callback invoked in addition to opening the link. |
| `modifier` | `Modifier` | `Modifier` | Applied to the text. |

Sentence overload adds:

| Parameter | Type | Default | Description |
|-----------|------|---------|-------------|
| `prefix` | `String` | — | **Required.** Text rendered before the link. |
| `suffix` | `String` | `""` | Text rendered after the link. |
| `textStyle` | `TextStyle` | `KoreTheme.typography.body2` | Defaults to body text, so the link sits inside prose. |

### Custom colour and style

```kotlin
LinkText(
    link = "https://kore.dev/pricing",
    linkText = "See pricing",
    linkColor = KoreTheme.colorScheme.complementary,
    textStyle = KoreTheme.typography.title3,
)
```

### Running an action alongside navigation

`onClick` fires after the link opens — useful for analytics or for also updating local state:

```kotlin
LinkText(
    link = "https://kore.dev/changelog",
    linkText = "What's new",
    onClick = { viewModel.track("changelog_clicked") },
)
```

## Notes

- The link is built with `LinkAnnotation.Clickable`, so TalkBack/VoiceOver announce it as a link with the URL as its annotation.
- `openLink` is an `expect` function: on Android it wraps the URL in an `ACTION_VIEW` intent; on other targets it opens the system browser.
- Styling (underline, colour) is applied only to the linked span — surrounding `prefix`/`suffix` text keeps the caller's text style.
