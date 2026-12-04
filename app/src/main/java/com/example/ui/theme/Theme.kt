package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.unit.dp

private val GameVaultDarkColorScheme = darkColorScheme(
    primary = NeonCyan,
    onPrimary = OnNeonCyan,
    primaryContainer = NeonCyanContainer,
    onPrimaryContainer = NeonCyan,
    secondary = ElectricIndigo,
    onSecondary = TextPrimary,
    secondaryContainer = SurfaceAdCard,
    onSecondaryContainer = ElectricIndigo,
    tertiary = AmberGold,
    onTertiary = BgObsidian,
    tertiaryContainer = AmberGoldContainer,
    onTertiaryContainer = AmberGold,
    background = BgObsidian,
    onBackground = TextPrimary,
    surface = SurfaceVault,
    onSurface = TextPrimary,
    surfaceVariant = SurfaceCard,
    onSurfaceVariant = TextSecondary,
    outline = BorderSlate,
    outlineVariant = BorderAd,
    error = CoralLocked,
    errorContainer = CoralLockedContainer
)

private val GameVaultShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp)
)

@Composable
fun GameVaultTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = GameVaultDarkColorScheme,
        typography = GameVaultTypography,
        shapes = GameVaultShapes,
        content = content
    )
}
