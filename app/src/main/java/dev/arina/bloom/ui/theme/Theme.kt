package dev.arina.bloom.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val BloomColorScheme = lightColorScheme(

    primary = BloomBlack,
    onPrimary = BloomWhite,

    secondary = BloomGray,
    onSecondary = BloomWhite,

    tertiary = BloomBlack,
    onTertiary = BloomWhite,

    background = BloomBackground,
    onBackground = BloomBlack,

    surface = BloomWhite,
    onSurface = BloomBlack,

    surfaceVariant = BloomLightGray,
    onSurfaceVariant = BloomGray,

    primaryContainer = BloomLightGray,
    onPrimaryContainer = BloomBlack,

    secondaryContainer = BloomLightGray,
    onSecondaryContainer = BloomBlack,

    outline = BloomBorder,

    error = BloomError
)

@Composable
fun BloomTheme(
    content: @Composable () -> Unit
) {

    MaterialTheme(
        colorScheme = BloomColorScheme,
        typography = Typography,
        content = content
    )
}