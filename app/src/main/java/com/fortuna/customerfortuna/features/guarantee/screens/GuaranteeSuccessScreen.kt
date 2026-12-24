package com.fortuna.customerfortuna.features.guarantee.screens

import android.os.Build.VERSION.SDK_INT
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.ImageLoader
import coil.compose.AsyncImage
import coil.decode.GifDecoder
import coil.decode.ImageDecoderDecoder
import coil.request.ImageRequest
import com.fortuna.customerfortuna.R
import com.fortuna.customerfortuna.features.guarantee.GuaranteeUiState
import com.fortuna.customerfortuna.ui.copy.SuccessCopy
import com.fortuna.customerfortuna.ui.theme.FortunaTheme
import com.fortuna.customerfortuna.ui.theme.StatusColors

@Composable
fun GuaranteeSuccessScreen(
    state: GuaranteeUiState,
    onGoHome: () -> Unit
) {
    val cs = MaterialTheme.colorScheme
    val context = LocalContext.current
    val scrollState = rememberScrollState()

    val imageLoader = remember {
        ImageLoader.Builder(context)
            .components {
                if (SDK_INT >= 28) add(ImageDecoderDecoder.Factory())
                else add(GifDecoder.Factory())
            }
            .build()
    }

    Scaffold(
        containerColor = cs.background,
        bottomBar = {
            // El botón se queda fijo abajo gracias al bottomBar del Scaffold
            Surface(
                modifier = Modifier.fillMaxWidth(),
                tonalElevation = 4.dp,
                shadowElevation = 8.dp,
                color = cs.background
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding()
                        .padding(16.dp)
                ) {
                    Button(
                        onClick = onGoHome,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp),
                        shape = RoundedCornerShape(28.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = cs.scrim,
                            contentColor = cs.onPrimary
                        )
                    ) {
                        Text(
                            text = SuccessCopy.PRIMARY_BUTTON,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(scrollState) // 👈 CLAVE: Habilita el scroll
                    .padding(horizontal = 16.dp)
            ) {
                Spacer(Modifier.height(40.dp))

                // Ilustración superior
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    AsyncImage(
                        model = ImageRequest.Builder(context)
                            .data(R.drawable.confetti)
                            .build(),
                        imageLoader = imageLoader,
                        contentDescription = null,
                        modifier = Modifier.size(180.dp),
                        contentScale = ContentScale.Fit
                    )

                    Box(
                        modifier = Modifier
                            .size(88.dp)
                            .background(StatusColors.Success, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Check,
                            contentDescription = "Éxito",
                            tint = StatusColors.OnSuccess,
                            modifier = Modifier.size(48.dp)
                        )
                    }
                }

                Spacer(Modifier.height(18.dp))

                Text(
                    text = SuccessCopy.TITLE,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.ExtraBold,
                    textAlign = TextAlign.Center,
                    color = cs.onBackground,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(Modifier.height(24.dp))

                // Card de Información
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(1.dp, StatusColors.InfoBorder),
                    colors = CardDefaults.cardColors(containerColor = StatusColors.InfoBackground),
                    elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.Info,
                                contentDescription = null,
                                tint = StatusColors.Indigo
                            )
                            Spacer(Modifier.width(8.dp))
                            Text(
                                text = SuccessCopy.INFO_TITLE,
                                color = StatusColors.Indigo,
                                fontWeight = FontWeight.Bold,
                                fontSize = 18.sp
                            )
                        }

                        Spacer(Modifier.height(10.dp))

                        Text(
                            text = SuccessCopy.INFO_DESCRIPTION,
                            color = cs.onSurfaceVariant,
                            style = MaterialTheme.typography.bodyMedium
                        )

                        Spacer(Modifier.height(12.dp))

                        SuccessCopy.SCHEDULE_LINES.forEach { (left, right) ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = left,
                                    color = cs.onSurfaceVariant,
                                    style = MaterialTheme.typography.bodyMedium
                                )
                                Text(
                                    text = right,
                                    color = cs.onSurface,
                                    fontWeight = FontWeight.Medium,
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }
                            Spacer(Modifier.height(8.dp))
                        }

                        Spacer(Modifier.height(8.dp))
                        HorizontalDivider(color = cs.outlineVariant.copy(alpha = 0.5f))
                        Spacer(Modifier.height(16.dp))

                        Text(
                            text = "Cuenta Bancaria",
                            color = cs.onSurface,
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp
                        )

                        Spacer(Modifier.height(16.dp))

                        val bank = state.bank.ifBlank { "—" }
                        val account = state.accountNumber.ifBlank { "—" }
                        val cci = state.cci.ifBlank { "—" }
                        val holder = state.holderName.ifBlank { "—" }

                        SuccessInfoItem(label = "Forma de desembolso", value = "Depósito a cuenta bancaria")
                        SuccessInfoItem(label = "Banco", value = bank)
                        SuccessInfoItem(label = "Cuenta:", value = account)
                        SuccessInfoItem(label = "CCI:", value = cci)
                        SuccessInfoItem(label = "Titular de la cuenta", value = holder)

                        Text(
                            text = "Depósito a cuenta bancaria a través de recaudadores autorizados.",
                            color = cs.onSurfaceVariant,
                            style = MaterialTheme.typography.bodySmall,
                            lineHeight = 16.sp
                        )
                    }
                }

                // Espacio extra al final para que el contenido no quede cortado por el botón
                Spacer(Modifier.height(32.dp))
            }
        }
    }
}

@Composable
private fun SuccessInfoItem(label: String, value: String) {
    val cs = MaterialTheme.colorScheme
    Column(modifier = Modifier.padding(bottom = 12.dp)) {
        Text(
            text = label,
            color = cs.onSurfaceVariant,
            fontSize = 12.sp
        )
        Spacer(Modifier.height(2.dp))
        Text(
            text = value,
            color = cs.onSurface,
            fontWeight = FontWeight.SemiBold,
            fontSize = 14.sp
        )
    }
}

@Preview(showBackground = true)
@Composable
fun GuaranteeSuccessScreenPreview() {
    FortunaTheme {
        GuaranteeSuccessScreen(
            state = GuaranteeUiState(
                bank = "BCP",
                accountNumber = "191-12345678-0-12",
                cci = "002-191-0012345678012-51",
                holderName = "JUAN PEREZ GARCIA"
            ),
            onGoHome = {}
        )
    }
}