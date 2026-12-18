package com.dev.codesamples.samples.motion

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FiniteAnimationSpec
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.AlignmentLine
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dev.kore.components.card.Card
import com.dev.kore.components.progress.LinearProgressIndicator
import com.dev.kore.components.separators.HorizontalSeparator
import com.dev.kore.components.tabRow.ScrollableTabRow
import com.dev.kore.components.tabRow.Tab
import com.dev.kore.components.text.Text
import com.dev.kore.components.tooltip.Tooltip
import com.dev.kore.components.tooltip.TooltipPositions
import com.dev.kore.components.tooltip.rememberTooltipState
import com.dev.kore.motions.MotionConfig
import com.dev.kore.themes.IndicationType
import com.dev.kore.themes.KoreDefaults
import com.dev.kore.themes.KoreTheme
import com.dev.kore.utilities.extensions.bold
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import com.dev.kore.utilities.modifiers.shimmer
import kotlin.math.roundToInt
import androidx.compose.foundation.layout.widthIn
import com.dev.kore.components.buttonGroup.ButtonGroup
import com.dev.kore.components.buttonGroup.ToggleButtonItem
import com.dev.kore.motions.LocalMotionConfig
import com.dev.kore.motions.EffectCurve
import com.dev.kore.motions.MotionCurve
import com.dev.kore.motions.MotionPreset

@Composable
private fun PresetSelector(preset: MotionPreset, onPreset: (MotionPreset) -> Unit) {
    ButtonGroup {
        MotionPreset.entries.forEachIndexed { index, option ->
            ToggleButtonItem(
                selected = preset == option,
                onClick = { onPreset(option) },
                showSeparator = index != MotionPreset.entries.lastIndex,
            ) {
                Text(option.name, textStyle = KoreTheme.typography.label1)
            }
        }
    }
}

private enum class MotionTier { Quick, Standard, Gentle }

@Composable
private fun TierSelector(tier: MotionTier, onTier: (MotionTier) -> Unit) {
    ButtonGroup {
        MotionTier.entries.forEachIndexed { index, option ->
            ToggleButtonItem(
                selected = tier == option,
                onClick = { onTier(option) },
                showSeparator = index != MotionTier.entries.lastIndex,
            ) {
                Text(option.name, textStyle = KoreTheme.typography.label1)
            }
        }
    }
}

@Composable
private fun LabeledGroup(label: String, content: @Composable () -> Unit) {
    Column(
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        Text(
            label,
            textStyle = KoreTheme.typography.label3.copy(
                color = KoreTheme.colorScheme.onBackGroundVariant,
            ),
        )
        content()
    }
}

// <sample id="motion-usage">
@Composable
fun MotionUsageSample() {
    var preset by remember { mutableStateOf(MotionPreset.Expressive) }
    var tier by remember { mutableStateOf(MotionTier.Standard) }

    CompositionLocalProvider(LocalMotionConfig provides preset.toConfig()) {
        val motion = KoreTheme.motion
        val tierCurve = when (tier) {
            MotionTier.Quick -> motion.spatial.quick
            MotionTier.Standard -> motion.spatial.standard
            MotionTier.Gentle -> motion.spatial.gentle
        }
        val tierEffectCurve = when (tier) {
            MotionTier.Quick -> motion.effects.quick
            MotionTier.Standard -> motion.effects.standard
            MotionTier.Gentle -> motion.spatial.gentle.settled()
        }
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            BoxWithConstraints(
                Modifier
                    .fillMaxWidth()
                    .widthIn(max = 520.dp),
            ) {
                if (maxWidth >= 540.dp) {
                    Row(
                        Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Top,
                    ) {
                        LabeledGroup("Tiers") { TierSelector(tier) { tier = it } }
                        LabeledGroup("Presets") { PresetSelector(preset) { preset = it } }
                    }
                } else {
                    Column(
                        Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.End,
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        LabeledGroup("Tiers") { TierSelector(tier) { tier = it } }
                        LabeledGroup("Presets") { PresetSelector(preset) { preset = it } }
                    }
                }
            }

            Card(
                containerColor = KoreTheme.colorScheme.background,
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 520.dp),
            ) {
                UsageDashboard(tierCurve, tierEffectCurve)
            }
        }
    }
}
// <sample/>

