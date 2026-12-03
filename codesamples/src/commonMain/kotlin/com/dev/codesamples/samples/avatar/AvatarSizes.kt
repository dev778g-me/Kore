package com.dev.codesamples.samples.avatar

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import com.dev.kore.components.avatar.Avatar
import com.dev.kore.components.text.Text

// <sample id="avatar-sizes">
@Composable
fun AvatarSizesSample() {
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Avatar(avatarSize = 24.dp) { Text("K") }
        Avatar(avatarSize = 32.dp) { Text("Ko") }
        Avatar(avatarSize = 48.dp) { Text("Kor") }
        Avatar(avatarSize = 64.dp) { Text("Kore") }
    }
}
// <sample/>
