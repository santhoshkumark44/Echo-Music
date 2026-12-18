package echo.music.iad1tya.ui.component

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.pulltorefresh.PullToRefreshState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import echo.music.iad1tya.R
import echo.music.iad1tya.ui.theme.MetalGreenAccent
import echo.music.iad1tya.ui.theme.MetalGreenAccentSoft
import echo.music.iad1tya.ui.theme.MetalGreenCharcoalGlow
import echo.music.iad1tya.ui.theme.MetalGreenMotion
import echo.music.iad1tya.ui.theme.MetalGreenOliveGlow
import echo.music.iad1tya.ui.theme.metalGreen
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/**
 * Sleek modern dual-arc orbital loading indicator for the Metal Green theme. Uses an obsidian
 * metallic track ring paired with a sweeping lime-green arc and optional center core pulse.
 */
@Composable
fun MetalGreenLoadingIndicator(
  modifier: Modifier = Modifier,
  size: Dp = 36.dp,
  strokeWidth: Dp = 3.dp,
  accentColor: Color = MetalGreenAccent,
  trackColor: Color = MaterialTheme.metalGreen.border,
  showCenterCore: Boolean = size >= 22.dp,
) {
  val transition = rememberInfiniteTransition(label = "MetalGreenLoader")
  val outerRotationState =
    transition.animateFloat(
      initialValue = 0f,
      targetValue = 360f,
      animationSpec =
        infiniteRepeatable(
          animation = tween(durationMillis = 1050, easing = LinearEasing),
          repeatMode = RepeatMode.Restart,
        ),
      label = "outerRotation",
    )
  val innerRotationState =
    transition.animateFloat(
      initialValue = 360f,
      targetValue = 0f,
      animationSpec =
        infiniteRepeatable(
          animation = tween(durationMillis = 1650, easing = LinearEasing),
          repeatMode = RepeatMode.Restart,
        ),
      label = "innerRotation",
    )
  val coreScaleState =
    transition.animateFloat(
      initialValue = 0.72f,
      targetValue = 1.05f,
      animationSpec =
        infiniteRepeatable(
          animation = tween(durationMillis = 750, easing = FastOutSlowInEasing),
          repeatMode = RepeatMode.Reverse,
        ),
      label = "coreScale",
    )

  Spacer(
    modifier =
      modifier.size(size).drawWithCache {
        val outerStrokePx = strokeWidth.toPx()
        val inset = outerStrokePx / 2f
        val arcSize = Size(this.size.width - outerStrokePx, this.size.height - outerStrokePx)
        val topLeft = Offset(inset, inset)
        val outerStroke = Stroke(width = outerStrokePx, cap = StrokeCap.Round)
        val trackTint = trackColor.copy(alpha = 0.75f)
        val sweepBrush =
          Brush.sweepGradient(
            0.0f to Color.Transparent,
            0.35f to MetalGreenAccentSoft.copy(alpha = 0.45f),
            0.85f to accentColor,
            1.0f to accentColor,
          )
        val innerStrokePx = (outerStrokePx * 0.65f).coerceAtLeast(1.2.dp.toPx())
        val innerInset = this.size.minDimension * 0.24f
        val innerSize = Size(this.size.width - innerInset * 2f, this.size.height - innerInset * 2f)
        val innerTopLeft = Offset(innerInset, innerInset)
        val innerStroke = Stroke(width = innerStrokePx, cap = StrokeCap.Round)
        val innerTint = accentColor.copy(alpha = 0.45f)
        val coreTint = accentColor.copy(alpha = 0.9f)
        val baseCoreRadius = this.size.minDimension * 0.085f
        val drawInnerArc = showCenterCore && innerSize.width > innerStrokePx * 2f

        onDrawBehind {
          drawArc(
            color = trackTint,
            startAngle = 0f,
            sweepAngle = 360f,
            useCenter = false,
            topLeft = topLeft,
            size = arcSize,
            style = outerStroke,
          )

          rotate(degrees = outerRotationState.value) {
            drawArc(
              brush = sweepBrush,
              startAngle = 0f,
              sweepAngle = 215f,
              useCenter = false,
              topLeft = topLeft,
              size = arcSize,
              style = outerStroke,
            )
          }

          if (showCenterCore) {
            if (drawInnerArc) {
              rotate(degrees = innerRotationState.value) {
                drawArc(
                  color = innerTint,
                  startAngle = 0f,
                  sweepAngle = 110f,
                  useCenter = false,
                  topLeft = innerTopLeft,
                  size = innerSize,
                  style = innerStroke,
                )
              }
            }
            drawCircle(
              color = coreTint,
              radius = baseCoreRadius * coreScaleState.value,
              center = center,
            )
          }
        }
      },
  )
}

