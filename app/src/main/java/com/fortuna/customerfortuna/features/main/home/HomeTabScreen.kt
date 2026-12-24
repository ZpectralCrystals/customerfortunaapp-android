package com.fortuna.customerfortuna.features.main.home

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.material.icons.Icons
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import com.fortuna.customerfortuna.R
import com.fortuna.customerfortuna.ui.components.LoanStatusCard
import com.fortuna.customerfortuna.ui.theme.FortunaTheme
import com.fortuna.customerfortuna.ui.theme.promoBannerContainer
import com.fortuna.customerfortuna.ui.theme.promoBannerOutline
import com.fortuna.customerfortuna.ui.theme.promoBannerSubtitle
import com.fortuna.domain.model.DashBoard.Dashboard

@Composable
fun HomeTabScreen(
    modifier: Modifier = Modifier,
    state: HomeUiState,
    onGarantizarConPuntos: () -> Unit = {},
    onRecargarPuntos: () -> Unit = {},
    onVerMasPuntos: () -> Unit = {},
    onMisPrestamosClick: () -> Unit = {},
    onSolicitarPrestamo: () -> Unit = {}, // <-- NUEVO EVENTO
    onRetry: () -> Unit = {}
) {
    val d = state.dashboard

    // Evaluamos si tiene un préstamo real y activo
    val tienePrestamo = d?.tienePrestamo == true && d.prestamo != null

    val puntosDisponiblesText = "${(d?.puntosDisponibles ?: 0.0).toInt()} pts"
    val puntosGarantiaText = "${(d?.puntosGarantia ?: 0.0).toInt()} pts"
    val puntosActivarText = "${(d?.puntosActivar ?: 0.0).toInt()} pts"

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(top = 12.dp, bottom = 16.dp)
    ) {

        if (state.isLoading) {
            Text(
                modifier = Modifier.padding(horizontal = 16.dp),
                text = "Cargando dashboard...",
                fontSize = 13.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(10.dp))
        }

        state.errorMessage?.let { msg ->
            Text(
                modifier = Modifier.padding(horizontal = 16.dp),
                text = msg,
                fontSize = 13.sp,
                color = MaterialTheme.colorScheme.error,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
            Button(
                onClick = onRetry,
                modifier = Modifier
                    .padding(horizontal = 16.dp)
                    .fillMaxWidth()
                    .height(44.dp)
            ) { Text("Reintentar") }

            Spacer(modifier = Modifier.height(18.dp))
        }

        SectionHeader(
            modifier = Modifier.padding(horizontal = 16.dp),
            title = "Mis préstamos",
            iconRes = R.drawable.ic_money_bag
        )

        Spacer(modifier = Modifier.height(10.dp))

        val prestamoEstado = d?.prestamoEstado.orEmpty()
        val showLoanStatusCard = !prestamoEstado.shouldShowEmptyLoanState() &&
            (tienePrestamo || shouldShowLoanStatusWithoutActiveLoan(prestamoEstado))

        // DECISIÓN DE UI: Tiene préstamo vs No tiene préstamo
        if (showLoanStatusCard) {
            LoanStatusCard(
                modifier = Modifier.padding(horizontal = 16.dp),
                title = "Mi préstamo",
                status = prestamoEstado.toHomeLoanDisplayStatus(),
                dueDate = d?.prestamoVencimiento ?: "Ninguno",
                onGuaranteeWithPoints = onGarantizarConPuntos,
                onCardClick = onMisPrestamosClick
            )
        } else {
            EmptyLoansCard(
                modifier = Modifier.padding(horizontal = 16.dp),
                onSolicitarPrestamo = onSolicitarPrestamo
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        SectionHeader(
            modifier = Modifier.padding(horizontal = 16.dp),
            title = "Mis Puntos",
            iconRes = R.drawable.ic_points_coin
        )

        Spacer(modifier = Modifier.height(10.dp))

        PointsCard(
            modifier = Modifier.padding(horizontal = 16.dp),
            disponibles = puntosDisponiblesText,
            garantia = puntosGarantiaText,
            porActivar = puntosActivarText
        )

        Spacer(modifier = Modifier.height(24.dp))

        PromoBanner(
            modifier = Modifier.padding(horizontal = 16.dp),
            onRecargar = onRecargarPuntos,
            onVerMas = onVerMasPuntos
        )
    }
}

private fun String.shouldShowEmptyLoanState(): Boolean {
    return when (trim().uppercase()) {
        "FINALIZADO",
        "CASTIGADO",
        "NUEVO REPORTE",
        "SI CALIFICA",
        "SÍ CALIFICA" -> true
        else -> false
    }
}

private fun shouldShowLoanStatusWithoutActiveLoan(status: String): Boolean {
    return when (status.trim().uppercase()) {
        "EN RATIFICACION",
        "RATIFICADO",
        "DESEMBOLSADO",
        "VENCIDO",
        "VIGENTE",
        "NO CALIFICA" -> true
        else -> false
    }
}

private fun String.toHomeLoanDisplayStatus(): String {
    return when (trim().uppercase()) {
        "NO CALIFICA" -> "NO CALIFICA"
        else -> ifBlank { "Activo" }
    }
}

@Composable
private fun SectionHeader(
    modifier: Modifier = Modifier,
    title: String,
    iconRes: Int
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = iconRes),
                contentDescription = null,
                modifier = Modifier.size(24.dp)
            )

            Spacer(modifier = Modifier.width(8.dp))

            Text(
                text = title,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        HorizontalDivider(
            thickness = 1.dp,
            color = MaterialTheme.colorScheme.primary
        )
    }
}

