package com.example.tallerlistas.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val AppColorScheme = lightColorScheme(
    primary      = Color(0xFF059669),
    secondary    = Color(0xFFD97706),
    background   = Color(0xFFF9FAFB),
    surface      = Color(0xFFFFFFFF),
    onPrimary    = Color.White,
    onBackground = Color(0xFF064E3B),
    onSurface    = Color(0xFF111827),
    error        = Color(0xFFDC2626)
)

@Composable
fun ProductAppTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = AppColorScheme,
        content     = content
    )
}