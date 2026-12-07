
package com.example.myapplication.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
private val LightColorScheme = lightColorScheme(
    primary = Brown,
    onPrimary = White,
    secondary = LightBrown,
    onSecondary = White,
    tertiary = MediumBrown,
    background = Cream,
    onBackground = DarkBrown,
    surface = White,
    onSurface = DarkBrown,
    surfaceVariant = SoftCream,
    onSurfaceVariant = MediumBrown,
    error = ErrorRed,
    onError = White
)

private val DarkColorScheme = darkColorScheme(
    primary = LightBrown,
    onPrimary = White,
    secondary = Beige,
    onSecondary = DarkBrown,
    tertiary = Cream,
    background = DarkBrown,
    onBackground = Cream,
    surface = Color(0xFF493326),
    onSurface = Cream,
    surfaceVariant = Brown,
    onSurfaceVariant = Beige,
    error = ErrorRed,
    onError = White
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) {
        DarkColorScheme
    } else {
        LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
