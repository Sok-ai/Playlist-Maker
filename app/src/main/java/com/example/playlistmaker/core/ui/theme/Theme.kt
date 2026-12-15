package com.example.playlistmaker.core.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    background = BLACK_YP,
    onBackground = Color.White,
    primary = BLUE_YP,
    onPrimary = Color.White,
    surface = BLACK_YP,
    onSurface = Color.White,
    onSurfaceVariant = Color.White
)

private val LightColorScheme = lightColorScheme(
    background = Color.White,
    onBackground = BLACK_YP,
    primary = BLUE_YP,
    onPrimary = Color.White,
    surface = Color.White,
    onSurface = BLACK_YP,
    onSurfaceVariant = GRAY_YP
)

@Composable
fun PlaylistMakerTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = PlaylistMakerTypography,
        content = content
    )
}