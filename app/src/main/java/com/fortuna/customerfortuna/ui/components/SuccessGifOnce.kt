package com.fortuna.customerfortuna.ui.components

import android.os.Build
import androidx.annotation.DrawableRes
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import coil.ImageLoader
import coil.compose.AsyncImage
import coil.decode.GifDecoder
import coil.decode.ImageDecoderDecoder
import com.fortuna.customerfortuna.R
import com.fortuna.customerfortuna.ui.theme.FortunaTheme
import kotlinx.coroutines.delay

@RequiresApi(Build.VERSION_CODES.P)
@Composable
fun SuccessGifOnce(
    @DrawableRes gifRes: Int,
    @DrawableRes staticRes: Int,
    modifier: Modifier = Modifier,
    boxHeight: Dp = 190.dp,
    imageSize: Dp = 170.dp,
    playMs: Long = 1800L,
) {
    val context = LocalContext.current

    val gifLoader = remember {
        ImageLoader.Builder(context)
            .components {
                add(ImageDecoderDecoder.Factory())
                add(GifDecoder.Factory())
            }
            .build()
    }

    var isPlaying by remember(gifRes) { mutableStateOf(true) }

    LaunchedEffect(gifRes) {
        isPlaying = true
        delay(playMs)
        isPlaying = false
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(boxHeight),
        contentAlignment = Alignment.Center
    ) {
        if (isPlaying) {
            AsyncImage(
                model = gifRes,
                imageLoader = gifLoader,
                contentDescription = null,
                modifier = Modifier.size(imageSize)
            )
        } else {
            AsyncImage(
                model = staticRes,
                contentDescription = null,
                modifier = Modifier.size(imageSize)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun SuccessGifOncePreview() {
    FortunaTheme {
        SuccessGifOnce(
            gifRes = R.drawable.success_check,
            staticRes = R.drawable.success_check_static
        )
    }
}
