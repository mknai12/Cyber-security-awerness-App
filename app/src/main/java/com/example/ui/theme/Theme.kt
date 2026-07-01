package com.example.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.data.UserSettings

private val CyberDarkColorScheme =
  darkColorScheme(
    primary = TechBlueAccent,
    onPrimary = TechBlack,
    secondary = Color(0xFF82B1FF), // Soft neon light-blue/cyan for high-contrast secondary text
    onSecondary = TechBlack,
    tertiary = CyberYellow,
    onTertiary = TechBlack,
    background = TechBlack,
    onBackground = TextPrimary,
    surface = TechSurfaceDark,
    onSurface = TextPrimary,
    surfaceVariant = Color(0xFF141A23), // Deep premium space navy
    onSurfaceVariant = Color(0xFFC9D1D9), // Light silver grey for primary layout details
    error = CyberRed,
    primaryContainer = Color(0xFF0F253E), // Translucent cobalt backplate
    onPrimaryContainer = Color(0xFFE2F1FF), // Ice-white blue
    secondaryContainer = Color(0xFF1A2333),
    onSecondaryContainer = Color(0xFFC9D1D9),
    errorContainer = Color(0xFF4C0F0F),
    onErrorContainer = Color(0xFFFFD8D6)
  )

private val CyberLightColorScheme =
  lightColorScheme(
    primary = TechBluePrimary,
    onPrimary = Color.White,
    secondary = Color(0xFF334155), // Muted dark slate charcoal for ultra-crisp light-mode text
    onSecondary = Color.White,
    tertiary = Color(0xFFD62828),
    onTertiary = Color.White,
    background = AccentSilverWhite,
    onBackground = TextLightModeDark,
    surface = Color.White,
    onSurface = TextLightModeDark,
    surfaceVariant = Color(0xFFE2E8F0),
    onSurfaceVariant = Color(0xFF334155),
    error = Color(0xFFD62828),
    primaryContainer = Color(0xFFE0F2FE),
    onPrimaryContainer = Color(0xFF0369A1),
    secondaryContainer = Color(0xFFF1F5F9),
    onSecondaryContainer = Color(0xFF334155),
    errorContainer = Color(0xFFFEE2E2),
    onErrorContainer = Color(0xFF991B1B)
  )

@Composable
fun Modifier.aeroGlass(
    shape: Shape,
    borderWidth: Dp = 1.dp,
    isDarkMode: Boolean = UserSettings.isDarkModeState.value
): Modifier {
    val glassColor = if (isDarkMode) {
        Color(0x2311223F) // Frosted Space Deep Blue (14% alpha)
    } else {
        Color(0xB3FFFFFF) // Frosted White Glass (70% alpha)
    }
    
    val borderBrush = if (isDarkMode) {
        Brush.linearGradient(
            colors = listOf(
                Color.White.copy(alpha = 0.18f),
                TechBlueAccent.copy(alpha = 0.40f),
                Color.White.copy(alpha = 0.05f)
            )
        )
    } else {
        Brush.linearGradient(
            colors = listOf(
                Color.White.copy(alpha = 0.65f),
                TechBluePrimary.copy(alpha = 0.25f),
                Color.White.copy(alpha = 0.35f)
            )
        )
    }

    return this
        .clip(shape)
        .background(glassColor)
        .border(borderWidth, borderBrush, shape)
}

@Composable
fun MyApplicationTheme(
  content: @Composable () -> Unit,
) {
  val isDark = UserSettings.isDarkModeState.value
  val colorScheme = if (isDark) CyberDarkColorScheme else CyberLightColorScheme
  
  MaterialTheme(colorScheme = colorScheme, typography = Typography, content = content)
}

