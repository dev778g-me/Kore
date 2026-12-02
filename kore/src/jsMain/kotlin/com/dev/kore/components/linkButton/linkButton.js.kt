package com.dev.kore.components.linkButton

import kotlinx.browser.window

actual fun openLink(url: String) {
    window.open(url, "_blank")
}

