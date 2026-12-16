package com.dev.themebuilder.ui.view.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.animateIntAsState
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.AbsoluteRoundedCornerShape
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.CornerBasedShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dev.kore.components.appbar.Appbar
import com.dev.kore.components.buttons.GhostIconButton
import com.dev.kore.components.buttons.PrimaryIconButton
import com.dev.kore.components.buttons.SecondaryButton
import com.dev.kore.components.card.Card
import com.dev.kore.components.chip.FilterChip
import com.dev.kore.components.icon.Icon
import com.dev.kore.components.listtile.ListTile
import com.dev.kore.components.listtile.ListTileDefaults
import com.dev.kore.components.navigationBar.NavigationBar
import com.dev.kore.components.navigationBar.NavigationBarItem
import com.dev.kore.components.progress.CircularProgressIndicator
import com.dev.kore.components.progress.LinearProgressIndicator
import com.dev.kore.components.progress.ProgressIndicatorDefaults
import com.dev.kore.components.scaffold.Scaffold
import com.dev.kore.components.separators.HorizontalSeparator
import com.dev.kore.components.text.Text
import com.dev.kore.components.tooltip.Tooltip
import com.dev.kore.components.tooltip.TooltipPositions
import com.dev.kore.components.tooltip.rememberTooltipState
import com.dev.kore.motions.MotionPreset
import com.dev.kore.themes.KoreTheme
import com.dev.kore.themes.shapes.AbsoluteSmoothCornerShape
import com.dev.kore.themes.colors.TailwindColors
import com.dev.kore.utilities.extensions.bold
import com.phosphor.icons.PhIcons
import com.phosphor.icons.filled.ChartLineUpFill
import com.phosphor.icons.filled.CompassFill
import com.phosphor.icons.filled.CookingPotFill
import com.phosphor.icons.filled.HeartFill
import com.phosphor.icons.filled.SunFill
import com.phosphor.icons.regular.CaretLeft
import com.phosphor.icons.regular.CaretRight
import com.phosphor.icons.regular.DotsThree
import com.phosphor.icons.regular.PencilLine
import com.phosphor.icons.regular.Plus
import com.phosphor.icons.regular.UserCircle
import com.phosphor.icons.regular.CaretDown
import com.phosphor.icons.regular.Heart
import com.phosphor.icons.regular.MagnifyingGlass
import com.phosphor.icons.regular.MapPin
import com.phosphor.icons.regular.Star
import com.phosphor.icons.thin.ChartLineThin
import com.phosphor.icons.thin.CompassThin
import com.phosphor.icons.thin.CookingPotThin
import com.phosphor.icons.thin.SunThin
import kotlinx.coroutines.delay
import kotlin.math.roundToInt

private const val PhoneAspectRatio = 9f / 20f

@Composable
fun PhoneScreen(
    modifier: Modifier = Modifier,
) {
    BoxWithConstraints(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter,
    ) {
        val phoneWidth = if (maxHeight == Dp.Infinity) {
            maxWidth
        } else {
            minOf(maxWidth, maxHeight * PhoneAspectRatio)
        }

        Box(
            modifier = Modifier
                .width(phoneWidth)
                .aspectRatio(PhoneAspectRatio)
                .clip(KoreTheme.shapes.xl)
                .background(KoreTheme.colorScheme.backGroundVariant)
                .padding(KoreTheme.sizes.xs),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .clip(KoreTheme.shapes.lg)
                    .background(KoreTheme.colorScheme.background),
            ) {
                PhoneUI(
                    modifier = Modifier.fillMaxSize(),
                    compact = phoneWidth < 260.dp,
                )

                Box(
                    modifier = Modifier
                        .align(Alignment.TopCenter)
                        .padding(top = 4.dp)
                        .width(phoneWidth * 0.22f)
                        .height(4.dp)
                        .clip(CircleShape)
                        .background(KoreTheme.colorScheme.onBackGround.copy(alpha = 0.85f)),
                )
            }
        }
    }
}