private data class UsageEntry(val name: String, val credits: Int)

private data class UsageColumnData(
    val name: String,
    val progress: Float,
    val usageForProgress: (Float) -> String,
)

private data class UsageTabData(
    val label: String,
    val totalCredits: Int,
    val avgDays: Int,
    val daily: List<Float>,
    val breakdown: List<UsageEntry>,
    val columns: List<UsageColumnData>,
)

private fun dailySeries(count: Int, avg: Float, seed: Int): List<Float> =
    (0 until count).map { i ->
        val wave = ((i * 37 + seed * 13) % 50) / 50f
        avg * (0.72f + wave * 0.62f)
    }

private fun formatInt(value: Int): String =
    value.toString().reversed().chunked(3).joinToString(",").reversed()

private fun percent(part: Int, total: Int): String {
    val tenths = (part * 1000f / total).roundToInt()
    return "${tenths / 10}.${tenths % 10}%"
}

@Composable
fun UsageDashboard(tierCurve: MotionCurve, tierEffectCurve: EffectCurve) {
    var tabIndex by remember { mutableIntStateOf(0) }
    val tabs = remember {
        listOf(
            UsageTabData(
                label = "This month",
                totalCredits = 6889,
                avgDays = 31,
                daily = dailySeries(30, 222f, seed = 1),
                breakdown = listOf(
                    UsageEntry("Chat", 3120),
                    UsageEntry("Search", 1640),
                    UsageEntry("Image", 1180),
                    UsageEntry("API", 949),
                ),
                columns = listOf(
                    UsageColumnData("Seats", 80f) { p -> "${(p / 10f).roundToInt()} of 10" },
                    UsageColumnData("Storage", 58f) { p ->
                        "${((p / 100f * 128f * 10).roundToInt() / 10f)} GB"
                    },
                    UsageColumnData("Projects", 60f) { p ->
                        "${(p / 100f * 20f).roundToInt()} of 20"
                    },
                ),
            ),
            UsageTabData(
                label = "Last month",
                totalCredits = 6124,
                avgDays = 30,
                daily = dailySeries(30, 204f, seed = 2),
                breakdown = listOf(
                    UsageEntry("Chat", 2610),
                    UsageEntry("Search", 1490),
                    UsageEntry("Image", 1210),
                    UsageEntry("API", 814),
                ),
                columns = listOf(
                    UsageColumnData("Seats", 70f) { p -> "${(p / 10f).roundToInt()} of 10" },
                    UsageColumnData("Storage", 52f) { p ->
                        "${((p / 100f * 128f * 10).roundToInt() / 10f)} GB"
                    },
                    UsageColumnData("Projects", 45f) { p ->
                        "${(p / 100f * 20f).roundToInt()} of 20"
                    },
                ),
            ),
            UsageTabData(
                label = "7 days",
                totalCredits = 2130,
                avgDays = 7,
                daily = listOf(280f, 335f, 260f, 360f, 310f, 285f, 300f),
                breakdown = listOf(
                    UsageEntry("Chat", 940),
                    UsageEntry("Search", 520),
                    UsageEntry("Image", 380),
                    UsageEntry("API", 290),
                ),
                columns = listOf(
                    UsageColumnData("Seats", 90f) { p -> "${(p / 10f).roundToInt()} of 10" },
                    UsageColumnData("Storage", 63f) { p ->
                        "${((p / 100f * 128f * 10).roundToInt() / 10f)} GB"
                    },
                    UsageColumnData("Projects", 65f) { p ->
                        "${(p / 100f * 20f).roundToInt()} of 20"
                    },
                ),
            ),
        )
    }
    val data = tabs[tabIndex]
    val animatedTotal by animateFloatAsState(
        targetValue = data.totalCredits.toFloat(),
        animationSpec = tierCurve.spec(),
        label = "totalCredits",
    )
    val maxBreakdown = data.breakdown.maxOf { it.credits }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(KoreTheme.shapes.xs)
            .background(KoreTheme.colorScheme.surfaceBright)
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(
                    "Acme Ai",
                    textStyle = KoreTheme.typography.title2.bold(),
                )
                Text(
                    "pro plan resets in 3 days ",
                    textStyle = KoreTheme.typography.label2.copy(
                        color = KoreTheme.colorScheme.onBackGroundVariant,
                    ),
                )
            }

            Spacer(Modifier.width(12.dp))

            ScrollableTabRow(
                selectedIndex = tabIndex,
            ) {
                tabs.forEachIndexed { index, tab ->
                    Tab(
                        isSelected = tabIndex == index,
                        onClick = { tabIndex = index },
                    ) {
                        Text(tab.label, textStyle = KoreTheme.typography.label2)
                    }
                }
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                textStyle = KoreTheme.typography.display3.bold(),
                text = buildAnnotatedString {
                    append(formatInt(animatedTotal.roundToInt()))

                    withStyle(
                        style = SpanStyle(
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Normal,
                            color = KoreTheme.colorScheme.onBackGroundVariant,
                        ),
                    ) {
                        append(" of 10,000 credits ")
                    }
                },
            )

            Text(
                "${(animatedTotal / 100f).roundToInt() / 10f}%",
                textStyle = KoreTheme.typography.title3.copy(
                    color = KoreTheme.colorScheme.onBackGroundVariant,
                ),
            )
        }

        UsageBreakdownBar(entries = data.breakdown, totalCredits = data.totalCredits, tierEffectCurve = tierEffectCurve)

        Spacer(modifier = Modifier.height(0.dp))
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            data.breakdown.forEach { entry ->
                val rank = data.breakdown.sortedByDescending { it.credits }.indexOf(entry)
                val boxColor = breakdownColor(rank)
                UsageRow(
                    name = entry.name,
                    usage = formatInt(entry.credits),
                    usagePercent = percent(entry.credits, data.totalCredits),
                    boxColor = boxColor,
                    tierCurve = tierCurve,
                    tierEffectCurve = tierEffectCurve,
                )
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                "Per day",
                textStyle = KoreTheme.typography.label2.copy(
                    color = KoreTheme.colorScheme.onBackGroundVariant,
                ),
            )

            Text(
                "Avg ${(animatedTotal / data.avgDays).roundToInt()}/day",
                textStyle = KoreTheme.typography.label1.bold(),
            )
        }

        UsageBarChart(entries = data.daily, tierCurve = tierCurve, tierEffectCurve = tierEffectCurve)

        Spacer(modifier = Modifier.height(4.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            key(tabIndex) {
                data.columns.forEach { column ->
                    UsageColumn(
                        name = column.name,
                        progress = column.progress,
                        usageForProgress = column.usageForProgress,
                        tierCurve = tierCurve,
                    )
                }
            }
        }
    }
}

