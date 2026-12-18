package com.dev.kore.components.snackbar

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.draggable
import androidx.compose.foundation.gestures.rememberDraggableState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.platform.AccessibilityManager
import androidx.compose.ui.platform.LocalAccessibilityManager
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.dev.kore.components.buttons.GhostButton
import com.dev.kore.components.buttons.GhostIconButton
import com.dev.kore.components.icon.Icon
import com.dev.kore.components.text.Text
import com.dev.kore.themes.KoreTheme
import com.dev.kore.themes.LocalContentColor
import com.dev.kore.themes.LocalTextStyle
import kotlinx.coroutines.CancellableContinuation
import kotlinx.coroutines.delay
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlin.coroutines.resume
import kotlin.time.Duration.Companion.milliseconds


/*
so there will be snackbar data like m3 but i want to give the user full ownership
like kinda he can customize the whole snackbar without creating own snackbar host from scratch


also there will be option in scaffold snackbar pos -> top or bottom
bottom is preferred but


my custom one would have\

1.leading icon,
2.message,
3.trailing action
4.dismiss


 */


/**
 * State holder for a [SnackHost]. Drives which snackbar is currently shown and
 * exposes [showSnackbar] to enqueue one. Only one snackbar is shown at a time;
 * concurrent calls wait their turn (FIFO).
 */
@Stable
class SnackHostState {

    // only one snackbar is shown at a time, others wait in the queue (mutex is fair / FIFO)
    private val mutex = Mutex()


    /**
     * The snackbar currently being shown, null if nothing is showing.
     * Your host composable should observe this.
     */
    var currentSnackbarData by mutableStateOf<SnackData?>(null)
        private set


    /**
     * Convenience overload. Builds the visuals for you and forwards to
     * [showSnackbar] (visuals version).
     *
     * @param duration how long the snackbar stays. Auto dismiss is done by [SnackHost],
     * so it also respects the accessibility timeout.
     */
    suspend fun showSnackbar(
        message: String,
        actionLabel: String? = null,
        type: SnackBarType = SnackBarType.Normal,
        leadingIcon:(@Composable () -> Unit)? = null,
        withCloseIcon: Boolean = false,
        duration: SnackDuration = SnackDuration.Short,
    ): SnackResult {
        return showSnackbar(
            SnackVisualsImpl(
                message = message,
                actionLabel = actionLabel,
                type = type,
                leadingIcon = leadingIcon,
                withCloseIcon = withCloseIcon,
                duration = duration,
            )
        )
    }


    /**
     * Shows the snackbar and suspends until it is dismissed or its action is performed.
     * If another snackbar is already showing this call waits for its turn.
     */
    suspend fun showSnackbar(visuals: SnackVisuals): SnackResult {
        return mutex.withLock {
            try {
                awaitResult(visuals)
            } finally {
                // runs on result AND coroutine cancellation
                currentSnackbarData = null
            }
        }
    }


    private suspend fun awaitResult(visuals: SnackVisuals): SnackResult =
        suspendCancellableCoroutine { continuation ->
            currentSnackbarData = SnackDataImpl(visuals, continuation)
        }


    private class SnackDataImpl(
        override val visuals: SnackVisuals,
        private val continuation: CancellableContinuation<SnackResult>
    ) : SnackData {

        override fun performAction() {
            if (continuation.isActive) continuation.resume(SnackResult.ActionPerformed)
        }

        override fun dismiss() {
            if (continuation.isActive) continuation.resume(SnackResult.Dismissed)
        }
    }


    private class SnackVisualsImpl(
        override val message: String,
        override val actionLabel: String?,
        override val leadingIcon: (@Composable () -> Unit)?,
        override val withCloseIcon: Boolean,
        override val type: SnackBarType,
        override val duration: SnackDuration,
    ) : SnackVisuals {}
}

/**
 * How long a snackbar stays on screen before auto-dismissing.
 */
enum class SnackDuration {
    /** Show the Snackbar for a short period of time */
    Short,

    /** Show the Snackbar for a long period of time */
    Long,

    /** Show the Snackbar indefinitely until explicitly dismissed or action is clicked */
    Indefinite
}

/**
 * Visual description of a snackbar: message, action label, type, leading icon,
 * close icon flag and duration.
 */
interface SnackVisuals {
    val message: String
    val actionLabel : String ?

    val type : SnackBarType
        get() = SnackBarType.Normal
    val leadingIcon : (@Composable () -> Unit) ?
    val withCloseIcon : Boolean
    val duration : SnackDuration
}

/**
 * Data of a snackbar currently being shown, exposing its [visuals] and the
 * callbacks to perform its action or dismiss it.
 */
