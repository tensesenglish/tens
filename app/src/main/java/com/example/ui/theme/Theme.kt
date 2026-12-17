package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.model.FormulaType
import com.example.model.SectionCategory

private val LightColorScheme = lightColorScheme(
    primary = BrandIndigo,
    onPrimary = Color.White,
    primaryContainer = IntroContainerLight,
    onPrimaryContainer = IntroPrimary,
    secondary = BrandTeal,
    onSecondary = Color.White,
    secondaryContainer = PresentContainerLight,
    onSecondaryContainer = PresentPrimary,
    tertiary = BrandAmber,
    onTertiary = Color.White,
    background = LightBackground,
    onBackground = LightOnBackground,
    surface = LightSurface,
    onSurface = LightOnSurface,
    surfaceVariant = LightSurfaceVariant,
    onSurfaceVariant = LightOnSurfaceVariant,
    outline = LightOutline
)

private val DarkColorScheme = darkColorScheme(
    primary = BrandIndigoLight,
    onPrimary = Color.White,
    primaryContainer = IntroContainerDark,
    onPrimaryContainer = Color(0xFFBAC8FF),
    secondary = PresentSecondary,
    onSecondary = Color.White,
    secondaryContainer = PresentContainerDark,
    onSecondaryContainer = Color(0xFF96F2D7),
    tertiary = BrandAmber,
    onTertiary = Color(0xFF1A1200),
    background = DarkBackground,
    onBackground = DarkOnBackground,
    surface = DarkSurface,
    onSurface = DarkOnSurface,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = DarkOnSurfaceVariant,
    outline = DarkOutline
)

val AppShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Immutable
data class SectionPalette(
    val primary: Color,
    val secondary: Color,
    val container: Color,
    val onContainer: Color
)

@Immutable
data class FormulaPalette(
    val accent: Color,
    val background: Color
)

fun sectionPalette(category: SectionCategory, isDark: Boolean): SectionPalette {
    return when (category) {
        SectionCategory.INTRODUCTION -> SectionPalette(
            primary = IntroPrimary,
            secondary = IntroSecondary,
            container = if (isDark) IntroContainerDark else IntroContainerLight,
            onContainer = if (isDark) Color(0xFFBAC8FF) else IntroPrimary
        )
        SectionCategory.PRESENT -> SectionPalette(
            primary = PresentPrimary,
            secondary = PresentSecondary,
            container = if (isDark) PresentContainerDark else PresentContainerLight,
            onContainer = if (isDark) Color(0xFF96F2D7) else PresentPrimary
        )
        SectionCategory.PAST -> SectionPalette(
            primary = PastPrimary,
            secondary = PastSecondary,
            container = if (isDark) PastContainerDark else PastContainerLight,
            onContainer = if (isDark) Color(0xFFFFD8A8) else PastPrimary
        )
        SectionCategory.FUTURE -> SectionPalette(
            primary = FuturePrimary,
            secondary = FutureSecondary,
            container = if (isDark) FutureContainerDark else FutureContainerLight,
            onContainer = if (isDark) Color(0xFFD0BFFF) else FuturePrimary
        )
        SectionCategory.RULES -> SectionPalette(
            primary = RulesPrimary,
            secondary = RulesSecondary,
            container = if (isDark) RulesContainerDark else RulesContainerLight,
            onContainer = if (isDark) Color(0xFFFFB8D2) else RulesPrimary
        )
    }
}

fun formulaPalette(type: FormulaType, isDark: Boolean): FormulaPalette {
    return when (type) {
        FormulaType.AFFIRMATIVE -> FormulaPalette(
            accent = FormulaAffirmative,
            background = if (isDark) FormulaAffirmativeBgDark else FormulaAffirmativeBgLight
        )
        FormulaType.NEGATIVE -> FormulaPalette(
            accent = FormulaNegative,
            background = if (isDark) FormulaNegativeBgDark else FormulaNegativeBgLight
        )
        FormulaType.INTERROGATIVE -> FormulaPalette(
            accent = FormulaInterrogative,
            background = if (isDark) FormulaInterrogativeBgDark else FormulaInterrogativeBgLight
        )
        FormulaType.INTERROGATIVE_NEGATIVE -> FormulaPalette(
            accent = FormulaInterrogativeNeg,
            background = if (isDark) FormulaInterrogativeNegBgDark else FormulaInterrogativeNegBgLight
        )
    }
}

@Composable
fun EnglishTensesTheme(
    darkTheme: Boolean,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography,
        shapes = AppShapes,
        content = content
    )
}