@Composable
private fun breakdownColor(rank: Int): Color = when (rank) {
    0 -> KoreTheme.colorScheme.primary
    2 -> KoreTheme.colorScheme.primaryContainer
    3 -> KoreTheme.colorScheme.complementary
    else -> KoreTheme.colorScheme.success
}

@Composable
private fun UsageBreakdownBar(
    entries: List<UsageEntry>,
    totalCredits: Int,
    tierEffectCurve: EffectCurve,
    modifier: Modifier = Modifier,
) {
    val motion = KoreTheme.motion
    val scope = rememberCoroutineScope()
    Row(
        modifier = modifier
            .fillMaxWidth()
            //.padding(vertical = 4.dp)
            .height(12.dp)
            .clip(RoundedCornerShape(8.dp)),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        entries.forEachIndexed { index, entry ->
            val rank = entries.sortedByDescending { it.credits }.indexOf(entry)
            val animatable = remember(entry.name) { Animatable(0f) }
            val stagger = motion.staggerStepMillis
            LaunchedEffect(entry.credits, totalCredits) {
                //animatable.snapTo(0f)
               // delay((index * stagger).toLong())
                animatable.animateTo(
                    entry.credits.toFloat() / totalCredits,
                    animationSpec = tierEffectCurve.spec(),
                )
            }
            val fraction = animatable.value
            val tooltipState = rememberTooltipState()
            Tooltip(
                toolTipState = tooltipState,
                modifier = Modifier
                    .weight(fraction.coerceAtLeast(0.001f))
                    .fillMaxHeight(),
                tooltipContent = {
                    Text(
                        "${entry.name} · ${formatInt(entry.credits)} (${percent(entry.credits, totalCredits)})",
                        textStyle = KoreTheme.typography.label2,
                        maxLines = 1,
                    )
                },
            ) {
                Box(
                    Modifier
                        .fillMaxSize()
                        .background(breakdownColor(rank))
                        .clickable {
                            scope.launch { tooltipState.show() }
                        },
                )
            }
            if (index != entries.lastIndex) {
                Spacer(Modifier.width(3.dp))
            }
        }
    }
}

