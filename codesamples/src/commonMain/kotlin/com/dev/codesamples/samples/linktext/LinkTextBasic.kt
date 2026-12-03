package com.dev.codesamples.samples.linktext

import androidx.compose.runtime.Composable
import com.dev.kore.components.linkButton.LinkText

// <sample id="linktext-basic">
@Composable
fun LinkTextBasicSample() {
    LinkText(
        link = "https://kore.dev",
        linkText = "Read the docs",
    )
}
// <sample/>
