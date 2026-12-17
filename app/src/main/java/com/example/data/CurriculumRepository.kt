package com.example.data

import com.example.model.Lesson
import com.example.model.SectionCategory
import com.example.model.SectionInfo

object CurriculumRepository {

    val sections: List<SectionInfo> = CurriculumPart1.sections

    val allLessons: List<Lesson> =
        CurriculumPart1.introLessons +
            CurriculumPresent.lessons +
            CurriculumPast.lessons +
            CurriculumFuture.lessons +
            CurriculumPart1.rulesLessons

    val totalLessonCount: Int
        get() = allLessons.size

    fun getSection(category: SectionCategory): SectionInfo {
        return sections.first { it.category == category }
    }

    fun getSectionById(sectionId: String): SectionInfo {
        val category = SectionCategory.entries.firstOrNull { it.id == sectionId }
            ?: SectionCategory.INTRODUCTION
        return getSection(category)
    }

    fun getLessonsForSection(category: SectionCategory): List<Lesson> {
        return allLessons.filter { it.category == category }
    }

    fun getLessonById(lessonId: String): Lesson? {
        return allLessons.firstOrNull { it.id == lessonId }
    }

    fun getNextLesson(currentLessonId: String): Lesson? {
        val index = allLessons.indexOfFirst { it.id == currentLessonId }
        return if (index in 0 until allLessons.lastIndex) allLessons[index + 1] else null
    }
}
