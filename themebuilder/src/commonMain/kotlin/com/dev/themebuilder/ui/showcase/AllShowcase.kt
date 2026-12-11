package com.dev.themebuilder.ui.showcase

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun AllShowCase(
    modifier: Modifier = Modifier
){
    ShowCase(modifier = modifier.fillMaxSize()) {

        item {
            ColorsShowCase()
        }
        item { TypographyShowcase() }
        item {
            LoginUiShowcase()
        }

        item {
            FlightUIShowCase()
        }
        item {
            MusicUiShowcase()
        }
        item {
            RadioUiShowcase()
        }
        item {
            TodoUiShowcase()
        }
        item {
            MailUiShowcase()
        }
        item {
            SwitchShowCase()
        }
        item {
            AccordionShowcase()
        }

        item { LoadingUiShowcase() }

        item { FileUploadUiShowcase() }

    }
}