package com.dev.kore.components.linkButton

import platform.Foundation.NSURL
import platform.UIKit.UIApplication

actual fun openLink(url: String) {
    val nsUrl = NSURL.URLWithString(url) ?: return
    UIApplication.sharedApplication.openURL(nsUrl)
}
