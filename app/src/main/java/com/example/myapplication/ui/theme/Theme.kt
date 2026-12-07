
package com.example.myapplication.ui.theme


import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColorScheme = lightColorScheme(
    primary = Brown,
    secondary = LightBrown,
    tertiary = Cream,
    background = Cream,
    surface = White
)

private val DarkColorScheme = darkColorScheme(
    primary = LightBrown,
    secondary = Brown,
    tertiary = Cream,
    background = DarkBrown,
    surface = DarkBrown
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