@Composable
fun PhoneUI(
    modifier: Modifier = Modifier,
    compact: Boolean = false,
) {
    var selectedIndex by remember { mutableStateOf(0) }
    var dayIndex by remember { mutableIntStateOf(5) }
    val dayData = phoneDayData(dayIndex)
    val breakfastFoods = remember(dayIndex) {
        mutableStateListOf(*dayData.breakfastFoods.toTypedArray())
    }
    val lunchFoods = remember(dayIndex) {
        mutableStateListOf(*dayData.lunchFoods.toTypedArray())
    }
    val dinnerFoods = remember(dayIndex) {
        mutableStateListOf(*dayData.dinnerFoods.toTypedArray())
    }
    var breakfastEaten by remember(dayIndex) { mutableIntStateOf(dayData.breakfastEaten) }
    var lunchEaten by remember(dayIndex) { mutableIntStateOf(dayData.lunchEaten) }
    var dinnerEaten by remember(dayIndex) { mutableIntStateOf(dayData.dinnerEaten) }
    val bottomNavItems = listOf(
        BottomNav(
            label = "Today",
            unSelectedIcon = PhIcons.Thin.SunThin,
            selectedIcon = PhIcons.Filled.SunFill,
        ),
        BottomNav(
            label = "Progress",
            unSelectedIcon = PhIcons.Thin.ChartLineThin,
            selectedIcon = PhIcons.Filled.ChartLineUpFill,
        ),
        BottomNav(
            label = "Recipes",
            unSelectedIcon = PhIcons.Thin.CookingPotThin,
            selectedIcon = PhIcons.Filled.CookingPotFill,
        ),
        BottomNav(
            label = "Discover",
            unSelectedIcon = PhIcons.Thin.CompassThin,
            selectedIcon = PhIcons.Filled.CompassFill,
        ),
    )

    Scaffold(
        modifier = modifier,
        appBar = {
            Appbar(
                modifier = Modifier.padding(top = 4.dp),
                elevation = 0.dp,
                minimumAppBarHeight = 56.dp,
                contentPadding = PaddingValues(horizontal = 6.dp, vertical = 0.dp),
                navigationIcon = {
                    Tooltip(
                        toolTipState = rememberTooltipState(),
                        position = TooltipPositions.Bottom,
                        tooltipContent = {
                            Text(
                                text = "Profile",
                                textStyle = KoreTheme.typography.label2,
                            )
                        },
                    ) {
                        GhostIconButton(onClick = {}) {
                            Icon(
                                imageVector = PhIcons.Regular.UserCircle,
                                contentDescription = "Profile",
                            )
                        }
                    }
                },
                title = {
                    val motion = KoreTheme.motion
                    AnimatedContent(
                        targetState = selectedIndex,
                        transitionSpec = {
                            (fadeIn(animationSpec = motion.effects.quick.spec()) +
                                slideInVertically(animationSpec = motion.spatial.quick.spec()) { it / 2 }) togetherWith
                                (fadeOut(
                                    animationSpec = motion.effects.quick
                                        .scaled(motion.exitSpeedMultiplier)
                                        .spec(),
                                ) + slideOutVertically(
                                    animationSpec = motion.spatial.quick
                                        .scaled(motion.exitSpeedMultiplier)
                                        .spec(),
                                ) { -it / 2 })
                        },
                        label = "appBarTitle",
                    ) { index ->
                        Text(
                            text = bottomNavItems[index].label,
                            textStyle = KoreTheme.typography.title2.bold(),
                        )
                    }
                },
                appBarAction = {
                    Tooltip(
                        toolTipState = rememberTooltipState(),
                        position = TooltipPositions.Bottom,
                        tooltipContent = {
                            Text(
                                text = "Log food",
                                textStyle = KoreTheme.typography.label2,
                            )
                        },
                    ) {
                        PrimaryIconButton(onClick = {}) {
                            Icon(
                                imageVector = PhIcons.Regular.Plus,
                                contentDescription = "Log food",
                            )
                        }
                    }
                },
            )
        },
        navigationBar = {
            NavigationBar(
                contentPadding = PaddingValues(horizontal = 8.dp, vertical = 10.dp),
            ) {
                bottomNavItems.forEachIndexed { index, nav ->
                    val isSelected = index == selectedIndex

                    Tooltip(
                        toolTipState = rememberTooltipState(),
                        position = TooltipPositions.Top,
                        modifier = Modifier.weight(1f),
                        tooltipContent = {
                            Text(
                                text = nav.label,
                                textStyle = KoreTheme.typography.label2,
                            )
                        },
                    ) {
                        NavigationBarItem(
                            icon = {
                                Icon(
                                    imageVector = if (isSelected) nav.selectedIcon else nav.unSelectedIcon,
                                    contentDescription = nav.label,
                                )
                            },
                            label = {
                                if (!compact) {
                                    Text(
                                        text = nav.label,
                                        textStyle = KoreTheme.typography.label3,
                                    )
                                }
                            },
                            selected = isSelected,
                            onClick = { selectedIndex = index },
                        )
                    }
                }
            }
        },
    ) { paddingValues ->
        val motion = KoreTheme.motion
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(
                    horizontal = if (compact) 8.dp else 14.dp,
                    vertical = 8.dp,
                ),
        ) {
            AnimatedContent(
                targetState = selectedIndex,
                transitionSpec = {
                    (fadeIn(animationSpec = motion.effects.quick.spec()) +
                        slideInHorizontally(animationSpec = motion.spatial.standard.spec()) { offset ->
                            if (targetState > initialState) offset / 2 else -offset / 2
                        }) togetherWith
                        (fadeOut(
                            animationSpec = motion.effects.quick
                                .scaled(motion.exitSpeedMultiplier)
                                .spec(),
                        ) + slideOutHorizontally(
                            animationSpec = motion.spatial.standard
                                .scaled(motion.exitSpeedMultiplier)
                                .spec(),
                        ) { offset -> if (targetState > initialState) -offset / 2 else offset / 2 })
                },
                label = "phoneTab",
                modifier = Modifier.fillMaxSize(),
            ) { index ->
                when (index) {
                    0 -> {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .verticalScroll(rememberScrollState()),
                            verticalArrangement = Arrangement.spacedBy(KoreTheme.sizes.sm),
                        ) {
                            DaySelector(
                                compact = compact,
                                dayIndex = dayIndex,
                                onPrevious = { dayIndex = (dayIndex - 1).coerceAtLeast(0) },
                                onNext = { dayIndex = (dayIndex + 1).coerceAtMost(phoneDays.lastIndex) },
                            )
                            val d = dayData
                            Column(verticalArrangement = Arrangement.spacedBy(KoreTheme.sizes.sm)) {
                                    StaggerReveal(0) {
                                        DailyProgressCard(
                                            compact = compact,
                                            kcalLeft = d.kcalLeft,
                                            eaten = d.eaten,
                                            burned = d.burned,
                                            carbs = d.carbs,
                                            protein = d.protein,
                                            fat = d.fat,
                                        )
                                    }

                                    StaggerReveal(1) {
                                        Card(contentPaddingValues = PaddingValues(KoreTheme.sizes.sm)) {
                                            Column(verticalArrangement = Arrangement.spacedBy(KoreTheme.sizes.xs)) {
                                                MealGroup(
                                                    title = "Breakfast",
                                                    eaten = breakfastEaten,
                                                    target = 437,
                                                    accent = KoreTheme.colorScheme.primary,
                                                    compact = compact,
                                                    foods = breakfastFoods,
                                                    onAddFood = {
                                                        val item = FoodItem("Greek yogurt", "1 pot · 150 g", 120)
                                                        breakfastFoods.add(item)
                                                        breakfastEaten += item.calories
                                                    },
                                                )
                                                HorizontalSeparator(color = KoreTheme.colorScheme.backGroundVariant.copy(alpha = 0.6f))
                                                MealGroup(
                                                    title = "Lunch",
                                                    eaten = lunchEaten,
                                                    target = 500,
                                                    accent = KoreTheme.colorScheme.complementary,
                                                    compact = compact,
                                                    foods = lunchFoods,
                                                    onAddFood = {
                                                        val item = FoodItem("Apple slices", "1 apple · 182 g", 95)
                                                        lunchFoods.add(item)
                                                        lunchEaten += item.calories
                                                    },
                                                )
                                                HorizontalSeparator(color = KoreTheme.colorScheme.backGroundVariant.copy(alpha = 0.6f))
                                                MealGroup(
                                                    title = "Dinner",
                                                    eaten = dinnerEaten,
                                                    target = 600,
                                                    accent = KoreTheme.colorScheme.success,
                                                    compact = compact,
                                                    foods = dinnerFoods,
                                                    onAddFood = {
                                                        val item = FoodItem("Tomato soup", "1 bowl · 300 g", 180)
                                                        dinnerFoods.add(item)
                                                        dinnerEaten += item.calories
                                                    },
                                                )
                                            }
                                        }
                                    }

                                    Spacer(Modifier.height(KoreTheme.sizes.xs))
                                }
                        }
                    }
                    1 -> ProgressContent()
                    2 -> RecipesContent()
                    else -> DiscoverContent()
                }
            }
        }
    }
}

private val phoneDays = listOf(
    "March 23" to "Saturday",
    "March 24" to "Sunday",
    "March 25" to "Monday",
    "March 26" to "Tuesday",
    "March 27" to "Wednesday",
    "March 28" to "Thursday",
    "March 29" to "Friday",
    "March 30" to "Saturday",
    "March 31" to "Sunday",
    "April 1" to "Monday",
    "April 2" to "Tuesday",
)

private fun formatCount(value: Int): String =
    value.toString().reversed().chunked(3).joinToString(",").reversed()

@Composable
private fun StaggerReveal(index: Int, content: @Composable () -> Unit) {
    var shown by remember { mutableStateOf(false) }
    val stagger = KoreTheme.motion.staggerStepMillis
    LaunchedEffect(Unit) {
        delay((index * stagger).toLong())
        shown = true
    }
    val alpha by animateFloatAsState(
        targetValue = if (shown) 1f else 0f,
        animationSpec = KoreTheme.motion.spatial.standard.spec(),
        label = "reveal$index",
    )
    Box(
        Modifier.graphicsLayer {
            this.alpha = alpha
            translationY = (1f - alpha) * 12.dp.toPx()
        },
    ) { content() }
}

