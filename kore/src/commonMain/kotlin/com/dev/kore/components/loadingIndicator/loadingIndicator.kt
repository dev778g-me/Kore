package com.dev.kore.components.loadingIndicator

import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.FastOutLinearInEasing
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.VectorConverter
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateValue
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.progressSemantics
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.takeOrElse
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.dev.kore.motions.KoreEasing
import com.dev.kore.themes.KoreTheme


/**
 * A visual indicator that represents an ongoing task with an unspecified wait time .
 * uses a horizontal line to signal the user that the app is working.
 * @param modifier the [Modifier] applied to LinearLoadingIndicator.
 * @param thickness the thickness of the indicator [Dp]
 * @param cap the visual shape at the end of the progress line [StrokeCap].
 * @param colors the colors of the indicator [LoadingIndicatorColors]
 */
@Composable
fun LinearLoadingIndicator(
    modifier: Modifier = Modifier,
    contentDescription: String? = null,
    thickness: Dp = LoadingIndicatorDefaults.defaultLinearLoadingIndicatorStrokeWidth,
    cap: StrokeCap = LoadingIndicatorDefaults.defaultStrokeCap,
    colors: LoadingIndicatorColors = LoadingIndicatorDefaults.linearLoadingIndictorColors()
) {


    val transition = rememberInfiniteTransition()


    val startOffsetX by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1500,  easing = FastOutLinearInEasing)
        )
    )

    val endOffsetX by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1500, easing = LinearOutSlowInEasing)
        )
    )

    val ambientMotionEnabled = KoreTheme.motion.ambientMotionEnabled
    val effectiveStartOffsetX = if (ambientMotionEnabled) startOffsetX else 0.25f
    val effectiveEndOffsetX = if (ambientMotionEnabled) endOffsetX else 0.75f


    Canvas(
        modifier = modifier
            .progressSemantics()
            .semantics {
                if (contentDescription != null) {
                    this.contentDescription = contentDescription
                }
                stateDescription = contentDescription ?: "Loading"
            }
            .fillMaxWidth()
            .height(thickness)

    ){
        val strokeWidthPx = thickness.toPx()

        drawLine(
            cap =cap,
            strokeWidth = strokeWidthPx,
            color = colors.trackColor,
            start = Offset(x = 0f, y = size.height / 2),
            end = Offset(x = size.width  , y = size.height /2)
        )

        drawLine(
            cap = cap,
            strokeWidth = strokeWidthPx,
            color = colors.indicatorColor,
            start = Offset(x =  size.width * effectiveStartOffsetX, y = size.height / 2),
            end = Offset(x =  size.width * effectiveEndOffsetX , y = size.height /2)
        )


    }
}


/**
 * A visual indicator that represents an ongoing task with an unspecified wait time .
 * uses a circular indicator to signal the user that the app is working.
 * @param modifier the [Modifier] applied to LinearLoadingIndicator.
 * @param size the size of CircularLoadingIndicator [Dp]
 * @param cap the visual shape at the end of the progress line [StrokeCap].
 * @param thickness the thickness of the indicator [Dp]
 * @param colors the colors of the indicator [LoadingIndicatorColors]
 */
@Composable
fun CircularLoadingIndicator(
    modifier: Modifier = Modifier,
    contentDescription: String? = null,
    size : Dp = LoadingIndicatorDefaults.defaultCircularLoadingSize,
    cap: StrokeCap = LoadingIndicatorDefaults.defaultStrokeCap,
    thickness : Dp = LoadingIndicatorDefaults.defaultCircularLoadingIndicatorStrokeWidth,
    colors: LoadingIndicatorColors = LoadingIndicatorDefaults.circularLoadingIndicatorColors()
) {


    val transition = rememberInfiniteTransition()

    val rotation by transition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            repeatMode = RepeatMode.Restart,
            animation = tween(durationMillis = 2000, easing = KoreEasing.Linear)
        )
    )


    val sweepAngle by transition.animateFloat(
        initialValue = 30f,
        targetValue = 270f,
        animationSpec = infiniteRepeatable(
            repeatMode = RepeatMode.Reverse,
            animation = tween(1100, easing = CubicBezierEasing(0.4f, 0f, 0.2f, 1f)),
        )
    )

    val arcStart by transition.animateValue(
        initialValue = 0f ,
        targetValue = 360f,
        typeConverter = Float.VectorConverter,
        animationSpec = infiniteRepeatable(
            repeatMode = RepeatMode.Restart,
            animation = tween( durationMillis = 2000, easing = KoreEasing.Linear)
        )
    )

    val ambientMotionEnabled = KoreTheme.motion.ambientMotionEnabled
    val effectiveRotation = if (ambientMotionEnabled) rotation else 0f
    val effectiveSweepAngle = if (ambientMotionEnabled) sweepAngle else 270f
    val effectiveArcStart = if (ambientMotionEnabled) arcStart else 0f

    Canvas(
        modifier = modifier
            .progressSemantics()
            .semantics {
                if (contentDescription != null) {
                    this.contentDescription = contentDescription
                }
                stateDescription = contentDescription ?: "Loading"
            }
            .size(size)
            .padding(thickness / 2)
            .graphicsLayer {
                rotationZ = effectiveRotation
            }
    ) {
        val strokeWidthPx = thickness.toPx()

        drawArc(
            color = colors.trackColor,
            style = Stroke(width = strokeWidthPx, cap = cap),
            startAngle =  -90f,
            sweepAngle =  360f,
            useCenter = false
        )
        drawArc(
            color = colors.indicatorColor,
            style = Stroke(width = strokeWidthPx, cap = cap, ),
            startAngle =  effectiveArcStart -90f,
            sweepAngle = effectiveSweepAngle,
            useCenter = false
        )
    }

}







object LoadingIndicatorDefaults{


  // defaults values for circular loading indicator
   val defaultCircularLoadingSize = 48.dp

    val defaultStrokeCap : StrokeCap = StrokeCap.Round

    val defaultCircularLoadingIndicatorStrokeWidth = 6.dp



    @Composable
    fun circularLoadingIndicatorColors(
        trackColor: Color = KoreTheme.colorScheme.backGroundVariant,
        indicatorColor: Color = KoreTheme.colorScheme.primary,
    ) = LoadingIndicatorColors(
        trackColor = trackColor,
        indicatorColor = indicatorColor
    )


    // defaults vals for linear -> line loading indicator


    val defaultLinearLoadingIndicatorStrokeWidth = 6.dp

    @Composable
    fun linearLoadingIndictorColors(
        trackColor: Color = KoreTheme.colorScheme.backGroundVariant,
        indicatorColor: Color = KoreTheme.colorScheme.primary,
    ) = LoadingIndicatorColors(
        trackColor = trackColor,
        indicatorColor = indicatorColor
    )
}






















@Immutable
class LoadingIndicatorColors(
    val trackColor: Color,
    val indicatorColor: Color,
) {

    /**
     * Returns a copy of this [LoadingIndicatorColors] with the given values overridden.
     * Passing [Color.Unspecified] keeps the current value.
     */
    fun copy(
        trackColor: Color = this.trackColor,
        indicatorColor: Color = this.indicatorColor,
    ) = LoadingIndicatorColors(
        trackColor.takeOrElse { this.trackColor },
        indicatorColor.takeOrElse { this.indicatorColor },
    )

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is LoadingIndicatorColors) return false
        return trackColor == other.trackColor &&
            indicatorColor == other.indicatorColor
    }

    override fun hashCode(): Int {
        var result = trackColor.hashCode()
        result = 31 * result + indicatorColor.hashCode()
        return result
    }
}
