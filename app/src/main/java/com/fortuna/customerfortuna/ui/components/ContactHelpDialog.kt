package com.fortuna.customerfortuna.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Business
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.HeadsetMic
import androidx.compose.material.icons.outlined.Phone
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.fortuna.customerfortuna.R
import com.fortuna.customerfortuna.ui.theme.FortunaTheme
import com.fortuna.customerfortuna.utils.AppColors

@Composable
fun ContactHelpDialog(
    onDismiss: () -> Unit,
    onWhatsappClick: () -> Unit,
    onEmailClick: () -> Unit,
    onPhoneClick: () -> Unit
) {
    val cs = MaterialTheme.colorScheme

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(
            usePlatformDefaultWidth = false,
            dismissOnClickOutside = true
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.safeDrawing)
        ) {
            Surface(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .padding(start = 14.dp, top = 88.dp, end = 14.dp, bottom = 12.dp)
                    .fillMaxWidth()
                    .fillMaxSize(),
                shape = RoundedCornerShape(14.dp),
                color = cs.surface
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 24.dp, vertical = 26.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Contáctanos",
                            color = cs.onSurface,
                            fontWeight = FontWeight.Bold,
                            fontSize = 28.sp
                        )

                        IconButton(onClick = onDismiss) {
                            Icon(
                                imageVector = Icons.Outlined.Close,
                                contentDescription = "Cerrar",
                                tint = cs.onSurface
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(28.dp))

                    ContactSectionHeader(
                        icon = {
                            Image(
                                painter = painterResource(id = R.drawable.ic_whatsapp),
                                contentDescription = null,
                                modifier = Modifier.size(32.dp)
                            )
                        },
                        title = "WhatsApp"
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    Text(
                        text = "Nuestro horario de atención por un asesor financiero mediante WhatsApp o teléfono es de",
                        color = cs.onSurface,
                        fontSize = 18.sp,
                        lineHeight = 24.sp
                    )

                    Spacer(modifier = Modifier.height(22.dp))

                    ScheduleCard()

                    Spacer(modifier = Modifier.height(22.dp))

                    ContactActionButton(
                        text = "+51 993 531 820",
                        onClick = onWhatsappClick,
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Outlined.HeadsetMic,
                                contentDescription = null,
                                tint = cs.onSurface
                            )
                        }
                    )

                    Spacer(modifier = Modifier.height(28.dp))

                    ContactSectionHeader(
                        icon = {
                            Image(
                                painter = painterResource(id = R.drawable.ic_correo),
                                contentDescription = null,
                                modifier = Modifier.size(32.dp)
                            )
                        },
                        title = "Dirección de correo electrónico"
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    ContactActionButton(
                        text = "creditos@fortuna.com.pe",
                        onClick = onEmailClick
                    )

                    Spacer(modifier = Modifier.height(28.dp))

                    ContactSectionHeader(
                        icon = {
                            Image(
                                painter = painterResource(id = R.drawable.ic_phone),
                                contentDescription = null,
                                modifier = Modifier.size(32.dp)
                            )
                        },
                        title = "Número de teléfono"
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    ContactActionButton(
                        text = "01 5101809",
                        onClick = onPhoneClick,
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Outlined.HeadsetMic,
                                contentDescription = null,
                                tint = cs.onSurface
                            )
                        }
                    )

                    Spacer(modifier = Modifier.height(28.dp))

                    ContactSectionHeader(
                        icon = {
                            Image(
                                painter = painterResource(id = R.drawable.ic_office),
                                contentDescription = null,
                                modifier = Modifier.size(32.dp)
                            )
                        },
                        title = "Nuestra oficina central"
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    Text(
                        text = "Pasaje Martín Olaya 129, Oficina 1905, Miraflores, Lima, Perú ( Atención solo con previa cita )",
                        color = cs.onSurface,
                        fontSize = 17.sp,
                        lineHeight = 23.sp
                    )
                }
            }
        }
    }
}

@Composable
private fun ContactSectionHeader(
    icon: @Composable () -> Unit,
    title: String
) {
    val cs = MaterialTheme.colorScheme

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(54.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(AppColors.Brand100),
            contentAlignment = Alignment.Center
        ) {
            icon()
        }

        Spacer(modifier = Modifier.width(16.dp))

        Text(
            text = title,
            color = cs.onSurface,
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp,
            lineHeight = 24.sp
        )
    }
}

@Composable
private fun ScheduleCard() {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(10.dp),
        color = AppColors.Brand50
    ) {
        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp)) {
            ScheduleRow(label = "Lunes a viernes", value = "8:30am a 6:00pm")
            Spacer(modifier = Modifier.height(10.dp))
            ScheduleRow(label = "Sábados", value = "8:30am a 1:00pm")
        }
    }
}

@Composable
private fun ScheduleRow(
    label: String,
    value: String
) {
    val cs = MaterialTheme.colorScheme

    Row(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = label,
            modifier = Modifier.weight(1f),
            color = cs.onSurface,
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp
        )

        Text(
            text = value,
            color = cs.onSurface,
            fontSize = 16.sp
        )
    }
}

@Composable
private fun ContactActionButton(
    text: String,
    onClick: () -> Unit,
    leadingIcon: (@Composable () -> Unit)? = null
) {
    val cs = MaterialTheme.colorScheme

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(28.dp),
        color = cs.surface,
        border = BorderStroke(1.8.dp, cs.primary)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (leadingIcon != null) {
                leadingIcon()
                Spacer(modifier = Modifier.width(12.dp))
            }
            Text(
                text = text,
                color = cs.onSurface,
                fontWeight = FontWeight.Bold,
                fontSize = 19.sp
            )
        }
    }
}

@Preview(showBackground = true, heightDp = 800)
@Composable
private fun ContactHelpDialogPreview() {
    FortunaTheme {
        ContactHelpDialog(
            onDismiss = {},
            onWhatsappClick = {},
            onEmailClick = {},
            onPhoneClick = {}
        )
    }
}
