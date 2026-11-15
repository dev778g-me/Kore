package com.dev.kore.components.linkButton

import kotlin.browser.window

actual fun openLink(url: String) {
    window.open(url, "_blank")
}