@Composable
private fun DaySelector(
    compact: Boolean = false,
    dayIndex: Int,
    onPrevious: () -> Unit,
    onNext: () -> Unit,
) {
    val buttonSize = if (compact) Modifier.size(36.dp) else Modifier
    val motion = KoreTheme.motion

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        GhostIconButton(
            modifier = buttonSize,
            onClick = onPrevious,
        ) {
            Icon(
                imageVector = PhIcons.Regular.CaretLeft,
                contentDescription = "Previous day",
            )
        }

        AnimatedContent(
            targetState = dayIndex,
            transitionSpec = {
                (fadeIn(animationSpec = motion.effects.quick.spec()) +
                    slideInHorizontally(animationSpec = motion.spatial.standard.spec()) { offset ->
                        if (targetState > initialState) offset / 2 else -offset / 2
                    }) togetherWith
                    (fadeOut(
                        animationSpec = motion.effects.quick
                            .scaled(motion.exitSpeedMultiplier)
                            .spec(),
                    ) + slideOutHorizontally(
                        animationSpec = motion.spatial.standard
                            .scaled(motion.exitSpeedMultiplier)
                            .spec(),
                    ) { offset -> if (targetState > initialState) -offset / 2 else offset / 2 })
            },
            label = "dayLabel",
        ) { index ->
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = phoneDays[index].first,
                    textStyle = KoreTheme.typography.title3.bold(),
                    color = KoreTheme.colorScheme.onBackGround,
                )
                Text(
                    text = phoneDays[index].second,
                    textStyle = KoreTheme.typography.label3,
                    color = KoreTheme.colorScheme.onBackGroundVariant,
                )
            }
        }

        GhostIconButton(
            modifier = buttonSize,
            onClick = onNext,
        ) {
            Icon(
                imageVector = PhIcons.Regular.CaretRight,
                contentDescription = "Next day",
            )
        }
    }
}

@Composable
fun DailyProgressCard(
    compact: Boolean = false,
    kcalLeft: Int,
    eaten: Int,
    burned: Int,
    carbs: Int,
    protein: Int,
    fat: Int,
) {
    var intro by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { intro = true }
    val animatedKcalLeft by animateFloatAsState(
        targetValue = if (intro) kcalLeft.toFloat() else 0f,
        animationSpec = KoreTheme.motion.spatial.gentle.spec(),
        label = "kcalLeft",
    )
    val animatedEaten by animateIntAsState(
        targetValue = eaten,
        animationSpec = KoreTheme.motion.spatial.quick.spec(),
        label = "eatenCount",
    )
    val animatedBurned by animateIntAsState(
        targetValue = burned,
        animationSpec = KoreTheme.motion.spatial.quick.spec(),
        label = "burnedCount",
    )
    val barProgress by animateFloatAsState(
        targetValue = if (intro) eaten.toFloat() / (eaten + kcalLeft) * 100f else 0f,
        animationSpec = KoreTheme.motion.spatial.gentle .spec(),
        label = "dailyBar",
    )
    Column(
        modifier = Modifier.fillMaxWidth().padding(horizontal = KoreTheme.sizes.xs),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(KoreTheme.sizes.xs),
    ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Text(
                    text = "Daily progress",
                    textStyle = KoreTheme.typography.title3.bold(),
                    color = KoreTheme.colorScheme.onBackGround,
                )
                if (!compact) {
                    GhostIconButton(onClick = {}) {
                        Icon(
                            imageVector = PhIcons.Regular.PencilLine,
                            contentDescription = "Edit goals",
                        )
                    }
                }
            }

            Box(Modifier.size(150.dp), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(progress = barProgress, size = 150.dp, thickness = 10.dp)
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    CalorieLeft(animatedKcalLeft)
                    Text(
                        "kcal left",
                        textStyle = KoreTheme.typography.label3.copy(
                            color = KoreTheme.colorScheme.onBackGroundVariant,
                        ),
                    )
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "${formatCount(animatedEaten)} eaten",
                    textStyle = KoreTheme.typography.label3,
                    color = KoreTheme.colorScheme.onBackGroundVariant,
                )
                Text(
                    text = "${formatCount(animatedBurned)} burned",
                    textStyle = KoreTheme.typography.label3,
                    color = KoreTheme.colorScheme.onBackGroundVariant,
                )
            }

           
            Spacer(Modifier.height(2.dp))

            Text(
                text = "Macros",
                modifier = Modifier.fillMaxWidth(),
                textStyle = KoreTheme.typography.label2.bold(),
                color = KoreTheme.colorScheme.onBackGroundVariant,
            )

            Row(
                modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(if (compact) 4.dp else 8.dp),
            ) {
                MacroProgress(
                    label = "Carbs",
                    eaten = carbs,
                    target = 267,
                    color = KoreTheme.colorScheme.primary,
                )
                MacroProgress(
                    label = "Protein",
                    eaten = protein,
                    target = 120,
                    color = KoreTheme.colorScheme.complementary,
                )
                MacroProgress(
                    label = "Fat",
                    eaten = fat,
                    target = 70,
                    color = KoreTheme.colorScheme.success,
                )
            }
        }
}

@Composable
private fun CalorieLeft(value: Float) {
    Text(
        text = formatCount(value.roundToInt()),
        textStyle = KoreTheme.typography.heading2.bold(),
        color = KoreTheme.colorScheme.onBackGround,
    )
}

@Composable
private fun RowScope.MacroProgress(
    label: String,
    eaten: Int,
    target: Int,
    color: Color,
) {
    var intro by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { intro = true }
    val animatedPercent by animateFloatAsState(
        targetValue = if (intro) eaten.toFloat() / target.toFloat() * 100f else 0f,
        animationSpec = KoreTheme.motion.spatial.standard.spec(),
        label = "macro$label",
    )
    Column(
        modifier = Modifier.weight(1f),
        verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        Text(
            text = label,
            textStyle = KoreTheme.typography.label3.bold(),
            color = KoreTheme.colorScheme.onBackGround,
        )

        LinearProgressIndicator(
            progress = animatedPercent,
            thickness = 4.dp,
            modifier = Modifier.fillMaxWidth(),
            colors = ProgressIndicatorDefaults.barProgressColors(
                trackColor = color.copy(alpha = 0.2f),
                progressColor = color,
            ),
        )

        Text(
            text = buildAnnotatedString {
                append("${(animatedPercent / 100f * target).roundToInt()}/")
                withStyle(SpanStyle(color = KoreTheme.colorScheme.onBackGroundVariant)) {
                    append("$target g")
                }
            },
            textStyle = KoreTheme.typography.label3.bold(),
            color = KoreTheme.colorScheme.onBackGround,
            maxLines = 1,
        )
    }
}

