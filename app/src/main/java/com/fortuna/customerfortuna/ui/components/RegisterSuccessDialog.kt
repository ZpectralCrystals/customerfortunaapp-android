package com.fortuna.customerfortuna.ui.components

import android.os.Build.VERSION.SDK_INT
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import coil.ImageLoader
import coil.compose.AsyncImage
import coil.decode.GifDecoder
import coil.decode.ImageDecoderDecoder
import coil.request.ImageRequest
import com.fortuna.customerfortuna.R
import com.fortuna.customerfortuna.ui.theme.FortunaTheme

@Composable
fun RegisterSuccessDialog(
    visible: Boolean,
    name: String,
    onGoHome: () -> Unit,
    onDismiss: () -> Unit = {},
    dismissOnBackPress: Boolean = false,
    dismissOnClickOutside: Boolean = false
) {
    if (!visible) return

    val cs = MaterialTheme.colorScheme
    val context = LocalContext.current

    val imageLoader = remember {
        ImageLoader.Builder(context)
            .components {
                if (SDK_INT >= 28) add(ImageDecoderDecoder.Factory())
                else add(GifDecoder.Factory())
            }
            .build()
    }

    Dialog(
        onDismissRequest = {

            if (dismissOnBackPress || dismissOnClickOutside) onDismiss()
        },
        properties = DialogProperties(
            dismissOnBackPress = dismissOnBackPress,
            dismissOnClickOutside = dismissOnClickOutside,
            usePlatformDefaultWidth = false
        )
    ) {

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(cs.scrim.copy(alpha = 0.35f))
                .padding(24.dp),
            contentAlignment = Alignment.Center
        ) {

            Surface(
                color = cs.surface,
                shape = RoundedCornerShape(16.dp),
                shadowElevation = 8.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
            ) {
                Column(
                    modifier = Modifier.padding(
                        top = 32.dp,
                        bottom = 24.dp,
                        start = 24.dp,
                        end = 24.dp
                    ),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Box(
                        modifier = Modifier
                            .height(180.dp)
                            .fillMaxWidth(),
                        contentAlignment = Alignment.Center
                    ) {

                        AsyncImage(
                            model = ImageRequest.Builder(context)
                                .data(R.drawable.ic_confetti_bg)
                                .build(),
                            imageLoader = imageLoader,
                            contentDescription = null,
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.FillBounds
                        )

                        AsyncImage(
                            model = ImageRequest.Builder(context)
                                .data(R.drawable.ic_party_popper)
                                .build(),
                            imageLoader = imageLoader,
                            contentDescription = null,
                            modifier = Modifier.size(140.dp),
                            contentScale = ContentScale.Fit
                        )
                    }

                    Spacer(Modifier.height(16.dp))

                    Text(
                        text = "¡Listo $name!",
                        fontSize = 26.sp,
                        fontWeight = FontWeight.Bold,
                        color = cs.onBackground,
                        textAlign = TextAlign.Center
                    )

                    Text(
                        text = "Tu cuenta fortuna\nya esta activa",
                        fontSize = 26.sp,
                        fontWeight = FontWeight.Bold,
                        color = cs.onBackground,
                        textAlign = TextAlign.Center,
                        lineHeight = 32.sp
                    )

                    Spacer(Modifier.height(20.dp))

                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        BulletPointText("Mejora tu historial crediticio")
                        BulletPointText("Obtén tu primer crédito sin\nhistorial")
                    }

                    Spacer(Modifier.height(32.dp))

                    CustomButton(
                        label = "Ir al home",
                        enabled = true,
                        onClick = onGoHome,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(54.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun BulletPointText(text: String) {
    val cs = MaterialTheme.colorScheme

    Row(
        verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.Start,
        modifier = Modifier.padding(horizontal = 8.dp)
    ) {
        Text(
            text = "•",
            fontSize = 18.sp,
            color = cs.onSurfaceVariant,
            modifier = Modifier.padding(end = 8.dp),
            fontWeight = FontWeight.Bold
        )
        Text(
            text = text,
            color = cs.onSurfaceVariant,
            fontSize = 16.sp,
            lineHeight = 22.sp,
            textAlign = TextAlign.Left
        )
    }
}

@Preview(
    name = "Dialog Visible",
    showSystemUi = true,
    device = "spec:width=411dp,height=891dp"
)
@Composable
private fun PreviewRegisterSuccessDialog() {
    FortunaTheme {

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
        ) {
            Text(
                text = "Pantalla de fondo...",
                modifier = Modifier.align(Alignment.Center),
                color = MaterialTheme.colorScheme.onBackground
            )

            RegisterSuccessDialog(
                visible = true,
                name = "Martha",
                onGoHome = {},
                onDismiss = {}
            )
        }
    }
}
