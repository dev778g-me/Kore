package com.dev.themebuilder.ui.view.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.dev.kore.components.card.Card
import com.dev.kore.components.tabRow.Tab
import com.dev.kore.components.tabRow.TabRow
import com.dev.kore.components.text.Text
import com.dev.kore.themes.KoreTheme
import com.dev.themebuilder.ui.showcase.AllShowCase
import com.dev.themebuilder.ui.view.components.CustomizeColumn
import com.dev.themebuilder.ui.view.components.MotionPreviewCard
import com.dev.themebuilder.ui.view.components.PhoneScreen
import com.dev.themebuilder.ui.viewmodel.ThemeViewModel

private enum class CreateSection(val label: String) {
    Customize("Customize"),
    Preview("Preview"),
    Components("Components"),
}

private val rightSections = listOf(CreateSection.Preview, CreateSection.Components)

@Composable
fun ThemeCreationScreen(
    modifier: Modifier = Modifier,
    viewModel: ThemeViewModel,
) {
    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        val compact = maxWidth < 720.dp
        val expanded = maxWidth >= 1360.dp
        val contentPadding = if (compact) 12.dp else 16.dp

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(contentPadding)
        ) {
            when {
                compact -> CompactCreateLayout(viewModel)
                expanded -> ExpandedCreateLayout(viewModel)
                else -> MediumCreateLayout(viewModel)
            }
        }
    }
}

@Composable
private fun CompactCreateLayout(viewModel: ThemeViewModel) {
    var selected by remember { mutableStateOf(CreateSection.Customize) }

    Column(modifier = Modifier.fillMaxSize()) {
        CreateSectionTabs(
            sections = CreateSection.entries,
            selected = selected,
            onSelected = { selected = it },
        )
        Spacer(Modifier.height(12.dp))
        Box(modifier = Modifier.weight(1f).fillMaxWidth()) {
            when (selected) {
                CreateSection.Customize -> CustomizePane(viewModel, Modifier.fillMaxSize())
                CreateSection.Preview -> PreviewPane(viewModel, Modifier.fillMaxSize())
                CreateSection.Components -> ComponentsPane(Modifier.fillMaxSize())
            }
        }
    }
}

@Composable
private fun MediumCreateLayout(viewModel: ThemeViewModel) {
    var selected by remember { mutableStateOf(CreateSection.Preview) }

    Row(
        modifier = Modifier.fillMaxSize(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        CustomizePane(
            viewModel = viewModel,
            modifier = Modifier.width(300.dp).fillMaxHeight(),
        )
        Column(modifier = Modifier.weight(1f).fillMaxHeight()) {
            CreateSectionTabs(
                sections = rightSections,
                selected = selected,
                onSelected = { selected = it },
            )
            Spacer(Modifier.height(12.dp))
            Box(modifier = Modifier.weight(1f).fillMaxWidth()) {
                when (selected) {
                    CreateSection.Preview -> PreviewPane(viewModel, Modifier.fillMaxSize())
                    CreateSection.Components -> ComponentsPane(Modifier.fillMaxSize())
                    CreateSection.Customize -> Unit
                }
            }
        }
    }
}

@Composable
private fun ExpandedCreateLayout(viewModel: ThemeViewModel) {
    Row(
        modifier = Modifier.fillMaxSize(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        CustomizePane(
            viewModel = viewModel,
            modifier = Modifier.width(300.dp).fillMaxHeight(),
        )
        PreviewPane(
            viewModel = viewModel,
            modifier = Modifier.width(380.dp).fillMaxHeight(),
        )
        ComponentsPane(
            modifier = Modifier.weight(1f).fillMaxHeight(),
        )
    }
}

@Composable
private fun CreateSectionTabs(
    sections: List<CreateSection>,
    selected: CreateSection,
    onSelected: (CreateSection) -> Unit,
    modifier: Modifier = Modifier,
) {
    BoxWithConstraints(modifier = modifier.fillMaxWidth()) {
        val smallTabs = maxWidth < 360.dp

        TabRow(
            selectedIndex = sections.indexOf(selected),
            modifier = Modifier.fillMaxWidth(),
            contentPadding = PaddingValues(4.dp),
        ) {
            sections.forEach { section ->
                Tab(
                    isSelected = section == selected,
                    onClick = { onSelected(section) },
                    contentPadding = PaddingValues(
                        horizontal = if (smallTabs) 6.dp else 12.dp,
                        vertical = 4.dp,
                    ),
                    content = {
                        Text(
                            text = section.label,
                            textStyle = if (smallTabs) {
                                KoreTheme.typography.label2
                            } else {
                                KoreTheme.typography.title3
                            },
                        )
                    },
                )
            }
        }
    }
}

@Composable
private fun CustomizePane(
    viewModel: ThemeViewModel,
    modifier: Modifier = Modifier,
) {
    Card(
        modifier = modifier.fillMaxSize(),
        contentPaddingValues = PaddingValues(0.dp),
    ) {
        CustomizeColumn(
            modifier = Modifier.fillMaxSize(),
            viewModel = viewModel,
        )
    }
}

@Composable
private fun PreviewPane(
    viewModel: ThemeViewModel,
    modifier: Modifier = Modifier,
) {
    val motionPreset by viewModel.currentMotionPreset.collectAsStateWithLifecycle()
    Card(
        modifier = modifier.fillMaxSize(),
        contentPaddingValues = PaddingValues(12.dp),
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            PhoneScreen(
                modifier = Modifier.weight(1f).fillMaxWidth(),
            )

        }
    }
}

@Composable
private fun ComponentsPane(
    modifier: Modifier = Modifier,
) {
    AllShowCase(modifier = modifier.fillMaxSize())
}
