package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import com.example.model.ExampleItem
import com.example.model.FormulaItem
import com.example.model.FormulaType
import com.example.model.LessonContent
import com.example.model.QuizQuestion
import com.example.model.SectionCategory
import com.example.ui.theme.DevanagariFontFamily
import com.example.ui.theme.PoppinsFontFamily
import com.example.ui.theme.QuizCorrect
import com.example.ui.theme.QuizWrong
import com.example.ui.theme.SectionPalette
import com.example.ui.theme.formulaPalette
import com.example.ui.theme.sectionPalette

@Composable
fun IntroTreeSection(
    content: LessonContent.IntroTreeContent,
    palette: SectionPalette,
    isDark: Boolean
) {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        // Definition Card
        Card(
            shape = MaterialTheme.shapes.large,
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.6f))
        ) {
            Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(palette.container),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Lightbulb,
                            contentDescription = null,
                            tint = palette.primary,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    Text(
                        text = content.definitionTitleHindi,
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontFamily = DevanagariFontFamily,
                            fontWeight = FontWeight.Bold
                        ),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
                Text(
                    text = content.definitionBodyHindi,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Surface(
                    shape = MaterialTheme.shapes.small,
                    color = palette.container
                ) {
                    Text(
                        text = content.keyPointHindi,
                        style = MaterialTheme.typography.labelLarge.copy(fontFamily = DevanagariFontFamily),
                        color = palette.onContainer,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                    )
                }
            }
        }

        // Visual Tree Diagram
        Text(
            text = "Tense Tree Diagram • टेंस का वर्गीकरण",
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.onBackground
        )

        // Root Node
        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = palette.primary,
                shadowElevation = 4.dp
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = 24.dp, vertical = 12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "TENSE (काल / समय)",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = Color.White
                    )
                    Text(
                        text = "3 Main Types • 12 Sub-Tenses",
                        style = MaterialTheme.typography.labelMedium,
                        color = Color.White.copy(alpha = 0.88f)
                    )
                }
            }
        }

        // 3 Main Branches connected visually
        content.branches.forEach { branch ->
            val branchPalette = sectionPalette(branch.category, isDark)
            Card(
                shape = MaterialTheme.shapes.large,
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.5.dp, branchPalette.primary.copy(alpha = 0.45f))
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = branch.nameEnglish,
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                color = branchPalette.primary
                            )
                            Text(
                                text = branch.nameHindi,
                                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = branchPalette.container
                        ) {
                            Text(
                                text = branch.timeHintHindi,
                                style = MaterialTheme.typography.labelSmall.copy(fontFamily = DevanagariFontFamily),
                                color = branchPalette.onContainer,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                            )
                        }
                    }

                    // 4 Subdivisions inside the branch with vertical connector line
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 6.dp)
                            .border(
                                width = 0.dp,
                                color = Color.Transparent
                            ),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        branch.subTypes.forEachIndexed { idx, sub ->
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(26.dp)
                                        .clip(CircleShape)
                                        .background(branchPalette.container),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = "${idx + 1}",
                                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                        color = branchPalette.primary
                                    )
                                }
                                Surface(
                                    modifier = Modifier.weight(1f),
                                    shape = MaterialTheme.shapes.small,
                                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f)
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                text = sub.nameEnglish,
                                                style = MaterialTheme.typography.labelLarge,
                                                color = MaterialTheme.colorScheme.onSurface
                                            )
                                            Text(
                                                text = sub.nameHindi,
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                        Column(horizontalAlignment = Alignment.End) {
                                            Text(
                                                text = sub.sampleEnglish,
                                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                                                color = branchPalette.primary
                                            )
                                            Text(
                                                text = sub.sampleHindi,
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun MasterTenseChartSection(
    content: LessonContent.TenseChartContent,
    isDark: Boolean
) {
    var selectedFilter by remember { mutableStateOf<SectionCategory?>(null) }
    val filteredRows = remember(selectedFilter, content.rows) {
        if (selectedFilter == null) content.rows else content.rows.filter { it.category == selectedFilter }
    }

    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Text(
            text = content.introNoteHindi,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        // Filter Chips
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            val filters = listOf(
                null to "All (12)",
                SectionCategory.PRESENT to "Present (4)",
                SectionCategory.PAST to "Past (4)",
                SectionCategory.FUTURE to "Future (4)"
            )
            filters.forEach { (cat, label) ->
                val selected = selectedFilter == cat
                FilterChip(
                    selected = selected,
                    onClick = { selectedFilter = cat },
                    label = {
                        Text(
                            text = label,
                            style = MaterialTheme.typography.labelLarge
                        )
                    },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = if (cat == null) {
                            MaterialTheme.colorScheme.primary
                        } else {
                            sectionPalette(cat, isDark).primary
                        },
                        selectedLabelColor = Color.White
                    )
                )
            }
        }

        // Scrollable Master Table
        Card(
            shape = MaterialTheme.shapes.large,
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
        ) {
            Row(modifier = Modifier.horizontalScroll(rememberScrollState())) {
                Column {
                    // Table Header
                    Row(
                        modifier = Modifier
                            .background(MaterialTheme.colorScheme.primary)
                            .padding(vertical = 12.dp, horizontal = 12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        ChartHeaderCell("Tense (काल)", 175)
                        ChartHeaderCell("पहचान (Hindi ID)", 165)
                        ChartHeaderCell("Helping Verb", 160)
                        ChartHeaderCell("Main Verb", 150)
                        ChartHeaderCell("उदाहरण (Example)", 230)
                    }

                    filteredRows.forEachIndexed { index, row ->
                        val rowPalette = sectionPalette(row.category, isDark)
                        val rowBg = if (index % 2 == 0) {
                            rowPalette.container.copy(alpha = 0.42f)
                        } else {
                            MaterialTheme.colorScheme.surface
                        }
                        Row(
                            modifier = Modifier
                                .background(rowBg)
                                .padding(vertical = 12.dp, horizontal = 12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.width(175.dp).padding(end = 8.dp)) {
                                Text(
                                    text = row.tenseName,
                                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                    color = rowPalette.primary
                                )
                                Text(
                                    text = row.tenseHindi,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Text(
                                text = row.pehchanHindi,
                                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.width(165.dp).padding(end = 8.dp)
                            )
                            Text(
                                text = row.helpingVerb,
                                style = MaterialTheme.typography.labelMedium.copy(fontFamily = PoppinsFontFamily),
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.width(160.dp).padding(end = 8.dp)
                            )
                            Text(
                                text = row.mainVerb,
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontFamily = PoppinsFontFamily,
                                    fontWeight = FontWeight.SemiBold
                                ),
                                color = rowPalette.primary,
                                modifier = Modifier.width(150.dp).padding(end = 8.dp)
                            )
                            Column(modifier = Modifier.width(230.dp)) {
                                Text(
                                    text = row.exampleEnglish,
                                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = row.exampleHindi,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        if (index < filteredRows.lastIndex) {
                            HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.45f))
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ChartHeaderCell(text: String, widthDp: Int) {
    Text(
        text = text,
        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
        color = Color.White,
        modifier = Modifier.width(widthDp.dp).padding(end = 8.dp)
    )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun TenseLessonSection(
    content: LessonContent.TenseLessonContent,
    palette: SectionPalette,
    isDark: Boolean,
    selectedQuizOptions: Map<String, Int>,
    onSelectQuizOption: (String, Int) -> Unit
) {
    var selectedExampleFilter by remember { mutableStateOf<FormulaType?>(null) }

    Column(verticalArrangement = Arrangement.spacedBy(18.dp)) {
        // 1. Pehchan Spotlight Card
        Card(
            shape = MaterialTheme.shapes.large,
            colors = CardDefaults.cardColors(containerColor = palette.container),
            border = BorderStroke(1.dp, palette.primary.copy(alpha = 0.35f))
        ) {
            Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Icon(
                        imageVector = Icons.Rounded.AutoAwesome,
                        contentDescription = null,
                        tint = palette.primary,
                        modifier = Modifier.size(20.dp)
                    )
                    Text(
                        text = "पहचान (How to Identify)",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontFamily = DevanagariFontFamily,
                            fontWeight = FontWeight.Bold
                        ),
                        color = palette.onContainer
                    )
                }
                Text(
                    text = content.pehchanHindi,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    content.pehchanExamplesHindi.forEach { ending ->
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = palette.primary
                        ) {
                            Text(
                                text = ending,
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontFamily = DevanagariFontFamily,
                                    fontWeight = FontWeight.Bold
                                ),
                                color = Color.White,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                            )
                        }
                    }
                }
            }
        }

        // Quick Verb Summary Row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            VerbSummaryCard(
                modifier = Modifier.weight(1f),
                title = "Helping Verb",
                value = content.helpingVerbSummary,
                accent = palette.primary
            )
            VerbSummaryCard(
                modifier = Modifier.weight(1f),
                title = "Main Verb Form",
                value = content.mainVerbSummary,
                accent = palette.secondary
            )
        }

        // Usage Tip Banner
        Surface(
            shape = MaterialTheme.shapes.medium,
            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.6f))
        ) {
            Row(
                modifier = Modifier.padding(14.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.Top
            ) {
                Icon(
                    imageVector = Icons.Rounded.Lightbulb,
                    contentDescription = null,
                    tint = palette.primary,
                    modifier = Modifier.size(20.dp)
                )
                Text(
                    text = content.usageTipHindi,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }

        // 2. Color-Coded Formula / Structure Cards
        SectionHeading(
            title = "Formulas & Structure • वाक्य रचना",
            accent = palette.primary
        )

        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            content.formulas.forEach { formulaItem ->
                FormulaCard(item = formulaItem, isDark = isDark)
            }
        }

        // 3. Bilingual Examples with Bolded Verbs
        SectionHeading(
            title = "Examples • महत्वपूर्ण उदाहरण",
            accent = palette.primary
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FilterChip(
                selected = selectedExampleFilter == null,
                onClick = { selectedExampleFilter = null },
                label = { Text("All (${content.examples.size})") }
            )
            FormulaType.entries.forEach { type ->
                val fPalette = formulaPalette(type, isDark)
                FilterChip(
                    selected = selectedExampleFilter == type,
                    onClick = { selectedExampleFilter = type },
                    label = { Text(type.englishTitle) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = fPalette.accent,
                        selectedLabelColor = Color.White
                    )
                )
            }
        }

        val visibleExamples = remember(selectedExampleFilter, content.examples) {
            if (selectedExampleFilter == null) content.examples
            else content.examples.filter { it.type == selectedExampleFilter }
        }

        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            visibleExamples.forEach { example ->
                ExampleSentenceCard(example = example, isDark = isDark)
            }
        }

        // 4. Quick Quiz / Practice
        QuizSection(
            questions = content.quiz,
            accent = palette.primary,
            selectedQuizOptions = selectedQuizOptions,
            onSelectQuizOption = onSelectQuizOption
        )
    }
}

@Composable
private fun VerbSummaryCard(
    modifier: Modifier = Modifier,
    title: String,
    value: String,
    accent: Color
) {
    Card(
        modifier = modifier,
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.7f))
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(
                text = title,
                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                color = accent
            )
            Text(
                text = value,
                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
private fun FormulaCard(item: FormulaItem, isDark: Boolean) {
    val fPalette = formulaPalette(item.type, isDark)
    Card(
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = fPalette.background),
        border = BorderStroke(1.2.dp, fPalette.accent.copy(alpha = 0.45f))
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = fPalette.accent
                ) {
                    Text(
                        text = item.type.englishTitle,
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                        color = Color.White,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
                Text(
                    text = item.type.hindiTitle,
                    style = MaterialTheme.typography.labelMedium.copy(fontFamily = DevanagariFontFamily),
                    color = fPalette.accent
                )
            }

            Surface(
                shape = RoundedCornerShape(10.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, fPalette.accent.copy(alpha = 0.25f))
            ) {
                Text(
                    text = item.formula,
                    style = MaterialTheme.typography.titleSmall.copy(
                        fontFamily = PoppinsFontFamily,
                        fontWeight = FontWeight.Bold
                    ),
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 10.dp)
                )
            }

            Text(
                text = item.hindiNote,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun ExampleSentenceCard(example: ExampleItem, isDark: Boolean) {
    val fPalette = formulaPalette(example.type, isDark)
    val annotatedEnglish = remember(example.englishSentence, example.highlightedWords, fPalette.accent) {
        buildHighlightedSentence(
            sentence = example.englishSentence,
            highlights = example.highlightedWords,
            highlightColor = fPalette.accent
        )
    }

    Card(
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.65f))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.Top
        ) {
            Box(
                modifier = Modifier
                    .padding(top = 4.dp)
                    .size(10.dp)
                    .clip(CircleShape)
                    .background(fPalette.accent)
            )
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = example.type.hindiTitle,
                    style = MaterialTheme.typography.labelSmall.copy(fontFamily = DevanagariFontFamily),
                    color = fPalette.accent
                )
                Text(
                    text = example.hindiSentence,
                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = annotatedEnglish,
                    style = MaterialTheme.typography.bodyLarge.copy(fontFamily = PoppinsFontFamily),
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }
}

private fun buildHighlightedSentence(
    sentence: String,
    highlights: List<String>,
    highlightColor: Color
): AnnotatedString {
    if (highlights.isEmpty()) return AnnotatedString(sentence)
    return buildAnnotatedString {
        var currentIndex = 0
        val matches = mutableListOf<IntRange>()
        highlights.forEach { target ->
            if (target.isNotBlank()) {
                val foundIndex = sentence.indexOf(target, startIndex = 0, ignoreCase = false)
                if (foundIndex >= 0) {
                    matches.add(foundIndex until (foundIndex + target.length))
                }
            }
        }
        val sortedMatches = matches.sortedBy { it.first }
        for (range in sortedMatches) {
            if (range.first >= currentIndex) {
                append(sentence.substring(currentIndex, range.first))
                withStyle(
                    SpanStyle(
                        fontWeight = FontWeight.Bold,
                        color = highlightColor
                    )
                ) {
                    append(sentence.substring(range.first, range.last + 1))
                }
                currentIndex = range.last + 1
            }
        }
        if (currentIndex < sentence.length) {
            append(sentence.substring(currentIndex))
        }
    }
}

@Composable
fun RulesLessonSection(
    content: LessonContent.RulesLessonContent,
    palette: SectionPalette,
    selectedQuizOptions: Map<String, Int>,
    onSelectQuizOption: (String, Int) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Card(
            shape = MaterialTheme.shapes.large,
            colors = CardDefaults.cardColors(containerColor = palette.container),
            border = BorderStroke(1.dp, palette.primary.copy(alpha = 0.35f))
        ) {
            Text(
                text = content.introHindi,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.padding(16.dp)
            )
        }

        content.rules.forEach { rule ->
            Card(
                shape = MaterialTheme.shapes.large,
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.7f))
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(32.dp)
                                .clip(CircleShape)
                                .background(
                                    Brush.linearGradient(listOf(palette.primary, palette.secondary))
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "${rule.ruleNumber}",
                                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                color = Color.White
                            )
                        }
                        Text(
                            text = rule.titleHindi,
                            style = MaterialTheme.typography.titleSmall.copy(
                                fontFamily = DevanagariFontFamily,
                                fontWeight = FontWeight.Bold
                            ),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }

                    Text(
                        text = rule.explanationHindi,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = palette.container
                    ) {
                        Text(
                            text = rule.patternHighlight,
                            style = MaterialTheme.typography.labelLarge.copy(
                                fontFamily = PoppinsFontFamily,
                                fontWeight = FontWeight.Bold
                            ),
                            color = palette.onContainer,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp, vertical = 8.dp)
                        )
                    }

                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        rule.examples.forEach { (transformation, sentence) ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f))
                                    .padding(horizontal = 12.dp, vertical = 8.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = transformation,
                                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                    color = palette.primary
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = sentence,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    }
                }
            }
        }

        Surface(
            shape = MaterialTheme.shapes.medium,
            color = palette.container,
            border = BorderStroke(1.dp, palette.primary.copy(alpha = 0.3f))
        ) {
            Row(
                modifier = Modifier.padding(14.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.Top
            ) {
                Icon(
                    imageVector = Icons.Rounded.Lightbulb,
                    contentDescription = null,
                    tint = palette.primary,
                    modifier = Modifier.size(20.dp)
                )
                Text(
                    text = content.summaryTipHindi,
                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                    color = palette.onContainer
                )
            }
        }

        QuizSection(
            questions = content.quiz,
            accent = palette.primary,
            selectedQuizOptions = selectedQuizOptions,
            onSelectQuizOption = onSelectQuizOption
        )
    }
}