// --- NUEVA TARJETA: ESTADO VACÍO ---
@Composable
private fun EmptyLoansCard(
    modifier: Modifier = Modifier,
    onSolicitarPrestamo: () -> Unit
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = CardDefaults.outlinedCardBorder(),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 32.dp, horizontal = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "No tienes préstamos activos",
                fontSize = 15.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.8f)
            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = onSolicitarPrestamo,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFF08C1D) // Naranja fortuna extraído de la imagen
                ),
                shape = RoundedCornerShape(25.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Solicitar préstamo",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                        contentDescription = null,
                        tint = Color.White
                    )
                }
            }
        }
    }
}

@Composable
private fun PointsCard(
    modifier: Modifier = Modifier,
    disponibles: String,
    garantia: String,
    porActivar: String
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = CardDefaults.outlinedCardBorder(),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            PointsRow(label = "Puntos disponibles:", value = disponibles)
            Spacer(modifier = Modifier.height(10.dp))

            PointsRow(label = "Puntos en garantía", value = garantia)
            Spacer(modifier = Modifier.height(10.dp))

            PointsRow(label = "Puntos por activar", value = porActivar)
        }
    }
}

@Composable
private fun PointsRow(
    label: String,
    value: String
) {
    Row(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = label,
            fontSize = 14.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(modifier = Modifier.weight(1f))
        Text(
            text = value,
            fontSize = 14.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun PromoBanner(
    modifier: Modifier = Modifier,
    onRecargar: () -> Unit,
    onVerMas: () -> Unit
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.promoBannerContainer
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column {

            Column(modifier = Modifier.padding(16.dp)) {

                Text(
                    text = "Solicita tu crédito sin\nevaluaciones con Fortuna Puntos",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = MaterialTheme.colorScheme.onBackground,
                    lineHeight = 22.sp
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "¿No calificas? Recarga puntos como garantía para un préstamo sin evaluación.",
                    fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.promoBannerSubtitle
                )

                Spacer(modifier = Modifier.height(14.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Button(
                        onClick = onRecargar,
                        modifier = Modifier.weight(1f).height(44.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.onBackground,
                            contentColor = MaterialTheme.colorScheme.background
                        ),
                        shape = RoundedCornerShape(22.dp)
                    ) {
                        Text("Recargar", fontWeight = FontWeight.Bold)
                    }

                    OutlinedButton(
                        onClick = onVerMas,
                        modifier = Modifier.weight(1f).height(44.dp),
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = MaterialTheme.colorScheme.onBackground
                        ),
                        shape = RoundedCornerShape(22.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.promoBannerOutline)
                    ) {
                        Text("Ver más", fontWeight = FontWeight.Bold)
                    }
                }
            }

            Image(
                painter = painterResource(id = R.drawable.promo_banner_bg),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(270.dp)
                    .clip(
                        RoundedCornerShape(
                            bottomStart = 18.dp,
                            bottomEnd = 18.dp
                        )
                    )
            )
        }
    }
}


@Preview(showBackground = true)
@Composable
fun HomeTabScreenPreview_NoPrestamo() {
    FortunaTheme {
        HomeTabScreen(
            state = HomeUiState(
                isLoading = false,
                errorMessage = null,
                dashboard = Dashboard(
                    puntosDisponibles = 120.0,
                    puntosGarantia = 50.0,
                    puntosActivar = 10.0,
                    prestamoEstado = "FINALIZADO", // Esto ahora se ignora por el 'tienePrestamo = false'
                    prestamoVencimiento = "Ninguno",
                    tienePrestamo = true,
                    validado = true,
                    prestamo = null
                )
            )
        )
    }
}
