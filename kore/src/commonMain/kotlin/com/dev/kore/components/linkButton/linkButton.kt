package com.dev.kore.components.linkButton

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.LinkInteractionListener
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withLink
import androidx.compose.ui.text.withStyle
import com.dev.kore.components.text.Text
import com.dev.kore.themes.KoreTheme
import com.dev.kore.themes.LocalContentColor
import com.dev.kore.themes.LocalTextStyle

/**
 * A clickable link rendered as a standalone piece of text.
 *
 * The whole [linkText] is clickable and opens [link] when tapped.
 *
 * @param modifier the [Modifier] applied to the link.
 * @param linkColor the [Color] of the link text.
 * @param link the URL to open when the link is tapped.
 * @param linkText the text shown to the user.
 * @param textStyle the [TextStyle] applied to the link text.
 * @param onClick an optional callback invoked after the link is tapped.
 */
@Composable
fun LinkText(
    modifier: Modifier = Modifier,
    linkColor: Color = KoreTheme.colorScheme.primary,
    link: String = "",
    linkText: String,
    textStyle: TextStyle = KoreTheme.typography.label2,
    onClick: () -> Unit = {},
) {
    val annotated = buildAnnotatedString {
        withLink(
            LinkAnnotation.Clickable(
                tag = "URL",
                styles = null,
                linkInteractionListener = { openLink(link); onClick() },
            )
        ) {
            withStyle(SpanStyle(color = linkColor, textDecoration = TextDecoration.Underline)) {
                append(linkText)
            }
        }
    }

    CompositionLocalProvider(
        LocalContentColor provides KoreTheme.colorScheme.onBackGround,
        LocalTextStyle provides textStyle,
    ) {
        Text(
            text = annotated,
            modifier = modifier,
            textStyle = textStyle,
        )
    }
}

/**
 * A clickable link embedded in a paragraph, surrounded by optional
 * [prefix] and [suffix] text.
 *
 * Only the [linkText] portion is clickable and opens [link]; the surrounding
 * text is plain.
 *
 * @param modifier the [Modifier] applied to the link.
 * @param linkColor the [Color] of the link text.
 * @param link the URL to open when the link is tapped.
 * @param linkText the text shown for the link.
 * @param prefix optional text shown before the link.
 * @param suffix optional text shown after the link.
 * @param textStyle the [TextStyle] applied to the whole paragraph.
 * @param onClick an optional callback invoked after the link is tapped.
 */
@Composable
fun LinkText(
    modifier: Modifier = Modifier,
    linkColor: Color = KoreTheme.colorScheme.primary,
    link: String = "",
    linkText: String,
    prefix: String,
    suffix: String = "",
    textStyle: TextStyle = KoreTheme.typography.body2,
    onClick: () -> Unit = {},
) {
    val annotated = buildAnnotatedString {
        if (prefix.isNotEmpty()) append(prefix)
        withLink(
            LinkAnnotation.Clickable(
                tag = "URL",
                styles = null,
                linkInteractionListener = LinkInteractionListener { openLink(link); onClick() },
            )
        ) {
            withStyle(SpanStyle(color = linkColor, textDecoration = TextDecoration.Underline)) {
                append(linkText)
            }
        }
        if (suffix.isNotEmpty()) append(suffix)
    }

    CompositionLocalProvider(
        LocalContentColor provides KoreTheme.colorScheme.onBackGround,
        LocalTextStyle provides textStyle,
    ) {
        Text(
            text = annotated,
            modifier = modifier,
            textStyle = textStyle,
        )
    }
}

/**
 * function to opening link on every platform
 */
expect fun openLink(url: String)
