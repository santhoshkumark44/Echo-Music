package echo.music.iad1tya.ui.menu

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import echo.music.iad1tya.R
import echo.music.iad1tya.ui.component.MetalGreenLoadingIndicator
import echo.music.iad1tya.ui.theme.isMetalGreenTheme
import echo.music.iad1tya.ui.theme.metalGreen

@Composable
fun LoadingScreen(
  isVisible: Boolean,
  value: Int,
) {
  if (isVisible) {
    val isMetalGreen = MaterialTheme.isMetalGreenTheme
    val tokens = MaterialTheme.metalGreen
    Dialog(onDismissRequest = {}) {
      if (isMetalGreen) {
        Surface(
          shape = RoundedCornerShape(24.dp),
          color = tokens.surface1,
          border = BorderStroke(1.dp, tokens.borderHighlight),
          tonalElevation = 0.dp,
          shadowElevation = 0.dp,
        ) {
          Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.padding(horizontal = 32.dp, vertical = 28.dp),
          ) {
            MetalGreenLoadingIndicator(size = 44.dp, strokeWidth = 3.2.dp)
            Spacer(modifier = Modifier.height(16.dp))
            Text(
              text = stringResource(R.string.progress_percent, value.toString()),
              color = tokens.accent,
              fontSize = 22.sp,
              fontWeight = FontWeight.SemiBold,
            )
          }
        }
      } else {
        Column(
          horizontalAlignment = Alignment.CenterHorizontally,
          verticalArrangement = Arrangement.Center,
        ) {
          Text(
            text = stringResource(R.string.progress_percent, value.toString()),
            color = Color.White,
            fontSize = 26.sp,
          )
        }
      }
    }
  }
}