/** Contained obsidian metallic capsule wrapping [MetalGreenLoadingIndicator]. */
@Composable
fun MetalGreenContainedLoadingIndicator(
  modifier: Modifier = Modifier,
  containerSize: Dp = 52.dp,
  indicatorSize: Dp = 30.dp,
) {
  val tokens = MaterialTheme.metalGreen
  Box(
    contentAlignment = Alignment.Center,
    modifier =
      modifier
        .size(containerSize)
        .clip(RoundedCornerShape(18.dp))
        .background(tokens.surface1)
        .border(1.dp, tokens.borderHighlight.copy(alpha = 0.8f), RoundedCornerShape(18.dp)),
  ) {
    MetalGreenLoadingIndicator(size = indicatorSize, strokeWidth = 2.8.dp)
  }
}

/** Sleek pull-to-refresh indicator tailored for Metal Green. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MetalGreenPullToRefreshIndicator(
  state: PullToRefreshState,
  isRefreshing: Boolean,
  modifier: Modifier = Modifier,
) {
  val tokens = MaterialTheme.metalGreen
  val fraction = state.distanceFraction.coerceIn(0f, 1.25f)
  val isVisible = isRefreshing || fraction > 0.03f
  if (!isVisible) return

  val offsetY by
    animateDpAsState(
      targetValue = if (isRefreshing) 16.dp else (fraction.coerceAtMost(1f) * 28f).dp,
      animationSpec = MetalGreenMotion.snappySpring(),
      label = "ptrOffset",
    )
  val alpha = if (isRefreshing) 1f else (fraction * 1.4f).coerceIn(0f, 1f)

  Box(
    contentAlignment = Alignment.Center,
    modifier =
      modifier
        .offset(y = offsetY)
        .graphicsLayer { this.alpha = alpha }
        .size(44.dp)
        .clip(CircleShape)
        .background(tokens.surface1)
        .border(1.dp, tokens.borderHighlight, CircleShape),
  ) {
    if (isRefreshing) {
      MetalGreenLoadingIndicator(size = 24.dp, strokeWidth = 2.4.dp, showCenterCore = true)
    } else {
      val clamped = fraction.coerceIn(0f, 1f)
      Canvas(modifier = Modifier.size(24.dp)) {
        val strokePx = 2.4.dp.toPx()
        val inset = strokePx / 2f
        val arcSize = Size(size.width - strokePx, size.height - strokePx)
        drawArc(
          color = tokens.border,
          startAngle = 0f,
          sweepAngle = 360f,
          useCenter = false,
          topLeft = Offset(inset, inset),
          size = arcSize,
          style = Stroke(width = strokePx, cap = StrokeCap.Round),
        )
        drawArc(
          color = tokens.accent,
          startAngle = -90f + clamped * 90f,
          sweepAngle = (clamped * 300f).coerceAtLeast(18f),
          useCenter = false,
          topLeft = Offset(inset, inset),
          size = arcSize,
          style = Stroke(width = strokePx, cap = StrokeCap.Round),
        )
      }
    }
  }
}

/** Sleek obsidian + lime-green pill toggle switch. */
@Composable
fun MetalGreenSwitch(
  checked: Boolean,
  onCheckedChange: ((Boolean) -> Unit)?,
  modifier: Modifier = Modifier,
  enabled: Boolean = true,
) {
  val tokens = MaterialTheme.metalGreen
  val trackColor by
    animateColorAsState(
      targetValue = if (checked) tokens.accent else tokens.surface2,
      animationSpec = tween(180),
      label = "mgSwitchTrack",
    )
  val borderColor by
    animateColorAsState(
      targetValue = if (checked) tokens.accent else tokens.border,
      animationSpec = tween(180),
      label = "mgSwitchBorder",
    )
  val thumbColor by
    animateColorAsState(
      targetValue = if (checked) tokens.onAccent else tokens.textMuted,
      animationSpec = tween(180),
      label = "mgSwitchThumb",
    )
  val thumbOffset by
    animateDpAsState(
      targetValue = if (checked) 22.dp else 4.dp,
      animationSpec = spring(dampingRatio = 0.8f, stiffness = 550f),
      label = "mgSwitchThumbOffset",
    )
  val thumbSize by
    animateDpAsState(
      targetValue = if (checked) 20.dp else 16.dp,
      animationSpec = spring(dampingRatio = 0.8f, stiffness = 550f),
      label = "mgSwitchThumbSize",
    )

  val clickModifier =
    if (onCheckedChange != null) {
      Modifier.clickable(
        enabled = enabled,
        role = Role.Switch,
        interactionSource = remember { MutableInteractionSource() },
        indication = null,
      ) {
        onCheckedChange(!checked)
      }
    } else {
      Modifier
    }

  Box(
    contentAlignment = Alignment.CenterStart,
    modifier =
      modifier
        .size(width = 48.dp, height = 28.dp)
        .clip(CircleShape)
        .background(trackColor.copy(alpha = if (enabled) 1f else 0.45f))
        .border(1.dp, borderColor.copy(alpha = if (enabled) 1f else 0.45f), CircleShape)
        .then(clickModifier),
  ) {
    Box(
      modifier =
        Modifier.offset(x = thumbOffset)
          .size(thumbSize)
          .clip(CircleShape)
          .background(thumbColor.copy(alpha = if (enabled) 1f else 0.6f)),
    )
  }
}

