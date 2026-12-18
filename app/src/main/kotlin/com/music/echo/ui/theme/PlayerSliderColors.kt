package echo.music.iad1tya.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SliderColors
import androidx.compose.material3.SliderDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import echo.music.iad1tya.constants.PlayerBackgroundStyle

object PlayerSliderColors {

  @Composable
  fun getSliderColors(
    activeColor: Color,
    playerBackground: PlayerBackgroundStyle,
    useDarkTheme: Boolean,
  ): SliderColors {
    if (MaterialTheme.isNothingTheme) {
      val tokens = MaterialTheme.nothing
      return SliderDefaults.colors(
        activeTrackColor = tokens.textPrimary,
        activeTickColor = tokens.textPrimary,
        inactiveTickColor = tokens.textMuted,
        thumbColor = tokens.accentRed,
        inactiveTrackColor = tokens.textMuted.copy(alpha = 0.45f),
        disabledActiveTrackColor = tokens.textPrimary,
        disabledInactiveTrackColor = tokens.textMuted.copy(alpha = 0.35f),
        disabledThumbColor = tokens.accentRed,
      )
    }
    if (MaterialTheme.isMetalGreenTheme) {
      val tokens = MaterialTheme.metalGreen
      return SliderDefaults.colors(
        activeTrackColor = tokens.accent,
        activeTickColor = tokens.accent,
        inactiveTickColor = tokens.textMuted,
        thumbColor = tokens.accent,
        inactiveTrackColor = tokens.border,
        disabledActiveTrackColor = tokens.accent.copy(alpha = 0.6f),
        disabledInactiveTrackColor = tokens.border.copy(alpha = 0.5f),
        disabledThumbColor = tokens.accent.copy(alpha = 0.6f),
      )
    }

    val inactiveTrackColor =
      when (playerBackground) {
        PlayerBackgroundStyle.DEFAULT -> {
          if (useDarkTheme) {
            MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)
          } else {
            MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f)
          }
        }
        PlayerBackgroundStyle.BLUR,
        PlayerBackgroundStyle.GRADIENT,
        PlayerBackgroundStyle.GLOW_ANIMATED,
        PlayerBackgroundStyle.APPLE_MUSIC,
        PlayerBackgroundStyle.LIVE_MESH,
        PlayerBackgroundStyle.LIQUID_GLASS -> {
          Color.White.copy(alpha = 0.4f)
        }
      }

    return SliderDefaults.colors(
      activeTrackColor = activeColor,
      activeTickColor = activeColor,
      thumbColor = activeColor,
      inactiveTrackColor = inactiveTrackColor,
      disabledActiveTrackColor = activeColor,
      disabledInactiveTrackColor = inactiveTrackColor,
      disabledThumbColor = activeColor,
    )
  }
}
