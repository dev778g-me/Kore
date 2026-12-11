package com.dev.themebuilder.ui.view.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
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
import com.dev.kore.components.icon.Icon
import com.dev.kore.components.listtile.ListTile
import com.dev.kore.components.navigationBar.NavigationBar
import com.dev.kore.components.navigationBar.NavigationBarItem
import com.dev.kore.components.progress.LinearProgressIndicator
import com.dev.kore.components.progress.ProgressIndicatorDefaults
import com.dev.kore.components.scaffold.Scaffold
import com.dev.kore.components.separators.HorizontalSeparator
import com.dev.kore.components.text.Text
import com.dev.kore.motions.MotionPreset
import com.dev.kore.themes.KoreTheme
import com.dev.kore.utilities.extensions.bold
import com.phosphor.icons.PhIcons
import com.phosphor.icons.filled.ChartLineUpFill
import com.phosphor.icons.filled.CompassFill
import com.phosphor.icons.filled.CookingPotFill
import com.phosphor.icons.filled.SunFill
import com.phosphor.icons.regular.CaretLeft
import com.phosphor.icons.regular.CaretRight
import com.phosphor.icons.regular.DotsThree
import com.phosphor.icons.regular.PencilLine
import com.phosphor.icons.regular.Plus
import com.phosphor.icons.regular.UserCircle
import com.phosphor.icons.thin.ChartLineThin
import com.phosphor.icons.thin.CompassThin
import com.phosphor.icons.thin.CookingPotThin
import com.phosphor.icons.thin.SunThin

