package com.example.dogbreedsgallery.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = PurplePrimary,
    onPrimary = Color.White,
    secondary = PinkSecondary,
    onSecondary = Color.White,
    primaryContainer = PurpleContainer,
    onPrimaryContainer = DarkText,
    secondaryContainer = PinkContainer,
    onSecondaryContainer = DarkText,
    background = LightBackground,
    onBackground = DarkText,
    surface = LightSurface,
    onSurface = DarkText,
    onSurfaceVariant = MutedText,
    error = ErrorColor
)

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFFD4B5F5),
    onPrimary = Color(0xFF38204F),
    secondary = Color(0xFFF0AED5),
    onSecondary = Color(0xFF51213E),
    primaryContainer = Color(0xFF50376A),
    onPrimaryContainer = LightText,
    secondaryContainer = Color(0xFF683653),
    onSecondaryContainer = LightText,
    background = DarkBackground,
    onBackground = LightText,
    surface = DarkSurface,
    onSurface = LightText,
    onSurfaceVariant = Color(0xFFCFC2D7)
)

@Composable
fun DogBreedsGalleryTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) {
            DarkColorScheme
        } else {
            LightColorScheme
        },
        typography = Typography,
        content = content
    )
}