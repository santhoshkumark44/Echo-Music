package echo.music.iad1tya.ui.component.shimmer

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.valentinilk.shimmer.defaultShimmerTheme
import com.valentinilk.shimmer.shimmer
import echo.music.iad1tya.ui.theme.isMetalGreenTheme
import echo.music.iad1tya.ui.theme.metalGreen

@Composable
fun ShimmerHost(
  modifier: Modifier = Modifier,
  horizontalAlignment: Alignment.Horizontal = Alignment.Start,
  verticalArrangement: Arrangement.Vertical = Arrangement.Top,
  content: @Composable ColumnScope.() -> Unit,
) {
  Column(
    horizontalAlignment = horizontalAlignment,
    verticalArrangement = verticalArrangement,
    modifier = modifier.shimmer(),
    content = content,
  )
}

@Composable
fun getShimmerTheme(): com.valentinilk.shimmer.ShimmerTheme {
  val isMetalGreen = androidx.compose.material3.MaterialTheme.isMetalGreenTheme
  val metalTokens = androidx.compose.material3.MaterialTheme.metalGreen
  val surfaceVariant = androidx.compose.material3.MaterialTheme.colorScheme.surfaceVariant
  return defaultShimmerTheme.copy(
    animationSpec =
      infiniteRepeatable(
        animation =
          tween(
            durationMillis = if (isMetalGreen) 950 else 800,
            easing = LinearEasing,
            delayMillis = 250,
          ),
        repeatMode = RepeatMode.Restart,
      ),
    shaderColors =
      if (isMetalGreen) {
        listOf(
          metalTokens.surface2.copy(alpha = 0.45f),
          metalTokens.borderHighlight.copy(alpha = 0.55f),
          metalTokens.surface2.copy(alpha = 0.45f),
        )
      } else {
        listOf(
          surfaceVariant.copy(alpha = 0.25f),
          surfaceVariant.copy(alpha = 0.50f),
          surfaceVariant.copy(alpha = 0.25f),
        )
      },
  )
}
