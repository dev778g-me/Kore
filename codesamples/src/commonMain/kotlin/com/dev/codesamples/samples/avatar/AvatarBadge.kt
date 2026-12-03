package com.dev.codesamples.samples.avatar

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import com.dev.kore.components.avatar.Avatar
import com.dev.kore.components.badge.PrimaryBadge
import com.dev.kore.components.icon.Icon
import com.dev.kore.components.text.Text
import com.phosphor.icons.PhIcons
import com.phosphor.icons.regular.User

// <sample id="avatar-badge">
@Composable
fun AvatarBadgeSample() {
    Row(
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Avatar(
            avatarSize = 56.dp,
            badge = { PrimaryBadge(content = { Text("3") }) },
        ) {
            Text("AL")
        }

        Avatar(
            avatarSize = 56.dp,
            badge = {
                PrimaryBadge(
                    content = { Icon(PhIcons.Regular.User, contentDescription = null) },
                    shape = androidx.compose.foundation.shape.CircleShape,
                )
            },
        ) {
            Icon(
                imageVector = PhIcons.Regular.User,
                contentDescription = "Profile",
            )
        }
    }
}
// <sample/>