private const val PhoneAspectRatio = 9f / 20f
private val PhoneFrameShape = RoundedCornerShape(34.dp)
private val PhoneScreenShape = RoundedCornerShape(28.dp)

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
                .clip(PhoneFrameShape)
                .background(KoreTheme.colorScheme.backGroundVariant)
                .padding(6.dp),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .clip(PhoneScreenShape)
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
fun MotionPreviewCard(
    motionPreset: MotionPreset,
    modifier: Modifier = Modifier,
) {
    val motion = KoreTheme.motion
    var replay by remember { mutableStateOf(false) }

    Card(
        modifier = modifier.clickable { replay = !replay },
        contentPaddingValues = PaddingValues(14.dp),
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = "Kore Motion",
                    textStyle = KoreTheme.typography.title3,
                )
                AnimatedContent(
                    targetState = motionPreset,
                    transitionSpec = {
                        (fadeIn(animationSpec = motion.effects.quick.spec()) +
                            slideInVertically(animationSpec = motion.spatial.quick.spec()) { it / 2 }) togetherWith
                            (fadeOut(animationSpec = motion.effects.quick.scaled(motion.exitSpeedMultiplier).spec()) +
                                slideOutVertically(animationSpec = motion.spatial.quick.scaled(motion.exitSpeedMultiplier).spec()) { -it / 2 })
                    },
                    label = "motionPreset",
                ) { preset ->
                    Text(
                        text = preset.name,
                        textStyle = KoreTheme.typography.label1.copy(
                            color = KoreTheme.colorScheme.primary,
                        ),
                    )
                }
            }

            BoxWithConstraints(
                modifier = Modifier.fillMaxWidth().height(36.dp),
            ) {
                val knobSize = 28.dp
                val travel = (maxWidth - knobSize).coerceAtLeast(0.dp)
                val knobOffset by animateDpAsState(
                    targetValue = if (replay) travel else 0.dp,
                    animationSpec = motion.spatial.standard.spec(),
                    label = "motionDemoKnob",
                )
                Box(
                    modifier = Modifier.fillMaxWidth().height(6.dp).align(Alignment.Center)
                        .clip(CircleShape).background(KoreTheme.colorScheme.backGroundVariant),
                )
                Box(
                    modifier = Modifier.offset(x = knobOffset).size(knobSize).clip(CircleShape)
                        .background(KoreTheme.colorScheme.primary),
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth().height(32.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                AnimatedVisibility(
                    visible = replay,
                    enter = fadeIn(animationSpec = motion.effects.quick.spec()) +
                        scaleIn(initialScale = motion.enterScale, animationSpec = motion.spatial.quick.spec()),
                    exit = fadeOut(animationSpec = motion.effects.quick.scaled(motion.exitSpeedMultiplier).spec()) +
                        scaleOut(animationSpec = motion.spatial.quick.scaled(motion.exitSpeedMultiplier).spec()),
                ) {
                    Box(
                        modifier = Modifier.width(104.dp).height(32.dp).clip(RoundedCornerShape(16.dp))
                            .background(KoreTheme.colorScheme.primary),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(
                            text = "Spring",
                            textStyle = KoreTheme.typography.label2.copy(
                                color = KoreTheme.colorScheme.onPrimary,
                            ),
                        )
                    }
                }
                Text(
                    text = "Tap card to replay",
                    textStyle = KoreTheme.typography.label2.copy(
                        color = KoreTheme.colorScheme.onBackGroundVariant,
                    ),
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
                    GhostIconButton(onClick = {}) {
                        Icon(
                            imageVector = PhIcons.Regular.UserCircle,
                            contentDescription = "Profile",
                        )
                    }
                },
                title = {
                    Text(
                        text = "Today",
                        textStyle = KoreTheme.typography.title2.bold(),
                    )
                },
                appBarAction = {
                    PrimaryIconButton(onClick = {}) {
                        Icon(
                            imageVector = PhIcons.Regular.Plus,
                            contentDescription = "Log food",
                        )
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
        },
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .padding(
                    horizontal = if (compact) 8.dp else 14.dp,
                    vertical = 8.dp,
                ),
            verticalArrangement = Arrangement.spacedBy(KoreTheme.sizes.sm),
        ) {
            DaySelector(compact = compact)
            DailyProgressCard(compact = compact)

            MealCard(
                title = "Breakfast",
                eaten = 193,
                target = 437,
                accent = KoreTheme.colorScheme.primary,
                compact = compact,
                foods = listOf(
                    FoodItem("Lowfat Beef & Pork Bologna", "3 slices · 84 g", 122),
                    FoodItem("Poppadoms with Salsa", "1 serving · 94 g", 90),
                ),
            )

            MealCard(
                title = "Lunch",
                eaten = 100,
                target = 500,
                accent = KoreTheme.colorScheme.complementary,
                compact = compact,
                foods = listOf(
                    FoodItem("Grilled chicken bowl", "1 bowl · 320 g", 100),
                ),
            )

            MealCard(
                title = "Dinner",
                eaten = 0,
                target = 600,
                accent = KoreTheme.colorScheme.success,
                compact = compact,
                foods = emptyList(),
            )

            Spacer(Modifier.height(KoreTheme.sizes.xs))
        }
    }
}

@Composable
private fun DaySelector(
    compact: Boolean = false,
) {
    val buttonSize = if (compact) Modifier.size(36.dp) else Modifier

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        GhostIconButton(
            modifier = buttonSize,
            onClick = {},
        ) {
            Icon(
                imageVector = PhIcons.Regular.CaretLeft,
                contentDescription = "Previous day",
            )
        }

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "March 28",
                textStyle = KoreTheme.typography.title3.bold(),
                color = KoreTheme.colorScheme.onBackGround,
            )
            Text(
                text = "Thursday",
                textStyle = KoreTheme.typography.label3,
                color = KoreTheme.colorScheme.onBackGroundVariant,
            )
        }

        GhostIconButton(
            modifier = buttonSize,
            onClick = {},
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
) {
    Card(
        contentPaddingValues = PaddingValues(KoreTheme.sizes.sm),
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

        Spacer(Modifier.height(2.dp))

        BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
            if (maxWidth < 230.dp) {
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    CalorieLeft()
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            text = "1,022 eaten",
                            textStyle = KoreTheme.typography.label3,
                            color = KoreTheme.colorScheme.onBackGroundVariant,
                        )
                        Text(
                            text = "0 burned",
                            textStyle = KoreTheme.typography.label3,
                            color = KoreTheme.colorScheme.onBackGroundVariant,
                        )
                    }
                }
            } else {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.Bottom,
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    CalorieLeft()

                    Column(horizontalAlignment = Alignment.End) {
                        Text(
                            text = "1,022 eaten",
                            textStyle = KoreTheme.typography.label3,
                            color = KoreTheme.colorScheme.onBackGroundVariant,
                        )
                        Text(
                            text = "0 burned",
                            textStyle = KoreTheme.typography.label3,
                            color = KoreTheme.colorScheme.onBackGroundVariant,
                        )
                    }
                }
            }
        }

        Spacer(Modifier.height(KoreTheme.sizes.xs))
        LinearProgressIndicator(
            progress = 48f,
            thickness = 6.dp,
        )
        Spacer(Modifier.height(KoreTheme.sizes.xs))

        HorizontalSeparator()
        Spacer(Modifier.height(KoreTheme.sizes.xs))

        Text(
            text = "Macros",
            textStyle = KoreTheme.typography.label2.bold(),
            color = KoreTheme.colorScheme.onBackGroundVariant,
        )
        Spacer(Modifier.height(6.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(if (compact) 4.dp else 8.dp),
        ) {
            MacroProgress(
                label = "Carbs",
                eaten = 135,
                target = 267,
                color = KoreTheme.colorScheme.primary,
            )
            MacroProgress(
                label = "Protein",
                eaten = 84,
                target = 120,
                color = KoreTheme.colorScheme.complementary,
            )
            MacroProgress(
                label = "Fat",
                eaten = 42,
                target = 70,
                color = KoreTheme.colorScheme.success,
            )
        }
    }
}

@Composable
private fun CalorieLeft() {
    Text(
        text = buildAnnotatedString {
            append("1,078")
            withStyle(
                SpanStyle(
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    color = KoreTheme.colorScheme.onBackGroundVariant,
                )
            ) {
                append(" kcal left")
            }
        },
        textStyle = KoreTheme.typography.heading3.bold(),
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
            progress = (eaten.toFloat() / target.toFloat()) * 100f,
            thickness = 4.dp,
            modifier = Modifier.fillMaxWidth(),
            colors = ProgressIndicatorDefaults.barProgressColors(
                trackColor = color.copy(alpha = 0.2f),
                progressColor = color,
            ),
        )

        Text(
            text = buildAnnotatedString {
                append("$eaten/")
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
private fun MealCard(
    title: String,
    eaten: Int,
    target: Int,
    accent: Color,
    compact: Boolean,
    foods: List<FoodItem>,
) {
    Card(
        contentPaddingValues = PaddingValues(KoreTheme.sizes.sm),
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
                        append("$eaten")
                    }
                    append("/$target kcal")
                },
                textStyle = KoreTheme.typography.title3,
                color = KoreTheme.colorScheme.onBackGroundVariant,
            )

            if (!compact) {
                SecondaryButton(
                    onClick = {},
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
