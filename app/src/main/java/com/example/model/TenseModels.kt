package com.example.model

enum class SectionCategory(val id: String) {
    INTRODUCTION("introduction"),
    PRESENT("present"),
    PAST("past"),
    FUTURE("future"),
    RULES("rules")
}

enum class FormulaType(
    val englishTitle: String,
    val hindiTitle: String
) {
    AFFIRMATIVE("Affirmative", "सकारात्मक वाक्य"),
    NEGATIVE("Negative", "नकारात्मक वाक्य"),
    INTERROGATIVE("Interrogative", "प्रश्नवाचक वाक्य"),
    INTERROGATIVE_NEGATIVE("Interrogative-Negative", "प्रश्नवाचक-नकारात्मक")
}

data class SectionInfo(
    val category: SectionCategory,
    val englishTitle: String,
    val hindiTitle: String,
    val descriptionHindi: String,
    val lessonCount: Int
)

data class FormulaItem(
    val type: FormulaType,
    val formula: String,
    val hindiNote: String
)

data class ExampleItem(
    val type: FormulaType,
    val hindiSentence: String,
    val englishSentence: String,
    val highlightedWords: List<String>
)

data class QuizQuestion(
    val id: String,
    val questionHindi: String,
    val questionEnglish: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanationHindi: String
)

data class TenseSubTypeNode(
    val nameEnglish: String,
    val nameHindi: String,
    val sampleEnglish: String,
    val sampleHindi: String
)

data class TenseMainBranch(
    val category: SectionCategory,
    val nameEnglish: String,
    val nameHindi: String,
    val timeHintHindi: String,
    val subTypes: List<TenseSubTypeNode>
)

data class TenseChartRow(
    val category: SectionCategory,
    val tenseName: String,
    val tenseHindi: String,
    val pehchanHindi: String,
    val helpingVerb: String,
    val mainVerb: String,
    val exampleEnglish: String,
    val exampleHindi: String
)

data class GrammarRuleItem(
    val ruleNumber: Int,
    val titleHindi: String,
    val explanationHindi: String,
    val patternHighlight: String,
    val examples: List<Pair<String, String>>
)

sealed interface LessonContent {
    data class IntroTreeContent(
        val definitionTitleHindi: String,
        val definitionBodyHindi: String,
        val keyPointHindi: String,
        val branches: List<TenseMainBranch>
    ) : LessonContent

    data class TenseChartContent(
        val introNoteHindi: String,
        val rows: List<TenseChartRow>
    ) : LessonContent

    data class TenseLessonContent(
        val pehchanHindi: String,
        val pehchanExamplesHindi: List<String>,
        val helpingVerbSummary: String,
        val mainVerbSummary: String,
        val usageTipHindi: String,
        val formulas: List<FormulaItem>,
        val examples: List<ExampleItem>,
        val quiz: List<QuizQuestion>
    ) : LessonContent

    data class RulesLessonContent(
        val introHindi: String,
        val rules: List<GrammarRuleItem>,
        val summaryTipHindi: String,
        val quiz: List<QuizQuestion>
    ) : LessonContent
}

data class Lesson(
    val id: String,
    val numberInSection: Int,
    val category: SectionCategory,
    val englishTitle: String,
    val hindiTitle: String,
    val shortSummaryHindi: String,
    val content: LessonContent
)