@Composable
private fun UsageBarChart(
    entries: List<Float>,
    tierCurve: MotionCurve,
    tierEffectCurve: EffectCurve,
    modifier: Modifier = Modifier,
) {
    val motion = KoreTheme.motion
    val maxEntry = entries.max()
    val chartMax = maxEntry / motion.enterScale
    var selectedIndex by remember { mutableIntStateOf(entries.indices.maxByOrNull { entries[it] } ?: 0) }
    LaunchedEffect(entries) {
        selectedIndex = entries.indices.maxByOrNull { entries[it] } ?: 0
    }
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(8.dp)) {
        val safeIndex = selectedIndex.coerceIn(entries.indices)
        val selectedValue = entries[safeIndex]
        Text(
            if (entries.size <= 7) {
                "${listOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun")[safeIndex]} · ${selectedValue.roundToInt()} credits"
            } else {
                "Day ${safeIndex + 1} · ${selectedValue.roundToInt()} credits"
            },
            textStyle = KoreTheme.typography.label1.bold(),
        )
        BoxWithConstraints(
            Modifier
                .fillMaxWidth()
                .height(170.dp)
                .pointerInput(entries) {
                    detectTapGestures { offset ->
                        selectedIndex =
                            (offset.x / size.width * entries.size).toInt().coerceIn(entries.indices)
                    }
                }
                .pointerInput(entries) {
                    detectHorizontalDragGestures(
                        onDragStart = { offset ->
                            selectedIndex =
                                (offset.x / size.width * entries.size).toInt().coerceIn(entries.indices)
                        },
                        onHorizontalDrag = { change, _ ->
                            change.consume()
                            selectedIndex =
                                (change.position.x / size.width * entries.size).toInt()
                                    .coerceIn(entries.indices)
                        },
                    )
                }
        ) {
            val chartHeight = maxHeight
            Row(
                modifier = Modifier.fillMaxSize(),
                horizontalArrangement = Arrangement.spacedBy(3.dp),
                verticalAlignment = Alignment.Bottom,
            ) {
                entries.forEachIndexed { index, value ->
                    var display by remember(index) { mutableFloatStateOf(0f) }
                    LaunchedEffect(value) { display = value }
                    val animated by animateFloatAsState(
                        targetValue = display,
                        animationSpec = tierCurve.spec(),
                        label = "bar$index",
                    )
                    val targetColor = when {
                        index == selectedIndex -> KoreTheme.colorScheme.primary
                        value == maxEntry -> KoreTheme.colorScheme.primaryContainer
                        else -> KoreTheme.colorScheme.backGroundVariant.copy(
                            alpha = (value / maxEntry).coerceIn(0.35f, 0.8f),
                        )
                    }
                    val barColor by animateColorAsState(
                        targetValue = targetColor,
                        animationSpec = tierEffectCurve.spec(),
                        label = "barColor$index",
                    )
                    val pulse = remember(index) { Animatable(1f) }
                    val pulseTarget = 1f / motion.enterScale
                    LaunchedEffect(selectedIndex) {
                        if (index == selectedIndex) {
                            pulse.animateTo(
                                pulseTarget,
                                animationSpec = tierCurve.spec(),
                            )
                            pulse.animateTo(
                                1f,
                                animationSpec = tierCurve.spec(),
                            )
                        } else {
                            pulse.animateTo(
                                1f,
                                animationSpec = tierCurve.spec(),
                            )
                        }
                    }
                    Tooltip(
                        toolTipState = rememberTooltipState(),
                        position = TooltipPositions.Top,
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight(),
                        tooltipContent = {
                            Text(
                                if (entries.size <= 7) {
                                    "${listOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun")[index]} · ${value.roundToInt()}"
                                } else {
                                    "Day ${index + 1} · ${value.roundToInt()}"
                                },
                                textStyle = KoreTheme.typography.label2,
                                maxLines = 1,
                            )
                        },
                    ) {
                        Box(
                            Modifier.fillMaxSize(),
                            contentAlignment = Alignment.BottomCenter,
                        ) {
                            Box(
                                Modifier
                                    .fillMaxWidth()
                                    .height(
                                        (chartHeight * (animated / chartMax) * pulse.value)
                                            .coerceAtLeast(2.dp),
                                    )
                                    .clip(RoundedCornerShape(topStart = 4.dp, topEnd = 4.dp))
                                    .background(barColor),
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(4.dp))
        HorizontalSeparator()



    }
}

@Composable
fun RowScope.UsageColumn(
    name: String,
    progress: Float,
    usageForProgress: (Float) -> String,
    tierCurve: MotionCurve,
) {
    val animatable = remember(name) { Animatable(0f) }
    val progressSpec: FiniteAnimationSpec<Float> = tierCurve.spec()
    LaunchedEffect(progress) {
        animatable.animateTo(progress, animationSpec = progressSpec)
    }
    Column(modifier = Modifier.weight(1f)) {
        Text(
            name,
            textStyle = KoreTheme.typography.label3.copy(
                color = KoreTheme.colorScheme.onBackGroundVariant,
            ),
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            usageForProgress(animatable.value),
            textStyle = KoreTheme.typography.label1.bold(),
        )
        Spacer(modifier = Modifier.height(8.dp))

        LinearProgressIndicator(progress = animatable.value)
    }
}

@Composable
fun UsageRow(
    name: String,
    usage: String,
    usagePercent: String,
    boxColor: Color,
    tierCurve: MotionCurve,
    tierEffectCurve: EffectCurve,
) {
    val animatedBoxColor by animateColorAsState(
        targetValue = boxColor,
        animationSpec = tierEffectCurve.spec(),
        label = "usageBox$name",
    )
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier
                .size(18.dp)
                .clip(KoreTheme.shapes.xs)
                .background(color = animatedBoxColor),
        )

        Spacer(modifier = Modifier.width(8.dp))

        Text(name)

        Spacer(modifier = Modifier.weight(1f))
        Row (modifier = Modifier.animateContentSize(animationSpec = tierCurve.spec()), verticalAlignment = Alignment.CenterVertically){
            Text(
                usage,
                textStyle = KoreTheme.typography.label1.bold(),
            )
            Spacer(modifier = Modifier.width(8.dp))

            Text(
                usagePercent,
                textStyle = KoreTheme.typography.label2.copy(
                    color = KoreTheme.colorScheme.onBackGroundVariant,
                ),
            )
        }
    }
}
