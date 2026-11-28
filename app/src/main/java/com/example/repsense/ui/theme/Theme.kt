package com.example.repsense.ui.theme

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

//color schemes for dark mode
private val DarkColorScheme = darkColorScheme(
    primary = BrightBlue,
    secondary = Lavender,
    tertiary = Pink,
    background = NightNavy,
    surface = DarkNavy,
    onPrimary = Color.White,
    onBackground = Lavender,
    onSurface = Lavender,
    surfaceVariant = DarkNavy
)
//color schemes for light mode
private val LightColorScheme = lightColorScheme(
    primary = ElectricBlue,
    secondary = Ink,
    tertiary = HotPink,
    background = PaleBlue,
    surface = Color.White,
    onBackground = Ink,
    onSurface = Ink,
    surfaceVariant = Color.White
)

@Composable
fun RepSenseTheme( //isSystemInDarkTheme() or true
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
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