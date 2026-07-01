package com.example.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import com.example.data.UserSettings
import com.example.ui.theme.TechBlack
import com.example.ui.theme.TechBlueDark
import com.example.ui.theme.AccentSilverWhite

@Composable
fun AppPremiumBackground(
    isDarkMode: Boolean = UserSettings.isDarkModeState.value,
    content: @Composable BoxScope.() -> Unit
) {
    val gradientBrush = if (isDarkMode) {
        Brush.linearGradient(
            colors = listOf(
                TechBlack,
                TechBlueDark,
                TechBlack,
                Color(0xFF0F2B48),
                TechBlack
            )
        )
    } else {
        Brush.linearGradient(
            colors = listOf(
                AccentSilverWhite,
                Color(0xFFEAF4FF),
                AccentSilverWhite,
                Color(0xFFE2EBF5),
                AccentSilverWhite
            )
        )
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(gradientBrush)
    ) {
        content()
    }
}
