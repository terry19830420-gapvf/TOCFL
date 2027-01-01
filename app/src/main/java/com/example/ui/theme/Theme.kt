package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val TocflLightColorScheme = lightColorScheme(
    primary = TaipeiJade,
    onPrimary = OnTaipeiJade,
    primaryContainer = JadeContainer,
    onPrimaryContainer = OnJadeContainer,
    secondary = FormosaTerracotta,
    onSecondary = OnTerracotta,
    secondaryContainer = TerracottaContainer,
    onSecondaryContainer = OnTerracottaContainer,
    tertiary = LotusGold,
    onTertiary = IvorySurface,
    tertiaryContainer = GoldContainer,
    onTertiaryContainer = OnGoldContainer,
    background = RicePaperBg,
    onBackground = InkOnSurface,
    surface = IvorySurface,
    onSurface = InkOnSurface,
    surfaceVariant = LinenSurfaceVariant,
    onSurfaceVariant = MutedInk,
    outline = SubtleBorder,
    error = WrongRed,
    errorContainer = WrongRedContainer,
    onError = IvorySurface,
    onErrorContainer = WrongRed
)

private val TocflDarkColorScheme = darkColorScheme(
    primary = DarkJade,
    onPrimary = OnDarkJade,
    primaryContainer = DarkJadeContainer,
    onPrimaryContainer = OnDarkJadeContainer,
    secondary = DarkTerracotta,
    onSecondary = OnDarkTerracotta,
    secondaryContainer = DarkTerracottaContainer,
    onSecondaryContainer = OnDarkTerracottaContainer,
    tertiary = DarkGold,
    onTertiary = OnGoldContainer,
    tertiaryContainer = DarkGoldContainer,
    onTertiaryContainer = OnDarkGoldContainer,
    background = DarkBg,
    onBackground = DarkOnSurface,
    surface = DarkSurface,
    onSurface = DarkOnSurface,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = DarkMuted,
    outline = DarkBorder,
    error = DarkTerracotta,
    errorContainer = WrongRedContainer,
    onError = DarkBg,
    onErrorContainer = DarkTerracottaContainer
)

val TocflShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun TocflVietTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) TocflDarkColorScheme else TocflLightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = TocflTypography,
        shapes = TocflShapes,
        content = content
    )
}