@Composable
private fun MealGroup(
    title: String,
    eaten: Int,
    target: Int,
    accent: Color,
    compact: Boolean,
    foods: List<FoodItem>,
    onAddFood: () -> Unit,
) {
    val animatedEaten by animateIntAsState(
        targetValue = eaten,
        animationSpec = KoreTheme.motion.spatial.quick.spec(),
        label = "eaten",
    )
    Column(
        modifier = Modifier.animateContentSize(
            animationSpec = KoreTheme.motion.spatial.standard.spec(),
        ),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .clip(CircleShape)
                        .background(accent),
                )
                Text(
                    text = title,
                    textStyle = KoreTheme.typography.title2.bold(),
                    color = KoreTheme.colorScheme.onBackGround,
                )
            }

            if (!compact) {
                GhostIconButton(onClick = {}) {
                    Icon(
                        imageVector = PhIcons.Regular.DotsThree,
                        contentDescription = "More options",
                    )
                }
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Text(
                text = buildAnnotatedString {
                    withStyle(
                        SpanStyle(
                            fontWeight = FontWeight.Bold,
                            color = KoreTheme.colorScheme.onBackGround,
                        )
                    ) {
                        append("$animatedEaten")
                    }
                    append("/$target kcal")
                },
                textStyle = KoreTheme.typography.title3,
                color = KoreTheme.colorScheme.onBackGroundVariant,
            )

            if (!compact) {
                SecondaryButton(
                    onClick = onAddFood,
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 2.dp),
                    shape = KoreTheme.shapes.xs,
                ) {
                    Text(
                        text = "Add food",
                        textStyle = KoreTheme.typography.label3,
                    )
                }
            }
        }

        if (foods.isEmpty()) {
            Text(
                text = "Nothing logged yet",
                modifier = Modifier.padding(vertical = KoreTheme.sizes.xs),
                textStyle = KoreTheme.typography.label3,
                color = KoreTheme.colorScheme.onBackGroundVariant,
            )
        } else {
            Spacer(Modifier.height(KoreTheme.sizes.xs))

            foods.forEachIndexed { index, food ->
                if (index > 0) {
                    HorizontalSeparator(
                        color = KoreTheme.colorScheme.backGroundVariant.copy(alpha = 0.6f),
                    )
                }

                ListTile(
                    contentPaddingValues = PaddingValues(
                        horizontal = 0.dp,
                        vertical = KoreTheme.sizes.xs,
                    ),
                    leading = {
                        Box(
                            modifier = Modifier
                                .size(8.dp)
                                .clip(CircleShape)
                                .background(accent.copy(alpha = 0.7f)),
                        )
                    },
                    title = {
                        Text(
                            text = food.name,
                            textStyle = KoreTheme.typography.label1,
                            color = KoreTheme.colorScheme.onBackGround,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    },
                    subtitle = {
                        Text(
                            text = food.portion,
                            textStyle = KoreTheme.typography.label3,
                        )
                    },
                    trailing = {
                        Text(
                            text = "${food.calories} kcal",
                            textStyle = KoreTheme.typography.label3.bold(),
                            color = KoreTheme.colorScheme.onBackGround,
                        )
                    },
                )
            }
        }
    }
}


private data class PhoneDayData(
    val kcalLeft: Int,
    val eaten: Int,
    val burned: Int,
    val carbs: Int,
    val protein: Int,
    val fat: Int,
    val breakfastFoods: List<FoodItem>,
    val breakfastEaten: Int,
    val lunchFoods: List<FoodItem>,
    val lunchEaten: Int,
    val dinnerFoods: List<FoodItem>,
    val dinnerEaten: Int,
)

private fun phoneDayData(index: Int): PhoneDayData = when (index % 3) {
    0 -> PhoneDayData(
        kcalLeft = 1450, eaten = 650, burned = 120,
        carbs = 95, protein = 60, fat = 28,
        breakfastFoods = listOf(
            FoodItem("Greek yogurt", "1 pot · 150 g", 120),
            FoodItem("Berries", "1 cup · 140 g", 65),
        ),
        breakfastEaten = 185,
        lunchFoods = listOf(FoodItem("Quinoa bowl", "1 bowl · 300 g", 380)),
        lunchEaten = 380,
        dinnerFoods = emptyList(),
        dinnerEaten = 0,
    )
    2 -> PhoneDayData(
        kcalLeft = 420, eaten = 1680, burned = 210,
        carbs = 240, protein = 130, fat = 88,
        breakfastFoods = listOf(
            FoodItem("Pancakes", "2 pieces · 220 g", 420),
            FoodItem("Orange juice", "1 glass · 250 ml", 95),
        ),
        breakfastEaten = 515,
        lunchFoods = listOf(
            FoodItem("Burger", "1 burger · 280 g", 720),
            FoodItem("Fries", "1 serving · 150 g", 310),
        ),
        lunchEaten = 1030,
        dinnerFoods = listOf(FoodItem("Pasta", "1 plate · 320 g", 640)),
        dinnerEaten = 640,
    )
    else -> PhoneDayData(
        kcalLeft = 1078, eaten = 1022, burned = 0,
        carbs = 135, protein = 84, fat = 42,
        breakfastFoods = listOf(
            FoodItem("Lowfat Beef & Pork Bologna", "3 slices · 84 g", 122),
            FoodItem("Poppadoms with Salsa", "1 serving · 94 g", 90),
        ),
        breakfastEaten = 193,
        lunchFoods = listOf(FoodItem("Grilled chicken bowl", "1 bowl · 320 g", 100)),
        lunchEaten = 100,
        dinnerFoods = emptyList(),
        dinnerEaten = 0,
    )
}

