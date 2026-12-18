package echo.music.iad1tya.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.music.innertube.models.YTItem
import echo.music.iad1tya.R
import echo.music.iad1tya.ui.theme.NothingRed
import echo.music.iad1tya.ui.theme.NothingTextStyles
import echo.music.iad1tya.ui.theme.isMetalGreenTheme
import echo.music.iad1tya.ui.theme.isNothingTheme
import echo.music.iad1tya.ui.theme.metalGreen
import echo.music.iad1tya.ui.theme.nothing
import echo.music.iad1tya.ui.utils.resize

/** Compact tile for the shortcut grid at the top of Home: cover on the left, title on the right. */
@Composable
fun HomeShortcutTile(
  item: YTItem,
  isPinned: Boolean,
  isActive: Boolean,
  isPlaying: Boolean,
  modifier: Modifier = Modifier,
) {
  val isNothing = MaterialTheme.isNothingTheme
  val tokens = MaterialTheme.nothing
  val isMetalGreen = MaterialTheme.isMetalGreenTheme
  val metalTokens = MaterialTheme.metalGreen
  val tileShape = RoundedCornerShape(if (isNothing || isMetalGreen) 16.dp else 8.dp)
  Row(
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.spacedBy(10.dp),
    modifier =
      modifier
        .height(56.dp)
        .clip(tileShape)
        .background(
          when {
            isNothing && isActive -> tokens.surface2
            isNothing -> tokens.surface1
            isMetalGreen && isActive -> metalTokens.surface2
            isMetalGreen -> metalTokens.surface1
            isActive -> MaterialTheme.colorScheme.secondaryContainer
            else -> Color.Transparent
          },
        )
        .then(
          when {
            isNothing ->
              Modifier.border(
                1.dp,
                if (isActive) tokens.textPrimary.copy(alpha = 0.55f) else tokens.border,
                tileShape,
              )
            isMetalGreen ->
              Modifier.border(
                1.dp,
                if (isActive) metalTokens.accent.copy(alpha = 0.65f) else metalTokens.border,
                tileShape,
              )
            else -> Modifier
          },
        ),
  ) {
    AsyncImage(
      model = item.thumbnail?.resize(226, 226),
      contentDescription = null,
      contentScale = ContentScale.Crop,
      modifier =
        Modifier.size(56.dp)
          .clip(RoundedCornerShape(if (isNothing || isMetalGreen) 14.dp else 8.dp))
          .background(
            when {
              isNothing -> tokens.surface2
              isMetalGreen -> metalTokens.surface2
              else -> MaterialTheme.colorScheme.surfaceVariant
            },
          ),
    )
    Text(
      text = item.title,
      style =
        if (isNothing) NothingTextStyles.trackTitle.copy(fontSize = 13.sp)
        else MaterialTheme.typography.labelLarge,
      fontWeight = FontWeight.Bold,
      color =
        when {
          isNothing -> tokens.textPrimary
          isMetalGreen && isActive -> metalTokens.accent
          isMetalGreen -> metalTokens.textPrimary
          isActive -> MaterialTheme.colorScheme.onSecondaryContainer
          else -> MaterialTheme.colorScheme.onSurface
        },
      maxLines = 2,
      overflow = TextOverflow.Ellipsis,
      modifier = Modifier.weight(1f),
    )
    Box(
      modifier = Modifier.fillMaxHeight().padding(end = 8.dp),
      contentAlignment = Alignment.Center,
    ) {
      when {
        isActive && isPlaying ->
          if (isNothing) {
            NothingDotEqualizer(
              isPlaying = true,
              columns = 3,
              rows = 4,
              dotSize = 2.5.dp,
              dotSpacing = 1.5.dp,
            )
          } else if (isMetalGreen) {
            MetalGreenEqualizer(
              modifier = Modifier.height(16.dp),
              bars = 3,
              barWidth = 3.dp,
              barColor = metalTokens.accent,
            )
          } else {
            Icon(
              painter = painterResource(R.drawable.volume_up),
              contentDescription = null,
              tint = MaterialTheme.colorScheme.primary,
              modifier = Modifier.size(16.dp),
            )
          }
        isPinned ->
          Icon(
            painter = painterResource(R.drawable.ic_push_pin),
            contentDescription = null,
            tint = if (isNothing) NothingRed else MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(14.dp),
          )
      }
    }
  }
}
