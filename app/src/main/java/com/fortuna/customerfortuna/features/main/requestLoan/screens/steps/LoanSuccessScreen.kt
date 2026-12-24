package com.fortuna.customerfortuna.features.main.requestLoan.screens.steps

import android.os.Build.VERSION.SDK_INT
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.ImageLoader
import coil.compose.AsyncImage
import coil.decode.GifDecoder
import coil.decode.ImageDecoderDecoder
import coil.request.ImageRequest
import com.fortuna.customerfortuna.R
import com.fortuna.customerfortuna.ui.components.SuccessResultScreen
import com.fortuna.customerfortuna.ui.copy.SuccessCopy
import com.fortuna.customerfortuna.ui.theme.FortunaTheme
import com.fortuna.customerfortuna.ui.theme.StatusColors

@Composable
fun LoanSuccessScreen(
    onGoHome: () -> Unit
) {
    val context = LocalContext.current

    val imageLoader = remember {
        ImageLoader.Builder(context)
            .components {
                if (SDK_INT >= 28) add(ImageDecoderDecoder.Factory())
                else add(GifDecoder.Factory())
            }
            .build()
    }

    SuccessResultScreen(
        title = "En ratificación",
        infoTitle = "En ratificación",
        infoDescription = "La ratificación se realiza en un plazo minimo de 30 minutos y no mayor a 24 horas, en el siguiente horario:",
        scheduleLines = SuccessCopy.SCHEDULE_LINES,
        buttonLabel = SuccessCopy.PRIMARY_BUTTON,
        onButtonClick = onGoHome,

        topDecoration = {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.TopCenter
            ) {
                AsyncImage(
                    model = ImageRequest.Builder(context)
                        .data(R.drawable.ic_ratificacion)
                        .build(),
                    imageLoader = imageLoader,
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize()
                )
            }
        }
    )
}

@Preview(showBackground = true, heightDp = 800)
@Composable
private fun LoanSuccessScreenPreview() {
    FortunaTheme {
        LoanSuccessScreen(onGoHome = {})
    }
}
