package com.fortuna.customerfortuna.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import coil.ImageLoader
import coil.compose.AsyncImage
import coil.decode.GifDecoder
import com.fortuna.customerfortuna.R

@Composable
fun PasswordChangedDialog(
    visible: Boolean,
    onGoHome: () -> Unit,
    onDismiss: () -> Unit = {},
    dismissOnBackPress: Boolean = false,
    dismissOnClickOutside: Boolean = false
) {
    if (!visible) return

    val cs = MaterialTheme.colorScheme
    val context = LocalContext.current

    val gifLoader = remember {
        ImageLoader.Builder(context)
            .components {
                add(GifDecoder.Factory())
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
                .padding(18.dp),
            contentAlignment = Alignment.Center
        ) {
            Surface(
                color = cs.background,
                shape = RoundedCornerShape(28.dp),
                tonalElevation = 2.dp,
                shadowElevation = 8.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 360.dp)
                    .clip(RoundedCornerShape(28.dp))
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = 22.dp, vertical = 22.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Box(
                        modifier = Modifier
                            .height(200.dp)
                            .fillMaxWidth(),
                        contentAlignment = Alignment.Center
                    ) {
                        AsyncImage(
                            model = R.drawable.ic_confetti_bg,
                            imageLoader = gifLoader,
                            contentDescription = null,
                            modifier = Modifier.fillMaxSize()
                        )

                        AsyncImage(
                            model = R.drawable.ic_party_popper,
                            imageLoader = gifLoader,
                            contentDescription = null,
                            modifier = Modifier.size(140.dp)
                        )
                    }

                    Spacer(Modifier.height(10.dp))

                    Text(
                        text = "Se cambió la\ncontraseña\nexitosamente",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = cs.onBackground,
                        textAlign = TextAlign.Center,
                        lineHeight = 34.sp
                    )

                    Spacer(Modifier.height(22.dp))

                    CustomButton(
                        label = "Ir al home",
                        enabled = true,
                        onClick = onGoHome,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp)
                    )
                }
            }
        }
    }
}
