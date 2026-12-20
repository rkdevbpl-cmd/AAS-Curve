package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val LightColorScheme = lightColorScheme(
    primary = Teal700,
    onPrimary = PureWhite,
    primaryContainer = Teal50,
    onPrimaryContainer = Teal900,
    secondary = Teal600,
    onSecondary = PureWhite,
    secondaryContainer = Teal100,
    onSecondaryContainer = Teal900,
    tertiary = Indigo600,
    onTertiary = PureWhite,
    background = Slate100,
    onBackground = Slate900,
    surface = PureWhite,
    onSurface = Slate900,
    surfaceVariant = Slate50,
    onSurfaceVariant = Slate600,
    outline = Slate300,
    outlineVariant = Slate200,
    error = Rose600,
    onError = PureWhite,
    errorContainer = Rose50,
    onErrorContainer = Rose800,
)

private val DarkColorScheme = darkColorScheme(
    primary = Teal500,
    onPrimary = Slate950,
    primaryContainer = Teal900,
    onPrimaryContainer = Teal100,
    secondary = Teal600,
    onSecondary = PureWhite,
    secondaryContainer = Teal800,
    onSecondaryContainer = Teal50,
    tertiary = Indigo200,
    onTertiary = Slate950,
    background = Slate950,
    onBackground = Slate100,
    surface = Slate900,
    onSurface = Slate50,
    surfaceVariant = Slate800,
    onSurfaceVariant = Slate300,
    outline = Slate600,
    outlineVariant = Slate700,
    error = Rose200,
    onError = Rose800,
    errorContainer = Rose800,
    onErrorContainer = Rose50,
)

val AppShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(20.dp),
    extraLarge = RoundedCornerShape(24.dp),
)

@Composable
fun CurveCheckTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit,
) {
    // Default to crisp clinical light theme matching the laboratory Curve Check spec.
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography,
        shapes = AppShapes,
        content = content,
    )
}