@Composable
private fun ProgressContent() {
    val motion = KoreTheme.motion
    val week = listOf(420f, 610f, 380f, 720f, 540f, 890f, 660f)
    val dayNames = listOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun")
    val fullDayNames = listOf("Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday")
    var selected by remember { mutableIntStateOf(5) }
    val maxEntry = week.max()

    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(KoreTheme.sizes.sm),
    ) {
        Card(contentPaddingValues = PaddingValues(KoreTheme.sizes.sm)) {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(verticalAlignment = Alignment.Top) {
                    Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text("This week", textStyle = KoreTheme.typography.title3.bold())
                        AnimatedContent(
                            targetState = selected,
                            transitionSpec = {
                                (fadeIn(animationSpec = motion.effects.quick.spec()) +
                                    slideInVertically(animationSpec = motion.spatial.quick.spec()) { it / 2 }) togetherWith
                                    (fadeOut(
                                        animationSpec = motion.effects.quick
                                            .scaled(motion.exitSpeedMultiplier)
                                            .spec(),
                                    ) + slideOutVertically(
                                        animationSpec = motion.spatial.quick
                                            .scaled(motion.exitSpeedMultiplier)
                                            .spec(),
                                    ) { -it / 2 })
                            },
                            label = "weekDay",
                        ) { index ->
                            Row(verticalAlignment = Alignment.Bottom) {
                                Text(
                                    "${week[index].roundToInt()}",
                                    textStyle = KoreTheme.typography.display3.bold(),
                                )
                                Spacer(Modifier.width(6.dp))
                                Column {
                                    Text(
                                        fullDayNames[index],
                                        textStyle = KoreTheme.typography.label1.copy(
                                            color = KoreTheme.colorScheme.primary,
                                        ),
                                    )
                                    Text(
                                        "active kcal",
                                        textStyle = KoreTheme.typography.label3.copy(
                                            color = KoreTheme.colorScheme.onBackGroundVariant,
                                        ),
                                    )
                                }
                            }
                        }
                    }
                }

                BoxWithConstraints(
                    Modifier
                        .fillMaxWidth()
                        .height(170.dp)
                        .pointerInput(week) {
                            detectTapGestures { offset ->
                                selected =
                                    (offset.x / size.width * week.size).toInt().coerceIn(week.indices)
                            }
                        }
                        .pointerInput(week) {
                            detectHorizontalDragGestures(
                                onDragStart = { offset ->
                                    selected =
                                        (offset.x / size.width * week.size).toInt().coerceIn(week.indices)
                                },
                                onHorizontalDrag = { change, _ ->
                                    change.consume()
                                    selected =
                                        (change.position.x / size.width * week.size).toInt()
                                            .coerceIn(week.indices)
                                },
                            )
                        },
                ) {
                    val chartHeight = maxHeight
                    Column(Modifier.fillMaxSize(), Arrangement.SpaceBetween) {
                        repeat(4) {
                            Box(
                                Modifier
                                    .fillMaxWidth()
                                    .height(1.dp)
                                    .background(KoreTheme.colorScheme.backGroundVariant.copy(alpha = 0.5f)),
                            )
                        }
                    }
                    Row(
                        Modifier.fillMaxSize(),
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        verticalAlignment = Alignment.Bottom,
                    ) {
                        week.forEachIndexed { index, value ->
                            var display by remember(index) { mutableFloatStateOf(0f) }
                            LaunchedEffect(value) { display = value }
                            val animated by animateFloatAsState(
                                targetValue = display,
                                animationSpec = motion.spatial.standard.spec(),
                                label = "weekBar$index",
                            )
                            val targetColor = when {
                                index == selected -> KoreTheme.colorScheme.primary
                                value == maxEntry -> KoreTheme.colorScheme.primaryContainer
                                else -> KoreTheme.colorScheme.backGroundVariant.copy(
                                    alpha = (value / maxEntry).coerceIn(0.35f, 0.8f),
                                )
                            }
                            val barColor by animateColorAsState(
                                targetValue = targetColor,
                                animationSpec = motion.effects.quick.spec(),
                                label = "weekBarColor$index",
                            )
                            val pulse = remember(index) { Animatable(1f) }
                            val pulseTarget = 1f / motion.enterScale
                            LaunchedEffect(selected) {
                                if (index == selected) {
                                    pulse.animateTo(pulseTarget, motion.spatial.quick.spec())
                                    pulse.animateTo(1f, motion.spatial.quick.spec())
                                } else {
                                    pulse.animateTo(1f, motion.spatial.quick.spec())
                                }
                            }
                            Box(
                                Modifier
                                    .weight(1f)
                                    .height(
                                        (chartHeight * (animated / maxEntry * 0.92f) * pulse.value)
                                            .coerceAtLeast(3.dp),
                                    )
                                    .clip(RoundedCornerShape(topStart = 4.dp, topEnd = 4.dp))
                                    .background(barColor),
                                contentAlignment = Alignment.TopCenter,
                            ) {
                                if (index == selected) {
                                    Text(
                                        "${value.roundToInt()}",
                                        textStyle = KoreTheme.typography.label3.bold().copy(
                                            color = KoreTheme.colorScheme.onPrimary,
                                        ),
                                        modifier = Modifier.padding(top = 4.dp),
                                    )
                                }
                            }
                        }
                    }
                }

                Box(
                    Modifier
                        .fillMaxWidth()
                        .height(1.dp)
                        .background(KoreTheme.colorScheme.backGroundVariant),
                )
                Row(Modifier.fillMaxWidth()) {
                    dayNames.forEachIndexed { index, label ->
                        Text(
                            label,
                            modifier = Modifier.weight(1f),
                            textAlign = TextAlign.Center,
                            textStyle = KoreTheme.typography.label3.copy(
                                color = if (index == selected) {
                                    KoreTheme.colorScheme.primary
                                } else {
                                    KoreTheme.colorScheme.onBackGroundVariant
                                },
                                fontWeight = if (index == selected) FontWeight.Bold else FontWeight.Normal,
                            ),
                        )
                    }
                }

                HorizontalSeparator(color = KoreTheme.colorScheme.backGroundVariant.copy(alpha = 0.6f))

                Row(Modifier.fillMaxWidth()) {
                    MiniStat(Modifier.weight(1f), 8420, "", "Steps")
                    MiniStat(Modifier.weight(1f), 4220, "", "Active kcal")
                    MiniStat(Modifier.weight(1f), 18, " km", "Distance")
                }
            }
        }

        Card(
            containerColor = KoreTheme.colorScheme.primaryContainer,
            contentPaddingValues = PaddingValues(KoreTheme.sizes.sm),
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = PhIcons.Regular.Star,
                    contentDescription = null,
                    modifier = Modifier.size(28.dp),
                    tint = KoreTheme.colorScheme.onPrimaryContainer,
                )
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text(
                        "New personal best",
                        textStyle = KoreTheme.typography.title3.bold().copy(
                            color = KoreTheme.colorScheme.onPrimaryContainer,
                        ),
                    )
                    Text(
                        "890 kcal on Saturday",
                        textStyle = KoreTheme.typography.label2.copy(
                            color = KoreTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.75f),
                        ),
                    )
                }
            }
        }

        Card(contentPaddingValues = PaddingValues(KoreTheme.sizes.sm)) {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("Recent sessions", textStyle = KoreTheme.typography.title3.bold())
                SessionRow(PhIcons.Filled.ChartLineUpFill, "Morning run", "5.2 km · 28 min", "320 kcal")
                HorizontalSeparator(color = KoreTheme.colorScheme.backGroundVariant.copy(alpha = 0.6f))
                SessionRow(PhIcons.Regular.Star, "Strength training", "45 min", "410 kcal")
                HorizontalSeparator(color = KoreTheme.colorScheme.backGroundVariant.copy(alpha = 0.6f))
                SessionRow(PhIcons.Filled.SunFill, "Yoga flow", "30 min", "180 kcal")
            }
        }
    }
}

@Composable
private fun MiniStat(modifier: Modifier = Modifier, value: Int, suffix: String, label: String) {
    var intro by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { intro = true }
    val animated by animateIntAsState(
        targetValue = if (intro) value else 0,
        animationSpec = KoreTheme.motion.spatial.gentle.spec(),
        label = "miniStat$label",
    )
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(2.dp)) {
        Text(
            "${formatCount(animated)}$suffix",
            textStyle = KoreTheme.typography.label1.bold(),
        )
        Text(
            label,
            textStyle = KoreTheme.typography.label3.copy(
                color = KoreTheme.colorScheme.onBackGroundVariant,
            ),
        )
    }
}

@Composable
private fun SessionRow(icon: ImageVector, title: String, subtitle: String, trailing: String) {
    ListTile(
        title = {
            Text(title, textStyle = KoreTheme.typography.body2)
        },
        leading = {
            Box(
                Modifier
                    .size(40.dp)
                    .clip(KoreTheme.shapes.md)
                    .background(KoreTheme.colorScheme.primaryContainer),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    modifier = Modifier.size(20.dp),
                    tint = KoreTheme.colorScheme.onPrimaryContainer,
                )
            }
        },
        subtitle = {
            Text(
                subtitle,
                textStyle = KoreTheme.typography.label3.copy(
                    color = KoreTheme.colorScheme.onBackGroundVariant,
                ),
            )
        },
        trailing = {
            Text(trailing, textStyle = KoreTheme.typography.label1.bold())
        },
        contentPaddingValues = PaddingValues(horizontal = 0.dp, vertical = KoreTheme.sizes.xs),
    )
}

