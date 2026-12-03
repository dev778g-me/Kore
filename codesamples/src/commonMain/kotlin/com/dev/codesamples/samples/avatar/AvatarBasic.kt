package com.dev.codesamples.samples.avatar

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import com.dev.kore.components.avatar.Avatar
import com.dev.kore.components.icon.Icon
import com.dev.kore.components.text.Text
import com.phosphor.icons.PhIcons
import com.phosphor.icons.regular.User

// <sample id="avatar-basic">
@Composable
fun AvatarBasicSample() {
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Avatar { Text("AL") }

        Avatar(
            containerColor = com.dev.kore.themes.KoreTheme.colorScheme.primaryContainer,
            contentColor = com.dev.kore.themes.KoreTheme.colorScheme.onPrimaryContainer,
        ) {
            Icon(imageVector = PhIcons.Regular.User, contentDescription = "User")
        }
    }
}
// <sample/>
