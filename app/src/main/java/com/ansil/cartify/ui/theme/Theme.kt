package com.ansil.cartify.ui.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable

private val ColorScheme = lightColorScheme(
    primary = Primary,
    onPrimary = OnPrimary,
    primaryContainer = PrimaryContainer,
    secondary = Secondary,
    onSecondary = OnSecondary,
    background = Background,
    onBackground = OnBackground,
    surface = Surface,
    onSurface = OnSurface,
    surfaceVariant = SurfaceVariant,
    onSurfaceVariant = OnSurfaceVariant,
    outline = CardBorderColor,
    error = Error
)

@Composable
fun CartifyTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = ColorScheme,
        shapes = Shapes,
        typography = Typography,
        content = content
    )
}