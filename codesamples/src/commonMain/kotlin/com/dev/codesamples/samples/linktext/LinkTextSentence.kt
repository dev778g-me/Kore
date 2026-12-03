package com.dev.codesamples.samples.linktext

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.dev.kore.components.linkButton.LinkText
import com.dev.kore.components.text.Text
import com.dev.kore.themes.KoreTheme

// <sample id="linktext-sentence">
@Composable
fun LinkTextSentenceSample() {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.padding(16.dp),
    ) {
        Text("Account creation", textStyle = KoreTheme.typography.title3)

        LinkText(
            prefix = "By signing up you agree to our ",
            link = "https://kore.dev/terms",
            linkText = "Terms of Service",
            suffix = ".",
        )
    }
}
// <sample/>