private data class Recipe(
    val name: String,
    val category: String,
    val minutes: Int,
    val kcal: Int,
    val protein: Int,
    val accent: Int,
    val summary: String,
)

@Composable
private fun RecipesContent() {
    var category by remember { mutableStateOf("All") }
    var favorites by remember { mutableStateOf(setOf<String>()) }
    var expandedRecipe by remember { mutableStateOf<String?>(null) }
    val recipes = remember {
        listOf(
            Recipe(
                "Shakshuka", "Breakfast", 25, 320, 14, 0,
                "Eggs poached in a spiced tomato and pepper sauce, finished with feta and parsley.",
            ),
            Recipe(
                "Berry Overnight Oats", "Breakfast", 10, 310, 9, 1,
                "Rolled oats soaked overnight with yogurt, chia seeds and a handful of mixed berries.",
            ),
            Recipe(
                "Green Goddess Salad", "Lunch", 15, 280, 11, 2,
                "Crunchy greens, cucumber and avocado tossed in a herby buttermilk dressing.",
            ),
            Recipe(
                "Miso Salmon", "Dinner", 30, 540, 32, 1,
                "Roasted salmon glazed with white miso, served over sesame greens.",
            ),
            Recipe(
                "Chicken Tacos", "Dinner", 35, 610, 28, 0,
                "Charred chicken, pickled onion and lime in warm corn tortillas.",
            ),
            Recipe(
                "Avocado Toast", "Breakfast", 12, 290, 9, 2,
                "Toasted sourdough, smashed avocado, chilli flakes and a squeeze of lemon.",
            ),
        )
    }
    val featured = recipes.first { it.name == "Miso Salmon" }
    val visible = recipes.filter { category == "All" || it.category == category }

    fun toggleFavorite(name: String) {
        favorites = if (name in favorites) favorites - name else favorites + name
    }

    fun toggleExpanded(name: String) {
        expandedRecipe = if (expandedRecipe == name) null else name
    }

    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(KoreTheme.sizes.sm),
    ) {
        RecipeSearchField()

        FeaturedRecipe(
            recipe = featured,
            favorite = featured.name in favorites,
            onFavorite = { toggleFavorite(featured.name) },
            expanded = expandedRecipe == featured.name,
            onToggleExpand = { toggleExpanded(featured.name) },
        )

        Row(
            modifier = Modifier.horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            listOf("All", "Breakfast", "Lunch", "Dinner").forEach { option ->
                FilterChip(
                    selected = category == option,
                    onClick = { category = option },
                    label = { Text(option) },
                )
            }
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = if (category == "All") "All recipes" else category,
                modifier = Modifier.weight(1f),
                textStyle = KoreTheme.typography.title3.bold(),
            )
            Text(
                text = "${visible.size} recipes",
                textStyle = KoreTheme.typography.label3.copy(
                    color = KoreTheme.colorScheme.onBackGroundVariant,
                ),
            )
        }

        key(category) {
            Column(
                modifier = Modifier.animateContentSize(
                    animationSpec = KoreTheme.motion.spatial.standard.spec(),
                ),
            ) {
                visible.forEachIndexed { index, recipe ->
                    StaggerReveal(index) {
                        RecipeRow(
                            recipe = recipe,
                            favorite = recipe.name in favorites,
                            onFavorite = { toggleFavorite(recipe.name) },
                            expanded = expandedRecipe == recipe.name,
                            onToggleExpand = { toggleExpanded(recipe.name) },
                            isFirst = index == 0,
                            isLast = index == visible.lastIndex,
                        )
                    }
                }
            }
        }

        Spacer(Modifier.height(KoreTheme.sizes.xs))
    }
}

@Composable
private fun RecipeSearchField() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(KoreTheme.shapes.md)
            .background(KoreTheme.colorScheme.surface)
            .padding(horizontal = KoreTheme.sizes.sm, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            imageVector = PhIcons.Regular.MagnifyingGlass,
            contentDescription = null,
            modifier = Modifier.size(18.dp),
            tint = KoreTheme.colorScheme.onBackGroundVariant,
        )
        Spacer(Modifier.width(8.dp))
        Text(
            text = "Search recipes",
            modifier = Modifier.weight(1f),
            textStyle = KoreTheme.typography.label1.copy(
                color = KoreTheme.colorScheme.onBackGroundVariant,
            ),
        )
    }
}

@Composable
private fun FeaturedRecipe(
    recipe: Recipe,
    favorite: Boolean,
    onFavorite: () -> Unit,
    expanded: Boolean,
    onToggleExpand: () -> Unit,
) {
    val motion = KoreTheme.motion
    val colors = KoreTheme.colorScheme
    val container = colors.complementaryContainer
    val onContainer = colors.onComplementaryContainer
    val caretAngle by animateFloatAsState(
        targetValue = if (expanded) 180f else 0f,
        animationSpec = motion.spatial.quick.spec(),
        label = "featuredCaret",
    )

    Column(verticalArrangement = Arrangement.spacedBy(KoreTheme.sizes.xs)) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(172.dp)
                .clip(KoreTheme.shapes.lg)
                .background(container)
                .clickable(
                    role = Role.Button,
                    onClickLabel = if (expanded) "Close ${recipe.name}" else "Preview ${recipe.name}",
                    onClick = onToggleExpand,
                )
                .semantics { stateDescription = if (expanded) "Expanded" else "Collapsed" },
        ) {
            Icon(
                imageVector = PhIcons.Filled.CookingPotFill,
                contentDescription = null,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .offset(x = 30.dp, y = (-24).dp)
                    .size(140.dp),
                tint = onContainer.copy(alpha = 0.10f),
            )

            Text(
                text = "Today's pick",
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(start = 16.dp, top = 14.dp),
                textStyle = KoreTheme.typography.label2.copy(
                    color = onContainer.copy(alpha = 0.8f),
                ),
            )

            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(top = 4.dp, end = 4.dp),
            ) {
                FavoriteButton(
                    favorite = favorite,
                    recipeName = recipe.name,
                    onFavorite = onFavorite,
                    unselectedTint = onContainer.copy(alpha = 0.75f),
                )
            }

            Box(
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(12.dp)
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(onContainer.copy(alpha = 0.16f)),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = PhIcons.Regular.CaretDown,
                    contentDescription = null,
                    modifier = Modifier
                        .size(18.dp)
                        .graphicsLayer { rotationZ = caretAngle },
                    tint = onContainer,
                )
            }

            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(start = 16.dp, end = 64.dp, bottom = 16.dp),
                verticalArrangement = Arrangement.spacedBy(2.dp),
            ) {
                Text(
                    text = recipe.name,
                    textStyle = KoreTheme.typography.display3.bold().copy(
                        color = onContainer,
                    ),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = "${recipe.category} \u00b7 ${recipe.minutes} min \u00b7 ${recipe.kcal} kcal",
                    textStyle = KoreTheme.typography.label2.copy(
                        color = onContainer.copy(alpha = 0.85f),
                    ),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }

        AnimatedVisibility(
            visible = expanded,
            enter = expandVertically(animationSpec = motion.spatial.standard.spec()) +
                fadeIn(animationSpec = motion.effects.quick.spec()),
            exit = shrinkVertically(
                animationSpec = motion.spatial.standard.scaled(motion.exitSpeedMultiplier).spec(),
            ) + fadeOut(
                animationSpec = motion.effects.quick.scaled(motion.exitSpeedMultiplier).spec(),
            ),
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(KoreTheme.sizes.xs)) {
                Text(
                    text = recipe.summary,
                    textStyle = KoreTheme.typography.label1.copy(
                        color = colors.onBackGroundVariant,
                    ),
                )
                SecondaryButton(
                    onClick = {},
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(
                        text = "Start cooking",
                        textStyle = KoreTheme.typography.label1,
                    )
                }
            }
        }
    }
}

