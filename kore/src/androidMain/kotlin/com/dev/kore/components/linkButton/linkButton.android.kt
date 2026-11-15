package com.dev.kore.components.linkButton

import android.content.Context
import android.content.Intent
import android.net.Uri

object LinkOpener {
    var context: Context? = null
}

actual fun openLink(url: String) {
    val ctx = LinkOpener.context ?: return
    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url)).apply {
        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    }
    ctx.startActivity(intent)
}
