package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.CurriculumRepository
import com.example.data.UserPreferencesRepository
import com.example.model.Lesson
import com.example.model.SectionCategory
import com.example.model.SectionInfo
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class TensesUiState(
    val sections: List<SectionInfo> = CurriculumRepository.sections,
    val allLessons: List<Lesson> = CurriculumRepository.allLessons,
    val completedLessonIds: Set<String> = emptySet(),
    val isDarkMode: Boolean = false,
    val selectedQuizOptions: Map<String, Int> = emptyMap()
) {
    val totalLessons: Int get() = allLessons.size
    val completedCount: Int get() = completedLessonIds.count { id -> allLessons.any { it.id == id } }
    val overallProgress: Float
        get() = if (totalLessons == 0) 0f else completedCount.toFloat() / totalLessons.toFloat()

    fun completedCountForSection(category: SectionCategory): Int {
        return allLessons.count { it.category == category && it.id in completedLessonIds }
    }
}

class TensesViewModel(application: Application) : AndroidViewModel(application) {

    private val prefsRepository = UserPreferencesRepository(application.applicationContext)
    private val quizSelections = MutableStateFlow<Map<String, Int>>(emptyMap())

    val uiState: StateFlow<TensesUiState> = combine(
        prefsRepository.completedLessons,
        prefsRepository.isDarkMode,
        quizSelections
    ) { completed, darkMode, quizzes ->
        TensesUiState(
            completedLessonIds = completed,
            isDarkMode = darkMode,
            selectedQuizOptions = quizzes
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = TensesUiState()
    )

    fun toggleLessonCompleted(lessonId: String) {
        viewModelScope.launch {
            prefsRepository.toggleLessonCompleted(lessonId)
        }
    }

    fun toggleDarkMode() {
        val nextValue = !uiState.value.isDarkMode
        viewModelScope.launch {
            prefsRepository.setDarkMode(nextValue)
        }
    }

    fun selectQuizOption(questionId: String, optionIndex: Int) {
        quizSelections.update { current ->
            current + (questionId to optionIndex)
        }
    }
}
