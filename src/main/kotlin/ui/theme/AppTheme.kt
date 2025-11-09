package ui.theme

import androidx.compose.material.MaterialTheme
import androidx.compose.material.darkColors
import androidx.compose.material.lightColors
import androidx.compose.runtime.Composable

private val DarkColors = darkColors(
    primary = androidx.compose.ui.graphics.Color(0xFF00C853),
    background = androidx.compose.ui.graphics.Color(0xFF121212),
    surface = androidx.compose.ui.graphics.Color(0xFF1E1E1E)
)

private val LightColors = lightColors(
    primary = androidx.compose.ui.graphics.Color(0xFF00C853),
    background = androidx.compose.ui.graphics.Color(0xFFFAFAFA),
    surface = androidx.compose.ui.graphics.Color(0xFFFFFFFF)
)

@Composable
fun AppTheme(darkMode: Boolean, content: @Composable () -> Unit) {
    MaterialTheme(
        colors = if (darkMode) DarkColors else LightColors,
        content = content
    )
}