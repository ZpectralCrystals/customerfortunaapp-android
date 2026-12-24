package com.fortuna.customerfortuna.features.main.requestLoan

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.fortuna.customerfortuna.R
import com.fortuna.customerfortuna.ui.components.CustomButton
import com.fortuna.customerfortuna.ui.components.FortunaLoader
import com.fortuna.customerfortuna.ui.components.amount.AmountSelector
import com.fortuna.customerfortuna.ui.theme.FortunaTheme

@Composable
fun RequestLoanTabScreen(
    modifier: Modifier = Modifier,
    innerPadding: PaddingValues = PaddingValues(0.dp),
    vm: RequestLoanViewModel
) {
    val state by vm.uiState.collectAsState()

    LaunchedEffect(vm) {
        vm.ensurePrestamoValidacionLoaded()
    }

    RequestLoanTabContent(
        modifier = modifier,
        innerPadding = innerPadding,
        state = state,
        onAmountChange = vm::onAmountChange,
        onMinus = vm::onMinus,
        onPlus = vm::onPlus,
        onSubmit = vm::onSubmit
    )
}

@Composable
fun RequestLoanTabContent(
    modifier: Modifier = Modifier,
    innerPadding: PaddingValues = PaddingValues(0.dp),
    state: RequestLoanUiState,
    onAmountChange: (Int) -> Unit,
    onMinus: () -> Unit,
    onPlus: () -> Unit,
    onSubmit: () -> Unit
) {
    val screenBg = MaterialTheme.colorScheme.surface

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(screenBg)
            .padding(innerPadding)
    ) {
        // 👉 REGLA DE RENDERIZADO CONDICIONAL
        if (state.isLoading) {
            // Pantalla 3 del mockup: Fondo blanco limpio solo con el loader al centro
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                FortunaLoader(size = 64.dp)
            }
        } else {
            // Pantallas 1 y 2 del mockup: Contenido del formulario
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 18.dp)
            ) {
                Spacer(modifier = Modifier.height(14.dp))

                Image(
                    painter = painterResource(id = R.drawable.request_loan_header),
                    contentDescription = null,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(250.dp)
                        .clip(RoundedCornerShape(18.dp)),
                    contentScale = ContentScale.Crop
                )

                Spacer(modifier = Modifier.height(14.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Image(
                        painter = painterResource(id = R.drawable.ic_money_bag),
                        contentDescription = null,
                        modifier = Modifier.size(22.dp)
                    )

                    Spacer(modifier = Modifier.width(10.dp))

                    Text(
                        text = "Solicitar préstamo",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.ExtraBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "Cantidad a solicitar",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Spacer(modifier = Modifier.height(10.dp))

                AmountSelector(
                    amount = state.amount,
                    onAmountChange = onAmountChange,
                    onMinus = onMinus,
                    onPlus = onPlus,
                    canMinus = state.canMinus,
                    canPlus = state.canPlus
                )

                if (state.error != null) {
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = state.error,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.error
                    )
                }

                Spacer(modifier = Modifier.height(18.dp))

                CustomButton(
                    label = "Solicitar préstamo",
                    enabled = state.canSubmit,
                    onClick = onSubmit
                )

                state.prestamoValidacionMensaje
                    ?.takeIf { state.prestamoHabilitado == false && it.isNotBlank() }
                    ?.let { message ->
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = message,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.error
                        )
                    }

                Spacer(modifier = Modifier.height(30.dp))
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RequestLoanTabScreenPreview() {
    FortunaTheme {
        RequestLoanTabContent(
            state = RequestLoanUiState(
                amount = 1000,
                minAmount = 500,
                maxAmount = 5000,
                isLoading = false // Cambia esto a true en el preview para ver el loader
            ),
            onAmountChange = {},
            onMinus = {},
            onPlus = {},
            onSubmit = {}
        )
    }
}