@Composable
private fun RecipeRow(
    recipe: Recipe,
    favorite: Boolean,
    onFavorite: () -> Unit,
    expanded: Boolean,
    onToggleExpand: () -> Unit,
    isFirst: Boolean,
    isLast: Boolean,
) {
    val motion = KoreTheme.motion
    val colors = KoreTheme.colorScheme


        ListTile(
            modifier = Modifier
                .animateContentSize(motion.spatial.standard.spec())
                .padding(vertical = 1.dp),

            title = {
                Text(
                    text = recipe.name,
                    textStyle = KoreTheme.typography.title3.bold(),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
            },
            onClick = onToggleExpand,
            subtitle = {
                Column(verticalArrangement = Arrangement.spacedBy(0.dp)) {
                    Text(
                        text = "${recipe.category} \u00b7 ${recipe.minutes} min",
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )

                    Spacer(modifier = Modifier.height(2.dp))
                    AnimatedVisibility(
                        visible = expanded,
                        enter = expandVertically(animationSpec = motion.spatial.standard.spec()) +
                            fadeIn(animationSpec = motion.effects.quick.spec()),
                        exit = shrinkVertically(
                            animationSpec = motion.spatial.standard
                                .scaled(motion.exitSpeedMultiplier)
                                .spec(),
                        ) + fadeOut(
                            animationSpec = motion.effects.quick
                                .scaled(motion.exitSpeedMultiplier)
                                .spec(),
                        ),
                    ) {
                        Column(
                           // modifier = Modifier.padding(top = KoreTheme.sizes.xs),
                            verticalArrangement = Arrangement.spacedBy(KoreTheme.sizes.xs),
                        ) {
                            Text(
                                text = recipe.summary,
                                textStyle = KoreTheme.typography.label1.copy(
                                    color = colors.onBackGroundVariant,
                                ),
                            )
                            Row(horizontalArrangement = Arrangement.spacedBy(KoreTheme.sizes.lg)) {
                                RecipeFact("Protein", "${recipe.protein} g")
                                RecipeFact("Calories", "${recipe.kcal} kcal")
                            }
                            SecondaryButton(
                                onClick = {},
                                modifier = Modifier.fillMaxWidth(),
                            ) {
                                Text(
                                    text = "Start cooking",
                                    textStyle = KoreTheme.typography.label1,
                                )
                            }
                        }
                    }
                }
            },
            shape = joinedBlockShape(isFirst = isFirst, isLast = isLast),
        )
}

@Composable
private fun RecipeFact(label: String, value: String) {
    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
        Text(
            text = label,
            textStyle = KoreTheme.typography.label3.copy(
                color = KoreTheme.colorScheme.onBackGroundVariant,
            ),
        )
        Text(value, textStyle = KoreTheme.typography.label1.bold())
    }
}

private val MinTouchTarget = 48.dp

@Composable
private fun FavoriteButton(
    favorite: Boolean,
    recipeName: String,
    onFavorite: () -> Unit,
    unselectedTint: Color = KoreTheme.colorScheme.onBackGroundVariant,
) {
    val motion = KoreTheme.motion
    Box(
        modifier = Modifier
            .size(MinTouchTarget)
            .clip(CircleShape)
            .toggleable(
                value = favorite,
                role = Role.Checkbox,
                onValueChange = { onFavorite() },
            ),
        contentAlignment = Alignment.Center,
    ) {
        AnimatedContent(
            targetState = favorite,
            transitionSpec = {
                (fadeIn(animationSpec = motion.effects.quick.spec()) +
                        scaleIn(
                            initialScale = motion.enterScale,
                            animationSpec = motion.spatial.quick.spec(),
                        )) togetherWith
                        (fadeOut(
                            animationSpec = motion.effects.quick.scaled(motion.exitSpeedMultiplier).spec(),
                        ) + scaleOut(
                            animationSpec = motion.spatial.quick.scaled(motion.exitSpeedMultiplier).spec(),
                        ))
            },
            label = "favorite",
        ) { isFavorite ->
            Icon(
                imageVector = if (isFavorite) PhIcons.Filled.HeartFill else PhIcons.Regular.Heart,
                contentDescription = "Favorite $recipeName",
                modifier = Modifier.size(20.dp),
                tint = if (isFavorite) {
                    TailwindColors.Red.swatch500
                } else {
                    unselectedTint
                },
            )
        }
    }
}

private fun joinedBlockShape(
    isFirst: Boolean,
    isLast: Boolean,
    isSmoothCornerShape: Boolean = false,
): CornerBasedShape =
    if (isSmoothCornerShape) {
        AbsoluteSmoothCornerShape(
            topLeftRadius = if (isFirst) 16.dp else 4.dp,
            topRightRadius = if (isFirst) 16.dp else 4.dp,
            bottomLeftRadius = if (isFirst) 16.dp else 4.dp,
            bottomRightRadius = if (isFirst) 16.dp else 4.dp,
        )
    } else {
        AbsoluteRoundedCornerShape(
            topLeft = if (isFirst) 16.dp else 4.dp,
            topRight = if (isFirst) 16.dp else 4.dp,
            bottomLeft = if (isLast) 16.dp else 4.dp,
            bottomRight = if (isLast) 16.dp else 4.dp,
        )
    }

private data class Place(
    val name: String,
    val cuisine: String,
    val distance: String,
    val rating: String,
    val accent: Int,
)