@Stable
interface SnackData{

    // the snackbar visuals (UI)
    val visuals : SnackVisuals


    /**
     * function called when the snackbar action has been performed .
     */
    fun performAction()

    /**
     * function called when snackbar is dismissed
     */
    fun dismiss()
}


/**
 * Result of showing a snackbar: whether it was dismissed or its action performed.
 */
enum class SnackResult{
    Dismissed,
    ActionPerformed,
}


/**
 * Where the snackbar sits. The actual placement (alignment) is done by your scaffold,
 * the host only uses it to pick the default slide direction of the transitions.
 */
enum class SnackPosition { Top, Bottom }


object SnackHostDefaults {

    /** Default enter: fade + slide in from the screen edge the snackbar sits on. */
    @Composable
    fun enterTransition(position: SnackPosition = SnackPosition.Bottom): EnterTransition =
        fadeIn(animationSpec = KoreTheme.motion.effects.standard.spec()) + slideInVertically(
            animationSpec = KoreTheme.motion.spatial.gentle.settled().spec(),
            initialOffsetY = { fullHeight ->
                if (position == SnackPosition.Bottom) fullHeight else -fullHeight
            }
        )

    /** Default exit: fade + slide back out to the screen edge the snackbar sits on. */
    @Composable
    fun exitTransition(position: SnackPosition = SnackPosition.Bottom): ExitTransition =
        fadeOut(animationSpec = KoreTheme.motion.effects.quick.scaled(KoreTheme.motion.exitSpeedMultiplier).spec()) + slideOutVertically(
            animationSpec = KoreTheme.motion.spatial.standard.scaled(KoreTheme.motion.exitSpeedMultiplier).settled().spec(),
            targetOffsetY = { fullHeight ->
                if (position == SnackPosition.Bottom) fullHeight else -fullHeight
            }
        )
}


/**
 * Host composable that observes [hostState] and renders the current snackbar
 * with enter/exit transitions. Place it in your scaffold's snackbar slot or in
 * an overlay. Auto-dismisses after the duration (respecting accessibility).
 *
 * @param hostState the state driving which snackbar is shown.
 * @param modifier modifier applied to the host.
 * @param position where the snackbar sits, used for the default slide direction.
 * @param paddingValues outer padding around the snackbar.
 * @param enter transition played when a snackbar appears.
 * @param exit transition played when a snackbar goes away.
 * @param snackBar default UI rendered for the current [SnackData].
 */
@Composable
fun SnackHost(
    hostState: SnackHostState,
    modifier: Modifier = Modifier,
    position: SnackPosition = SnackPosition.Bottom,
    paddingValues: PaddingValues = PaddingValues(horizontal = 16.dp),
    enter: EnterTransition = SnackHostDefaults.enterTransition(position),
    exit: ExitTransition = SnackHostDefaults.exitTransition(position),
    snackBar :@Composable (SnackData) -> Unit = { Snack(it, type = it.visuals.type) }
){
    val currentSnackBarData = hostState.currentSnackbarData
    val accessibilityManager = LocalAccessibilityManager.current

    // auto dismiss
    LaunchedEffect(currentSnackBarData) {
        if (currentSnackBarData != null) {
            val duration = currentSnackBarData.visuals.duration
            if (duration != SnackDuration.Indefinite) {
                delay(
                    duration.toMillis(
                        currentSnackBarData.visuals.actionLabel != null,
                        accessibilityManager
                    ).milliseconds
                )
                currentSnackBarData.dismiss()
            }
        }
    }

    // currentSnackbarData becomes null the moment the snackbar is dismissed, so we keep the
    // last one around, otherwise there would be nothing to draw while the exit transition runs
    var lastSnackData by remember { mutableStateOf<SnackData?>(null) }
    LaunchedEffect(currentSnackBarData) {
        if (currentSnackBarData != null) lastSnackData = currentSnackBarData
    }
    val shownData = currentSnackBarData ?: lastSnackData

    val drag = rememberDraggableState(onDelta = {hostState.currentSnackbarData?.dismiss()})
    AnimatedVisibility(
        visible = currentSnackBarData != null,
        modifier = modifier
            .draggable(state = drag, orientation = Orientation.Vertical)
            .padding(paddingValues),
        enter = enter,
        exit = exit
    ) {
        shownData?.let { data ->
            snackBar(data)
        }
    }
}



internal fun SnackDuration.toMillis(
    hasAction: Boolean,
    accessibilityManager: AccessibilityManager?
): Long {
    val original =
        when (this) {
            SnackDuration.Indefinite -> Long.MAX_VALUE
            SnackDuration.Long -> 10000L
            SnackDuration.Short -> 4000L
        }
    if (accessibilityManager == null || this == SnackDuration.Indefinite) {
        return original
    }
    return accessibilityManager.calculateRecommendedTimeoutMillis(
        original,
        containsIcons = true,
        containsText = true,
        containsControls = hasAction
    )
}





