package com.fortuna.customerfortuna.features.main.more

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fortuna.customerfortuna.R
import com.fortuna.customerfortuna.ui.components.CustomBackButton
import com.fortuna.customerfortuna.ui.theme.FortunaTheme
import com.fortuna.customerfortuna.ui.theme.paymentGuideAccent

@Composable
fun PaymentGuideScreen(
    modifier: Modifier = Modifier,
    onBack: () -> Unit,
    onWhatsappClick: (() -> Unit)? = null
) {
    val context = LocalContext.current

    val openWhatsapp: () -> Unit = onWhatsappClick ?: {
        val intent = Intent(
            Intent.ACTION_VIEW,
            Uri.parse("https://wa.me/51993531820")
        )
        context.startActivity(intent)
    }

    val cs = MaterialTheme.colorScheme

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(cs.background)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 14.dp)
    ) {

        CustomBackButton(
            onClick = onBack,
            label = "Atrás",
            cs = cs,
            modifier = Modifier.padding(top = 4.dp)
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "¿Cómo pagar tu cuota?",
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center,
            fontSize = 24.sp,
            fontWeight = FontWeight.ExtraBold,
            color = cs.paymentGuideAccent
        )

        Spacer(modifier = Modifier.height(14.dp))

        Text(
            text = "PASO 1",
            fontWeight = FontWeight.ExtraBold,
            color = cs.paymentGuideAccent
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = "Paga tu cuota desde cualquiera de los siguientes\ncanales de pago",
            color = cs.onSurfaceVariant,
            fontSize = 14.sp
        )

        Spacer(modifier = Modifier.height(14.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = cs.surface),
            border = CardDefaults.outlinedCardBorder(),
            elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 18.dp)
            ) {

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 18.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier.width(80.dp),
                        contentAlignment = Alignment.CenterStart
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.ic_yape),
                            contentDescription = "Yape",
                            modifier = Modifier.size(57.dp)
                        )
                    }

                    Spacer(modifier = Modifier.width(14.dp))

                    Column(
                        modifier = Modifier.weight(1f),
                        horizontalAlignment = Alignment.Start
                    ) {
                        Text(
                            text = "AL CODIGO QR",
                            fontSize = 12.sp,
                            color = cs.onSurfaceVariant,
                            fontWeight = FontWeight.Medium
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Image(
                            painter = painterResource(id = R.drawable.qr_fortuna),
                            contentDescription = "QR Fortuna",
                            modifier = Modifier.size(80.dp)
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "Titular: FORTUNA FINTECH",
                            fontWeight = FontWeight.Bold,
                            color = cs.onBackground
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                HorizontalDivider(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 18.dp),
                    color = cs.outlineVariant,
                    thickness = 1.dp
                )

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 18.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Box(
                        modifier = Modifier.width(76.dp),
                        contentAlignment = Alignment.TopStart
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.ic_bcp),
                            contentDescription = "BCP",
                            modifier = Modifier.size(56.dp)
                        )
                    }

                    Spacer(modifier = Modifier.width(14.dp))

                    Column(
                        modifier = Modifier.weight(1f),
                        horizontalAlignment = Alignment.Start
                    ) {
                        Text(
                            text = "Paga desde todos los canales BCP",
                            fontSize = 14.sp,
                            color = cs.onSurfaceVariant,
                            fontWeight = FontWeight.Medium
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = "Buscanos en la sección de",
                            fontSize = 14.sp,
                            color = cs.onSurfaceVariant
                        )

                        Spacer(modifier = Modifier.height(2.dp))

                        Text(
                            text = "\"Pagos\" como:",
                            fontSize = 14.sp,
                            color = cs.onSurfaceVariant
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = "FORTUNA FINTECH",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = cs.onBackground
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                HorizontalDivider(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 18.dp),
                    color = cs.outlineVariant,
                    thickness = 1.dp
                )

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 18.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Box(
                        modifier = Modifier.width(76.dp),
                        contentAlignment = Alignment.TopStart
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.ic_interbank),
                            contentDescription = "Interbank",
                            modifier = Modifier.size(56.dp)
                        )
                    }

                    Spacer(modifier = Modifier.width(14.dp))

                    Column(
                        modifier = Modifier.weight(1f),
                        horizontalAlignment = Alignment.Start
                    ) {
                        Text(
                            text = "Cuenta corriente soles",
                            fontSize = 14.sp,
                            color = cs.onSurfaceVariant,
                            fontWeight = FontWeight.Medium
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = "N° 600 300 3562104",
                            fontWeight = FontWeight.ExtraBold,
                            color = cs.onBackground
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = "CCI: 003 600 00300356210441",
                            fontWeight = FontWeight.ExtraBold,
                            color = cs.onBackground
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = "Titular: FORTUNA FINTECH",
                            fontWeight = FontWeight.ExtraBold,
                            color = cs.onBackground
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        Text(
            text = "PASO 2",
            fontWeight = FontWeight.ExtraBold,
            color = cs.paymentGuideAccent
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = "Envíanos la constancia de pago, transferencia o\ndepósito a nuestro WhatsApp 993 531 820",
            color = cs.onSurfaceVariant,
            fontSize = 14.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = openWhatsapp,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(28.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = cs.onBackground,
                contentColor = cs.background
            )
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Contacta por Whatsapp",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.ExtraBold
                )
                Spacer(modifier = Modifier.width(12.dp))
                Image(
                    painter = painterResource(id = R.drawable.ic_whatsapp),
                    contentDescription = "WhatsApp",
                    modifier = Modifier.size(22.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(18.dp))
    }
}

@Preview(showBackground = true)
@Composable
fun PaymentGuideScreenPreview() {
    FortunaTheme {
        PaymentGuideScreen(
            onBack = {},
            onWhatsappClick = {}
        )
    }
}
