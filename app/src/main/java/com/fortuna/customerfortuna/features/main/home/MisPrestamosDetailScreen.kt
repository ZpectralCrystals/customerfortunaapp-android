package com.fortuna.customerfortuna.features.main.home

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fortuna.customerfortuna.R
import com.fortuna.customerfortuna.ui.components.CustomBackButton
import com.fortuna.customerfortuna.ui.theme.FortunaTheme
import com.fortuna.customerfortuna.ui.theme.StatusColors
import com.fortuna.customerfortuna.ui.theme.paymentGuideAccent
import com.fortuna.domain.model.DashBoard.Dashboard
import com.fortuna.domain.model.DashBoard.Prestamo

@Composable
fun MisPrestamosDetailScreen(
    modifier: Modifier = Modifier,
    state: MisPrestamosUiState,
    onBackClick: () -> Unit = {}
) {
    val scrollState = rememberScrollState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(scrollState)
            .padding(horizontal = 16.dp, vertical = 24.dp)
    ) {

        CustomBackButton(
            onClick = onBackClick,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(bottom = 24.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.ic_money_bag),
                contentDescription = "Mis Préstamos",
                modifier = Modifier.size(32.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = "Mis préstamos",
                fontSize = 28.sp,
                fontWeight = FontWeight.ExtraBold,
                color = MaterialTheme.colorScheme.onBackground
            )
        }

        if (state.isLoading) {
            Box(
                modifier = Modifier.fillMaxWidth().padding(top = 40.dp),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
            }
        } else if (state.errorMessage != null) {
            Text(
                text = state.errorMessage,
                color = MaterialTheme.colorScheme.error,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 16.dp)
            )
        } else {
            val prestamo = state.dashboard?.prestamo

            if (prestamo != null) {

                val montoInicialFloat = prestamo.montoInicial?.toString()?.toFloatOrNull() ?: 1f
                val pagadoFloat = prestamo.capitalPagado?.toString()?.toFloatOrNull() ?: 0f
                val progresoCalculado = if (montoInicialFloat > 0f) (pagadoFloat / montoInicialFloat).coerceIn(0f, 1f) else 0f

                val vencimientoReal = prestamo.vencimientoSgtePago?.toString()?.takeIf { it.isNotBlank() } ?: "No definido"

                LoanDetailInfoCard(
                    capitalPorPagar = "S/ ${prestamo.capitalPorPagar ?: "0.00"}",
                    pagado = "S/ ${prestamo.capitalPagado ?: "0.00"}",
                    progreso = progresoCalculado,
                    cuotasPagadas = "${prestamo.cuotasPagadas ?: "0"} de ${prestamo.plazoCuotas ?: "0"}",
                    montoInicial = "S/ ${prestamo.montoInicial ?: "0.00"}",
                    siguientePago = "S/ ${prestamo.montoSgtePago ?: "0.00"}",
                    vencimiento = vencimientoReal,

                    montoPrestamo = "S/ ${prestamo.montoPrestamo ?: "0.00"}",
                    plazoCuotas = prestamo.plazoCuotas?.toString() ?: "0",
                    montoLiquidar = "S/ ${prestamo.montoLiquidar ?: "0.00"}",
                    deudaTotalAtrasada = "S/ ${prestamo.deudaTotalAtrasada ?: "0.00"}",
                    tea = prestamo.tea?.toString() ?: "0%",
                    tcea = prestamo.tcea?.toString() ?: "0%"
                )
            } else {
                Text(
                    text = "No tienes ningún préstamo activo en este momento.",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 16.dp)
                )
            }
        }
    }
}

@Composable
private fun LoanDetailInfoCard(
    capitalPorPagar: String,
    pagado: String,
    progreso: Float,
    cuotasPagadas: String,
    montoInicial: String,
    siguientePago: String,
    vencimiento: String,

    montoPrestamo: String,
    plazoCuotas: String,
    montoLiquidar: String,
    deudaTotalAtrasada: String,
    tea: String,
    tcea: String
) {

    var isExpanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        border = CardDefaults.outlinedCardBorder(),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Capital por pagar",
                    fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = "Pagado",
                    fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = capitalPorPagar,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = pagado,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            LinearProgressIndicator(
                progress = { progreso },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(RoundedCornerShape(3.dp)),
                color = MaterialTheme.colorScheme.paymentGuideAccent,
                trackColor = StatusColors.IndigoBackground,
                strokeCap = StrokeCap.Round
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Cuotas pagadas",
                    fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = "Monto inicial",
                    fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = cuotasPagadas,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = montoInicial,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        color = StatusColors.IndigoBackground,
                        shape = RoundedCornerShape(8.dp)
                    )
                    .padding(16.dp)
            ) {
                Column {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "Siguiente pago:",
                            fontSize = 14.sp,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Text(
                            text = siguientePago,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "Vencimiento:",
                            fontSize = 14.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = vencimiento,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(4.dp))
                    .clickable { isExpanded = !isExpanded }
                    .padding(vertical = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Ver más detalles",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Icon(
                    imageVector = if (isExpanded) Icons.Default.Remove else Icons.Default.Add,
                    contentDescription = "Ver más detalles",
                    tint = MaterialTheme.colorScheme.primary
                )
            }

            AnimatedVisibility(
                visible = isExpanded,
                enter = expandVertically(animationSpec = tween(300)),
                exit = shrinkVertically(animationSpec = tween(300))
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 16.dp)
                ) {
                    DetailRow(label = "Monto de préstamo", value = montoPrestamo)
                    Spacer(modifier = Modifier.height(12.dp))

                    DetailRow(label = "Plazo en cuotas", value = plazoCuotas)
                    Spacer(modifier = Modifier.height(12.dp))

                    DetailRow(label = "Monto a liquidar", value = montoLiquidar)
                    Spacer(modifier = Modifier.height(12.dp))

                    DetailRow(label = "Deuda total atrasada", value = deudaTotalAtrasada)
                    Spacer(modifier = Modifier.height(12.dp))

                    DetailRow(label = "Interés - TEA", value = tea)
                    Spacer(modifier = Modifier.height(12.dp))

                    DetailRow(label = "Interés - TCEA", value = tcea)
                }
            }
        }
    }
}

@Composable
private fun DetailRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            fontSize = 13.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            fontWeight = FontWeight.Medium
        )
        Text(
            text = value,
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )
    }
}

@Preview(showBackground = true)
@Composable
fun MisPrestamosDetailScreenPreview() {
    FortunaTheme {
        MisPrestamosDetailScreen(
            state = MisPrestamosUiState(isLoading = false, dashboard = null)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun MisPrestamosDetailScreenPreview2() {
    FortunaTheme {
        MisPrestamosDetailScreen(
            state = MisPrestamosUiState(
                isLoading = false,
                errorMessage = null,
                dashboard = Dashboard(
                    puntosDisponibles = 120.0,
                    puntosGarantia = 50.0,
                    puntosActivar = 10.0,
                    prestamoEstado = "En desembolso",
                    prestamoVencimiento = "28/03/2026",
                    tienePrestamo = true,
                    validado = true,

                    prestamo = Prestamo(
                        capitalPorPagar = 400.0,
                        capitalPagado = 20.00,
                        cuotasPagadas = 2,
                        montoInicial = 500.0,
                        plazoCuotas = 8,
                        montoSgtePago = 87.7,
                        vencimientoSgtePago = "28/03/2026",
                        montoPrestamo = 500.0,
                        montoLiquidar = 0.00,
                        deudaTotalAtrasada = 0.00,
                        tea = "39.9%",
                        tcea = "157.74%"
                    )
                )
            )
        )
    }
}
