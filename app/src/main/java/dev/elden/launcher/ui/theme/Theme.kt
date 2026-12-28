package dev.elden.launcher.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val Gold = Color(0xFFC8A44D)
private val Ember = Color(0xFF9A4A1F)
private val DeepBg = Color(0xFF0E0B08)
private val Surface = Color(0xFF1A140E)

private val DarkColors = darkColorScheme(
    primary = Gold,
    secondary = Ember,
    background = DeepBg,
    surface = Surface,
)

private val LightColors = lightColorScheme(
    primary = Ember,
    secondary = Gold,
)

@Composable
fun EldenLauncherTheme(darkTheme: Boolean = isSystemInDarkTheme(), content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        content = content,
    )
}