@Composable
private fun DiscoverContent() {
    var cuisine by remember { mutableStateOf("All") }
    var saved by remember { mutableStateOf(false) }
    var selectedPlace by remember { mutableStateOf<String?>(null) }
    var intro by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { intro = true }
    val motion = KoreTheme.motion
    val pinOffset by animateDpAsState(
        targetValue = if (intro) 0.dp else (-14).dp,
        animationSpec = motion.spatial.gentle.spec(),
        label = "pinDrop",
    )
    val featuredInteraction = remember { MutableInteractionSource() }
    val featuredPressed by featuredInteraction.collectIsPressedAsState()
    val featuredScale by animateFloatAsState(
        targetValue = if (featuredPressed) motion.pressScale else 1f,
        animationSpec = motion.spatial.quick.spec(),
        label = "featuredPress",
    )
    val places = remember {
        listOf(
            Place("Trenta", "Italian", "0.8 km", "4.8", 0),
            Place("Kome", "Asian", "1.2 km", "4.7", 1),
            Place("Brasa", "Mexican", "0.6 km", "4.6", 2),
            Place("Osteria", "Italian", "1.5 km", "4.9", 0),
            Place("Noodle Bar", "Asian", "0.9 km", "4.5", 1),
        )
    }
    val visible = places.filter { cuisine == "All" || it.cuisine == cuisine }

    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(KoreTheme.sizes.sm),
    ) {
        Box(
            Modifier
                .fillMaxWidth()
                .height(150.dp)
                .graphicsLayer {
                    scaleX = featuredScale
                    scaleY = featuredScale
                }
                .clip(RoundedCornerShape(20.dp))
                .background(KoreTheme.colorScheme.complementaryContainer)
                .clickable(
                    interactionSource = featuredInteraction,
                    indication = null,
                ) { saved = !saved },
        ) {
            Box(
                Modifier
                    .align(Alignment.Center)
                    .size(124.dp)
                    .clip(CircleShape)
                    .border(2.dp, KoreTheme.colorScheme.onComplementaryContainer.copy(alpha = 0.35f), CircleShape),
            )
            Box(
                Modifier
                    .align(Alignment.Center)
                    .size(86.dp)
                    .clip(CircleShape)
                    .border(2.dp, KoreTheme.colorScheme.onComplementaryContainer.copy(alpha = 0.5f), CircleShape),
            )
            Icon(
                imageVector = PhIcons.Regular.MapPin,
                contentDescription = null,
                modifier = Modifier
                    .align(Alignment.Center)
                    .offset(y = pinOffset)
                    .size(48.dp),
                tint = KoreTheme.colorScheme.onComplementaryContainer,
            )
            Column(
                Modifier
                    .align(Alignment.BottomStart)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(2.dp),
            ) {
                Text(
                    "Trending in Lisbon",
                    textStyle = KoreTheme.typography.title2.bold().copy(
                        color = KoreTheme.colorScheme.onComplementaryContainer,
                    ),
                )
                Text(
                    "124 places nearby",
                    textStyle = KoreTheme.typography.label2.copy(
                        color = KoreTheme.colorScheme.onComplementaryContainer.copy(alpha = 0.75f),
                    ),
                )
            }
            val savedAlpha by animateFloatAsState(
                targetValue = if (saved) 1f else 0f,
                animationSpec = motion.effects.quick.spec(),
                label = "savedAlpha",
            )
            val savedScale by animateFloatAsState(
                targetValue = if (saved) 1f else motion.enterScale,
                animationSpec = motion.spatial.quick.spec(),
                label = "savedScale",
            )
            Row(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(10.dp)
                    .graphicsLayer {
                        alpha = savedAlpha
                        scaleX = savedScale
                        scaleY = savedScale
                    }
                    .clip(RoundedCornerShape(999.dp))
                    .background(KoreTheme.colorScheme.onComplementaryContainer.copy(alpha = 0.15f))
                    .padding(horizontal = 10.dp, vertical = 5.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Icon(
                    imageVector = PhIcons.Regular.Star,
                    contentDescription = null,
                    modifier = Modifier.size(14.dp),
                    tint = KoreTheme.colorScheme.onComplementaryContainer,
                )
                Spacer(Modifier.width(4.dp))
                Text(
                    "Saved",
                    textStyle = KoreTheme.typography.label2.copy(
                        color = KoreTheme.colorScheme.onComplementaryContainer,
                    ),
                )
            }
        }

        Row(
            modifier = Modifier.horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            listOf("All", "Italian", "Asian", "Mexican").forEach { option ->
                FilterChip(
                    selected = cuisine == option,
                    onClick = { cuisine = option },
                    label = { Text(option) },
                )
            }
        }

        key(cuisine) {
            Column(
                modifier = Modifier.animateContentSize(
                    animationSpec = KoreTheme.motion.spatial.standard.spec(),
                ),
            ) {
                visible.forEachIndexed { index, place ->
                    StaggerReveal(index) {
                        PlaceCard(
                            place = place,
                            selected = selectedPlace == place.name,
                            onClick = {
                                selectedPlace =
                                    if (selectedPlace == place.name) null else place.name
                            },
                            isFirst = index == 0,
                            isLast = index == visible.lastIndex,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun PlaceCard(
    place: Place,
    selected: Boolean,
    onClick: () -> Unit,
    isFirst: Boolean,
    isLast: Boolean,
) {
    val motion = KoreTheme.motion
    val containers = listOf(
        KoreTheme.colorScheme.primaryContainer,
        KoreTheme.colorScheme.complementaryContainer,
        KoreTheme.colorScheme.backGroundVariant,
    )
    val onContainers = listOf(
        KoreTheme.colorScheme.onPrimaryContainer,
        KoreTheme.colorScheme.onComplementaryContainer,
        KoreTheme.colorScheme.onBackGround,
    )

    val containerColor by animateColorAsState(
        targetValue = if (selected) {
            KoreTheme.colorScheme.primaryContainer.copy(alpha = 0.35f)
        } else {
            KoreTheme.colorScheme.surface
        },
        animationSpec = motion.effects.quick.spec(),
        label = "placeBg${place.name}",
    )
    Column(
        modifier = Modifier.animateContentSize(
            animationSpec = motion.spatial.quick.spec()
        ),
    ) {
        ListTile(
            modifier = Modifier.padding(vertical = 1.dp),
            title = {
                Text(place.name, textStyle = KoreTheme.typography.title3.bold())
            },
            onClick = onClick,
            leading = {
                Box(
                    Modifier
                        .size(48.dp)
                        .clip(KoreTheme.shapes.sm)
                        .background(containers[place.accent]),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = PhIcons.Filled.CookingPotFill,
                        contentDescription = null,
                        modifier = Modifier.size(20.dp),
                        tint = onContainers[place.accent],
                    )
                }
            },
            subtitle = {
                Text(
                    "${place.cuisine} · ${place.distance}",
                    textStyle = KoreTheme.typography.label2.copy(
                        color = KoreTheme.colorScheme.onBackGroundVariant,
                    ),
                )
            },
            trailing = {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = PhIcons.Regular.Star,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp),
                        tint = KoreTheme.colorScheme.primary,
                    )
                    Spacer(Modifier.width(4.dp))
                    Text(place.rating, textStyle = KoreTheme.typography.label1.bold())
                }
            },
            shape = joinedBlockShape(isFirst = isFirst, isLast = isLast),
            colors = ListTileDefaults.defaultListTileColors(
                containerColor = containerColor,
            ),
        )
        AnimatedVisibility(
            visible = selected,
            enter = expandVertically(animationSpec = motion.spatial.standard.spec()) +
                fadeIn(animationSpec = motion.effects.quick.spec()),
            exit = shrinkVertically(
                animationSpec = motion.spatial.standard
                    .scaled(motion.exitSpeedMultiplier)
                    .spec(),
            ) + fadeOut(
                animationSpec = motion.effects.quick
                    .scaled(motion.exitSpeedMultiplier)
                    .spec(),
            ),
        ) {
            Text(
                "Open until 11:00 PM · Popular right now",
                modifier = Modifier.padding(
                    bottom = KoreTheme.sizes.xs,
                    top = KoreTheme.sizes.xs,
                    start = KoreTheme.sizes.xxs,
                ),
                textStyle = KoreTheme.typography.label2.copy(
                    color = KoreTheme.colorScheme.onBackGroundVariant,
                ),
            )
        }
    }
    }

private data class FoodItem(
    val name: String,
    val portion: String,
    val calories: Int,
)

private data class BottomNav(
    val label: String,
    val unSelectedIcon: ImageVector,
    val selectedIcon: ImageVector,
)
