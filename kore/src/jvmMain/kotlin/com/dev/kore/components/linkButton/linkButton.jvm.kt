package com.dev.kore.components.linkButton

import java.awt.Desktop
import java.net.URI

actual fun openLink(url: String) {
    if (Desktop.isDesktopSupported()) {
        Desktop.getDesktop().browse(URI(url))
    }
}
