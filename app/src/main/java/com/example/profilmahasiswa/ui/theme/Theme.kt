package com.example.profilmahasiswa.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = ProfilePrimary,
    onPrimary = Color.White,
    primaryContainer = ProfilePrimaryContainer,
    onPrimaryContainer = Color(0xFF0B2F68),
    background = ProfileBackground,
    onBackground = ProfileText,
    surface = Color.White,
    onSurface = ProfileText,
    onSurfaceVariant = ProfileTextSecondary
)

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFFA9C7FF),
    onPrimary = Color(0xFF003063),
    primaryContainer = Color(0xFF154782),
    onPrimaryContainer = Color(0xFFDCE8FF),
    background = Color(0xFF10151F),
    onBackground = Color(0xFFE5EAF4),
    surface = Color(0xFF182130),
    onSurface = Color(0xFFE5EAF4),
    onSurfaceVariant = Color(0xFFC1C8D6)
)

@Composable
fun ProfilMahasiswaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme,
        typography = AppTypography,
        content = content
    )
}

