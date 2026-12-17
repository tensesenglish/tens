package com.example.ui.navigation

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LessonDetailScreen
import com.example.ui.screens.SectionDetailScreen
import com.example.viewmodel.TensesUiState

object Routes {
    const val HOME = "home"
    const val SECTION = "section/{sectionId}"
    const val LESSON = "lesson/{lessonId}"

    fun section(sectionId: String): String = "section/$sectionId"
    fun lesson(lessonId: String): String = "lesson/$lessonId"
}

@Composable
fun AppNavigation(
    uiState: TensesUiState,
    onToggleDarkMode: () -> Unit,
    onToggleLessonCompleted: (String) -> Unit,
    onSelectQuizOption: (String, Int) -> Unit
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.HOME,
        enterTransition = {
            slideIntoContainer(
                towards = AnimatedContentTransitionScope.SlideDirection.Start,
                animationSpec = tween(260)
            ) + fadeIn(animationSpec = tween(260))
        },
        exitTransition = {
            fadeOut(animationSpec = tween(200))
        },
        popEnterTransition = {
            slideIntoContainer(
                towards = AnimatedContentTransitionScope.SlideDirection.End,
                animationSpec = tween(260)
            ) + fadeIn(animationSpec = tween(260))
        },
        popExitTransition = {
            fadeOut(animationSpec = tween(200))
        }
    ) {
        composable(Routes.HOME) {
            HomeScreen(
                uiState = uiState,
                onSectionClick = { category ->
                    navController.navigate(Routes.section(category.id))
                },
                onOpenMasterChart = {
                    navController.navigate(Routes.lesson("intro_chart"))
                },
                onToggleDarkMode = onToggleDarkMode
            )
        }

        composable(
            route = Routes.SECTION,
            arguments = listOf(navArgument("sectionId") { type = NavType.StringType })
        ) { backStackEntry ->
            val sectionId = backStackEntry.arguments?.getString("sectionId") ?: "introduction"
            SectionDetailScreen(
                sectionId = sectionId,
                uiState = uiState,
                onBack = { navController.popBackStack() },
                onLessonClick = { lessonId ->
                    navController.navigate(Routes.lesson(lessonId))
                },
                onToggleDarkMode = onToggleDarkMode
            )
        }

        composable(
            route = Routes.LESSON,
            arguments = listOf(navArgument("lessonId") { type = NavType.StringType })
        ) { backStackEntry ->
            val lessonId = backStackEntry.arguments?.getString("lessonId") ?: "intro_tenses"
            LessonDetailScreen(
                lessonId = lessonId,
                uiState = uiState,
                onBack = { navController.popBackStack() },
                onNavigateToLesson = { nextId ->
                    navController.navigate(Routes.lesson(nextId)) {
                        popUpTo(Routes.LESSON) { inclusive = true }
                    }
                },
                onToggleCompleted = onToggleLessonCompleted,
                onSelectQuizOption = onSelectQuizOption,
                onToggleDarkMode = onToggleDarkMode
            )
        }
    }
}
