package com.dev.kore.components.snackbar
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

internal val CloseIcon: ImageVector
    get() {
        if (_PhosphorX != null) return _PhosphorX!!

        _PhosphorX = ImageVector.Builder(
            name = "x",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 256f,
            viewportHeight = 256f
        ).apply {
            path(
                fill = SolidColor(Color.Black)
            ) {
                moveTo(208.49f, 191.51f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 17f)
                lineTo(128f, 145f)
                lineTo(64.49f, 208.49f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, -17f)
                lineTo(111f, 128f)
                lineTo(47.51f, 64.49f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, -17f)
                lineTo(128f, 111f)
                lineToRelative(63.51f, -63.52f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 17f)
                lineTo(145f, 128f)
                close()
            }
        }.build()

        return _PhosphorX!!
    }

private var _PhosphorX: ImageVector? = null