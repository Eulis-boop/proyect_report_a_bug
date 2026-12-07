
package com.reportabug.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val TerminalGreen = Color(0xFF83E2AB)
val BackgroundDark = Color(0xFF0D1318)
val SurfaceDark = Color(0xFF172321)
val MutedText = Color(0xFF91A9A2)
val WarningOrange = Color(0xFFE6B477)
val ErrorRed = Color(0xFFF07178)

private val RealityColorScheme = darkColorScheme(
    primary = TerminalGreen,
    onPrimary = BackgroundDark,
    secondary = WarningOrange,
    background = BackgroundDark,
    onBackground = Color(0xFFE1EBE6),
    surface = SurfaceDark,
    onSurface = Color(0xFFE1EBE6),
    surfaceVariant = Color(0xFF21312E),
    onSurfaceVariant = MutedText,
    error = ErrorRed,
    outline = Color(0xFF405650)
)

@Composable
fun RealityTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = RealityColorScheme,
        content = content
    )
}