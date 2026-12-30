package com.edupath.app.core.designsystem

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(
    primary = EduPathPrimary,
    onPrimary = EduPathOnPrimary,
    secondary = EduPathSecondary,
    background = EduPathLightBackground,
    surface = EduPathLightSurface,
    onSurface = EduPathLightOnSurface,
)

private val DarkColors = darkColorScheme(
    primary = EduPathDarkPrimary,
    onPrimary = EduPathDarkOnPrimary,
    secondary = EduPathSecondary,
    background = EduPathDarkBackground,
    surface = EduPathDarkSurface,
    onSurface = EduPathDarkOnSurface,
)

@Composable
fun EduPathTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = EduPathTypography,
        shapes = EduPathShapes,
        content = content,
    )
}