/**
 * The default snackbar UI. Renders the message, an optional leading icon, an
 * optional action button and an optional close button, styled by [type].
 *
 * @param snackData the data of the snackbar being shown.
 * @param modifier modifier applied to the snackbar container.
 * @param type visual type (Normal, Warning, Error, Success) driving the colors.
 * @param shape shape of the snackbar container.
 * @param containerColor background color of the container.
 * @param contentColor color of the message and icons.
 * @param borderColor color of the border.
 * @param contentPaddingValues inner padding of the content.
 */
@Composable
fun Snack(
    snackData: SnackData,
    modifier: Modifier = Modifier,
    type: SnackBarType,
    shape: Shape = SnackBarDefaults.defaultShape,
    containerColor: Color = SnackBarDefaults.containerColor(type),
    contentColor : Color = SnackBarDefaults.contentColor(type),
    borderColor : Color = SnackBarDefaults.borderColor(type),
    contentPaddingValues: PaddingValues = PaddingValues(horizontal = 12.dp, vertical = 8.dp)
){



    CompositionLocalProvider(
        LocalContentColor provides contentColor,
        LocalTextStyle provides KoreTheme.typography.body1
    ){
        Row(
            modifier = modifier
                .widthIn(max = 600.dp)
                .fillMaxWidth()
                .defaultMinSize(minHeight = SnackBarDefaults.defaultMinHeight)
                .clip(shape).background(color = containerColor, shape = shape)
                .border(width = 2.dp, color = borderColor, shape = shape)
                .padding(contentPaddingValues)
                .semantics { liveRegion = LiveRegionMode.Polite },
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)        ) {
            Row(
                modifier = Modifier.weight(1f,),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                snackData.visuals.leadingIcon?.let {
                    it()
                }

                Text(text = snackData.visuals.message,modifier = Modifier.weight(1f, fill = false))
            }
            Row(horizontalArrangement = Arrangement.spacedBy(4.dp), verticalAlignment = Alignment.CenterVertically){
                snackData.visuals.actionLabel?.let {
                    GhostButton(
                        onClick = { snackData.performAction() }
                    ){
                        Text(it, color = contentColor )
                    }
                }

                if (snackData.visuals.withCloseIcon) {
                    GhostIconButton(
                        onClick = { snackData.dismiss() }
                    ) {
                        Icon(imageVector = CloseIcon, tint = contentColor, contentDescription = "Close/Dismiss Snackbar")

                    }
                }


            }
        }
    }


}



/**
 * Visual type of a snackbar, driving its colors.
 */
enum class SnackBarType{Normal,Warning,Error,Success}

/**
 * Default values (shape, colors, min height) for [Snack].
 */
object SnackBarDefaults{
    val defaultShape : Shape
        @Composable get() = KoreTheme.shapes.sm


    val defaultMinHeight : Dp = 64.dp



    val defaultContainerColor : Color
        @Composable get() = KoreTheme.colorScheme.surface

    val defaultContentColor : Color
        @Composable get() = KoreTheme.colorScheme.onBackGround


    @Composable
    fun containerColor(type: SnackBarType) : Color{
        return when(type){
            SnackBarType.Normal -> KoreTheme.colorScheme.surface
            SnackBarType.Warning -> KoreTheme.colorScheme.complementaryContainer.copy(alpha = 0.85f)
            SnackBarType.Error -> KoreTheme.colorScheme.error.copy(alpha = 0.85f)
            SnackBarType.Success -> KoreTheme.colorScheme.success.copy(alpha = 0.85f)
        }
    }

    @Composable
    fun borderColor(type: SnackBarType ) : Color {
        return when(type){
            SnackBarType.Normal -> KoreTheme.colorScheme.backGroundVariant
            SnackBarType.Warning -> KoreTheme.colorScheme.complementary
            SnackBarType.Error -> KoreTheme.colorScheme.error
            SnackBarType.Success -> KoreTheme.colorScheme.success
        }
    }

    @Composable
    fun contentColor(type: SnackBarType ) : Color {
        return when(type){
            SnackBarType.Normal -> KoreTheme.colorScheme.onBackGround
            SnackBarType.Warning -> KoreTheme.colorScheme.onComplementaryContainer
            SnackBarType.Error -> KoreTheme.colorScheme.onError
            SnackBarType.Success -> KoreTheme.colorScheme.onSuccess
        }
    }
}