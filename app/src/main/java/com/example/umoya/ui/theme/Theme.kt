package com.example.umoya.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF9CCAFF),
    onPrimary = Color(0xFF003258),
    primaryContainer = Color(0xFF00497B),
    onPrimaryContainer = Color(0xFFD1E4FF),
    secondary = Color(0xFFB4C8DA),
    onSecondary = Color(0xFF1F3343),
    secondaryContainer = Color(0xFF354A59),
    onSecondaryContainer = Color(0xFFD0E7F9),
    background = Color(0xFF191C1E),
    onBackground = Color(0xFFE2E2E6),
    surface = Color(0xFF191C1E),
    onSurface = Color(0xFFE2E2E6),
    outline = Color(0xFF8B9198),
    error = Color(0xFFFFB4AB)
)

private val LightColorScheme = lightColorScheme(
    primary = UmoyaPrimary,
    onPrimary = UmoyaOnPrimary,
    primaryContainer = UmoyaPrimaryContainer,
    onPrimaryContainer = UmoyaOnPrimaryContainer,
    secondary = UmoyaSecondary,
    onSecondary = UmoyaOnSecondary,
    secondaryContainer = UmoyaSecondaryContainer,
    onSecondaryContainer = UmoyaOnSecondaryContainer,
    background = UmoyaBackground,
    onBackground = UmoyaOnBackground,
    surface = UmoyaSurface,
    onSurface = UmoyaOnSurface,
    outline = UmoyaOutline,
    error = UmoyaError
)

@Composable
fun UmoyaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