@Composable
fun QuizSection(
    questions: List<QuizQuestion>,
    accent: Color,
    selectedQuizOptions: Map<String, Int>,
    onSelectQuizOption: (String, Int) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Icon(
                imageVector = Icons.Rounded.Quiz,
                contentDescription = null,
                tint = accent,
                modifier = Modifier.size(22.dp)
            )
            Text(
                text = "Quick Quiz • अभ्यास प्रश्न",
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onBackground
            )
        }

        questions.forEachIndexed { qIndex, question ->
            val selectedIndex = selectedQuizOptions[question.id]
            val isAnswered = selectedIndex != null
            val isCorrect = selectedIndex == question.correctIndex

            Card(
                shape = MaterialTheme.shapes.large,
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(
                    width = 1.2.dp,
                    color = when {
                        !isAnswered -> MaterialTheme.colorScheme.outline
                        isCorrect -> QuizCorrect
                        else -> QuizWrong
                    }
                )
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = "Q${qIndex + 1}. ${question.questionHindi}",
                        style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.SemiBold),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = question.questionEnglish,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        question.options.forEachIndexed { optIndex, optionText ->
                            val isSelected = selectedIndex == optIndex
                            val isOptionCorrect = optIndex == question.correctIndex

                            val borderColor = when {
                                !isAnswered -> MaterialTheme.colorScheme.outline
                                isOptionCorrect -> QuizCorrect
                                isSelected -> QuizWrong
                                else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
                            }
                            val bgColor = when {
                                !isAnswered -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)
                                isOptionCorrect -> QuizCorrect.copy(alpha = 0.14f)
                                isSelected -> QuizWrong.copy(alpha = 0.14f)
                                else -> MaterialTheme.colorScheme.surface
                            }

                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .heightIn(min = 48.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .clickable { onSelectQuizOption(question.id, optIndex) }
                                    .testTag("quiz_option_${question.id}_$optIndex"),
                                shape = RoundedCornerShape(12.dp),
                                color = bgColor,
                                border = BorderStroke(1.dp, borderColor)
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 14.dp, vertical = 12.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = optionText,
                                        style = MaterialTheme.typography.bodyMedium.copy(
                                            fontFamily = PoppinsFontFamily,
                                            fontWeight = if (isSelected || (isAnswered && isOptionCorrect)) {
                                                FontWeight.Bold
                                            } else {
                                                FontWeight.Normal
                                            }
                                        ),
                                        color = MaterialTheme.colorScheme.onSurface,
                                        modifier = Modifier.weight(1f)
                                    )
                                    if (isAnswered && isOptionCorrect) {
                                        Icon(
                                            imageVector = Icons.Rounded.CheckCircle,
                                            contentDescription = "Correct option",
                                            tint = QuizCorrect,
                                            modifier = Modifier.size(20.dp)
                                        )
                                    } else if (isAnswered && isSelected) {
                                        Icon(
                                            imageVector = Icons.Rounded.Close,
                                            contentDescription = "Incorrect option",
                                            tint = QuizWrong,
                                            modifier = Modifier.size(20.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }

                    AnimatedVisibility(visible = isAnswered) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = if (isCorrect) QuizCorrect.copy(alpha = 0.12f) else QuizWrong.copy(alpha = 0.12f)
                        ) {
                            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(
                                    text = if (isCorrect) "सही जवाब! (Correct)" else "फिर से प्रयास करें (Incorrect)",
                                    style = MaterialTheme.typography.labelLarge.copy(
                                        fontFamily = DevanagariFontFamily,
                                        fontWeight = FontWeight.Bold
                                    ),
                                    color = if (isCorrect) QuizCorrect else QuizWrong
                                )
                                Text(
                                    text = question.explanationHindi,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SectionHeading(title: String, accent: Color) {
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Box(
            modifier = Modifier
                .width(4.dp)
                .height(22.dp)
                .clip(RoundedCornerShape(4.dp))
                .background(accent)
        )
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.onBackground
        )
    }
}
