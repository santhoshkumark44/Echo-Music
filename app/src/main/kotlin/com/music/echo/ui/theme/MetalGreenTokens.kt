package echo.music.iad1tya.ui.theme

import androidx.compose.animation.core.spring
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

val MetalGreenAccent = Color(0xFFC6F432)
val MetalGreenAccentSoft = Color(0xFF9EC724)
val MetalGreenOliveGlow = Color(0xFF3E4B1B)
val MetalGreenCharcoalGlow = Color(0xFF2B3028)

@Immutable
data class MetalGreenTokens(
  val canvas: Color = Color(0xFF0C0E0B),
  val surface1: Color = Color(0xFF141712),
  val surface2: Color = Color(0xFF1C2018),
  val surface3: Color = Color(0xFF242A1F),
  val border: Color = Color(0xFF2B3025),
  val borderHighlight: Color = Color(0xFF44522E),
  val textPrimary: Color = Color(0xFFFFFFFF),
  val textSecondary: Color = Color(0xFFA1A1AA),
  val textMuted: Color = Color(0xFF646862),
  val accent: Color = MetalGreenAccent,
  val onAccent: Color = Color(0xFF0C0E0B),
  val accentSoft: Color = MetalGreenAccentSoft,
  val accentGlow: Color = MetalGreenOliveGlow,
  val error: Color = Color(0xFFFF5A5F),
  val cardRadius: Dp = 22.dp,
  val sheetRadius: Dp = 26.dp,
  val pillRadius: Dp = 999.dp,
  val borderWidth: Dp = 1.dp,
)

val MetalGreenDarkTokens = MetalGreenTokens()

object MetalGreenMotion {
  fun <T> snappySpring() = spring<T>(dampingRatio = 0.85f, stiffness = 520f)
}

val LocalIsMetalGreenTheme = staticCompositionLocalOf { false }
val LocalMetalGreenTokens = staticCompositionLocalOf { MetalGreenDarkTokens }

val MaterialTheme.isMetalGreenTheme: Boolean
  @Composable @ReadOnlyComposable get() = LocalIsMetalGreenTheme.current

val MaterialTheme.metalGreen: MetalGreenTokens
  @Composable @ReadOnlyComposable get() = LocalMetalGreenTokens.current

fun metalGreenColorScheme(): ColorScheme {
  val t = MetalGreenDarkTokens
  return darkColorScheme(
    primary = t.accent,
    onPrimary = t.onAccent,
    primaryContainer = t.accent.copy(alpha = 0.16f),
    onPrimaryContainer = t.accent,
    inversePrimary = t.canvas,
    secondary = Color(0xFF9EB567),
    onSecondary = t.canvas,
    secondaryContainer = t.surface2,
    onSecondaryContainer = t.textPrimary,
    tertiary = t.accentSoft,
    onTertiary = t.onAccent,
    tertiaryContainer = t.surface3,
    onTertiaryContainer = t.accent,
    background = t.canvas,
    onBackground = t.textPrimary,
    surface = t.canvas,
    onSurface = t.textPrimary,
    surfaceVariant = t.surface2,
    onSurfaceVariant = t.textSecondary,
    surfaceTint = Color.Transparent,
    inverseSurface = t.textPrimary,
    inverseOnSurface = t.canvas,
    error = t.error,
    onError = Color.White,
    errorContainer = t.error.copy(alpha = 0.18f),
    onErrorContainer = t.error,
    outline = t.border,
    outlineVariant = t.border,
    scrim = Color.Black.copy(alpha = 0.72f),
    surfaceBright = t.surface3,
    surfaceDim = t.canvas,
    surfaceContainerLowest = t.canvas,
    surfaceContainerLow = t.surface1,
    surfaceContainer = t.surface1,
    surfaceContainerHigh = t.surface2,
    surfaceContainerHighest = t.surface3,
  )
}