/** Circular mini-player artwork surrounded by a metallic track ring and lime progress arc. */
@Composable
fun MetalGreenCircularProgressArtwork(
  progress: Float,
  thumbnailUrl: String?,
  modifier: Modifier = Modifier,
  outerSize: Dp = 50.dp,
  artworkSize: Dp = 38.dp,
) {
  val tokens = MaterialTheme.metalGreen
  val clampedProgress = progress.coerceIn(0f, 1f)

  Box(contentAlignment = Alignment.Center, modifier = modifier.size(outerSize)) {
    Canvas(modifier = Modifier.fillMaxSize()) {
      val strokePx = 2.2.dp.toPx()
      val inset = strokePx / 2f
      val arcSize = Size(size.width - strokePx, size.height - strokePx)
      drawArc(
        color = tokens.border,
        startAngle = 0f,
        sweepAngle = 360f,
        useCenter = false,
        topLeft = Offset(inset, inset),
        size = arcSize,
        style = Stroke(width = strokePx, cap = StrokeCap.Round),
      )
      if (clampedProgress > 0f) {
        val sweep = clampedProgress * 360f
        drawArc(
          color = tokens.accent,
          startAngle = -90f,
          sweepAngle = sweep,
          useCenter = false,
          topLeft = Offset(inset, inset),
          size = arcSize,
          style = Stroke(width = strokePx, cap = StrokeCap.Round),
        )
        val angleRad = ((-90f + sweep) * (PI / 180.0))
        val r = (size.minDimension - strokePx) / 2f
        val tipX = center.x + (r * cos(angleRad)).toFloat()
        val tipY = center.y + (r * sin(angleRad)).toFloat()
        drawCircle(
          color = tokens.accent,
          radius = strokePx * 1.15f,
          center = Offset(tipX, tipY),
        )
      }
    }

    AsyncImage(
      model = ImageRequest.Builder(LocalContext.current).data(thumbnailUrl).build(),
      placeholder = painterResource(R.drawable.music_note),
      error = painterResource(R.drawable.music_note),
      fallback = painterResource(R.drawable.music_note),
      contentDescription = null,
      contentScale = ContentScale.Crop,
      modifier =
        Modifier.size(artworkSize)
          .clip(CircleShape)
          .background(tokens.surface2)
          .border(1.dp, tokens.border, CircleShape),
    )
  }
}

/** Animated lime-green equalizer bars for active playing indicators. */
@Composable
fun MetalGreenEqualizer(
  modifier: Modifier = Modifier,
  bars: Int = 3,
  barWidth: Dp = 3.5.dp,
  barColor: Color = MetalGreenAccent,
) {
  val animatables = remember(bars) { List(bars) { Animatable(0.25f) } }

  LaunchedEffect(bars) {
    animatables.forEachIndexed { idx, anim ->
      launch {
        delay(idx * 45L)
        while (true) {
          anim.animateTo(
            targetValue = 0.25f + Random.nextFloat() * 0.75f,
            animationSpec = tween(durationMillis = 160),
          )
          delay(40L)
        }
      }
    }
  }

  Row(
    horizontalArrangement = Arrangement.spacedBy(4.dp),
    verticalAlignment = Alignment.Bottom,
    modifier = modifier,
  ) {
    animatables.forEach { anim ->
      Canvas(modifier = Modifier.fillMaxHeight().width(barWidth)) {
        val barHeight = size.height * anim.value
        drawRoundRect(
          color = barColor,
          topLeft = Offset(0f, size.height - barHeight),
          size = Size(size.width, barHeight),
          cornerRadius = CornerRadius(size.width / 2f),
        )
      }
    }
  }
}

/** Subtle radial ambient glow matching the Obsidian / Metal Green palette. */
@Composable
fun MetalGreenAmbientBackdrop(modifier: Modifier = Modifier) {
  val canvasColor = MaterialTheme.metalGreen.canvas
  Spacer(
    modifier =
      modifier.fillMaxSize().drawWithCache {
        if (size.width <= 1f || size.height <= 1f) {
          onDrawBehind { drawRect(canvasColor) }
        } else {
          val topCenter = Offset(size.width * 0.1f, size.height * 0.08f)
          val topRadius = size.height * 0.58f
          val topBrush =
            Brush.radialGradient(
              colors = listOf(MetalGreenCharcoalGlow.copy(alpha = 0.75f), Color.Transparent),
              center = topCenter,
              radius = topRadius,
            )
          val bottomCenter = Offset(size.width * 0.95f, size.height * 0.92f)
          val bottomRadius = size.height * 0.52f
          val bottomBrush =
            Brush.radialGradient(
              colors =
                listOf(
                  MetalGreenOliveGlow.copy(alpha = 0.45f),
                  MetalGreenAccent.copy(alpha = 0.08f),
                  Color.Transparent,
                ),
              center = bottomCenter,
              radius = bottomRadius,
            )
          onDrawBehind {
            drawRect(canvasColor)
            drawCircle(brush = topBrush, radius = topRadius, center = topCenter)
            drawCircle(brush = bottomBrush, radius = bottomRadius, center = bottomCenter)
          }
        }
      },
  )
}
