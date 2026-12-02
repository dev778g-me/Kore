package com.dev.kore.shared.components.actions

import androidx.compose.runtime.Composable
import com.dev.kore.components.linkButton.LinkText
import com.dev.kore.components.text.Text
import com.dev.kore.shared.components.DemoBlock
import com.dev.kore.shared.components.DemoPage
import com.dev.kore.themes.KoreTheme

@Composable
fun LinkButtonDemo() {
    DemoPage {
        DemoBlock(title = "Standalone link") {
            LinkText(
                link = "https://example.com/terms",
                linkText = "Terms of service",
            )
        }

        DemoBlock(title = "Inline in a paragraph") {
            LinkText(
                link = "https://example.com/terms",
                linkText = "Terms of service",
                prefix = "By continuing you agree to our ",
                suffix = ".",
            )
        }

        DemoBlock(title = "Link first") {
            LinkText(
                link = "https://example.com/reset",
                linkText = "Forgot your password?",
            )
        }

        DemoBlock(title = "Custom color and style") {
            LinkText(
                link = "https://example.com/resend",
                linkText = "resend it",
                prefix = "Didn't get the email? ",
                linkColor = KoreTheme.colorScheme.complementary,
                textStyle = KoreTheme.typography.body1,
            )
        }

        DemoBlock(title = "Body styles") {
            LinkText(
                link = "https://example.com/support",
                linkText = "support",
                prefix = "Contact ",
                suffix = " if the problem persists.",
                textStyle = KoreTheme.typography.body3,
            )
        }

        DemoBlock(title = "Note") {
            Text(
                text = "A link button is a clickable span inside a paragraph, not a standalone button.",
                textStyle = KoreTheme.typography.body3,
                color = KoreTheme.colorScheme.onBackGroundVariant,
            )
        }
    }
}
