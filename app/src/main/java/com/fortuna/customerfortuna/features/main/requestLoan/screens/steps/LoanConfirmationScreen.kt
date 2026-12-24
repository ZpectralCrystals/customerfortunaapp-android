package com.fortuna.customerfortuna.features.main.requestLoan.screens.steps

import com.fortuna.customerfortuna.ui.components.CustomStepHeaderTopBar
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withLink
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.BorderStroke
import androidx.compose.material3.HorizontalDivider
import com.fortuna.customerfortuna.R
import com.fortuna.customerfortuna.ui.components.CustomButton
import com.fortuna.customerfortuna.ui.components.ErrorDialog
import com.fortuna.customerfortuna.ui.components.FortunaCheckbox
import com.fortuna.customerfortuna.ui.components.FortunaLoader
import com.fortuna.customerfortuna.ui.components.TermsAndConditionsDialog
import com.fortuna.customerfortuna.ui.components.rememberHtmlFromAssets
import com.fortuna.customerfortuna.ui.components.rememberTermsAndConditionsDialogController
import com.fortuna.customerfortuna.ui.theme.FortunaTheme
import com.fortuna.customerfortuna.ui.theme.StatusColors

@Composable
fun LoanConfirmationScreen(
    uiState: LoanConfirmationUiState,
    onBack: () -> Unit,
    onContractAcceptedChange: (Boolean) -> Unit,
    onTermsAcceptedChange: (Boolean) -> Unit,
    onConfirm: () -> Unit,
    onDismissError: () -> Unit,
    onGoHome: () -> Unit
) {
    val cs = MaterialTheme.colorScheme
    val context = LocalContext.current
    val scrollState = rememberScrollState()
    val contractHtml = rememberHtmlFromAssets(context, "contrato_credito_2.html")
    val dialogController = rememberTermsAndConditionsDialogController()
    val contractLinkStyles = TextLinkStyles(
        style = SpanStyle(
            color = cs.primary,
            fontWeight = FontWeight.Bold,
            textDecoration = TextDecoration.Underline
        )
    )

    // Cambios de color aplicados aquí
    val accentIndigo = StatusColors.Indigo
    val softIndigoBg = StatusColors.IndigoBackground
    val cardBorder = StatusColors.IndigoBorder

    Scaffold(
        containerColor = cs.background,
        topBar = {
            CustomStepHeaderTopBar(
                step = uiState.step,
                totalSteps = uiState.totalSteps,
                onBack = onBack
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {

            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(scrollState)
                    .padding(horizontal = 16.dp)
            ) {

                Spacer(Modifier.height(14.dp))

                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = cs.surface,
                    tonalElevation = 0.dp,
                    shadowElevation = 0.dp,
                    border = BorderStroke(1.dp, cardBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {

                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = softIndigoBg,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = "CONFIRMA SOLICITUD PRÉSTAMO",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.ExtraBold,
                                color = accentIndigo,
                                modifier = Modifier.padding(vertical = 12.dp, horizontal = 12.dp)
                            )
                        }

                        Spacer(Modifier.height(16.dp))

                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(120.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Image(
                                painter = painterResource(R.drawable.ic_loan_p),
                                contentDescription = null,
                                modifier = Modifier.size(92.dp)
                            )
                        }

                        Spacer(Modifier.height(10.dp))

                        SectionTitle("Datos del préstamo")
                        Spacer(Modifier.height(10.dp))

                        KeyValue(label = "Monto del préstamo", value = uiState.loanAmount)
                        KeyValue(label = "Monto de cuota", value = uiState.installmentAmount)
                        KeyValue(label = "Tipo de cuota", value = uiState.installmentType)
                        KeyValue(label = "Cuotas", value = uiState.installments)
                        KeyValue(label = "Tasa efectiva anual (TEA)", value = uiState.tea)
                        KeyValue(label = "Comisión por cierre de crédito", value = uiState.closingFee)
                        KeyValue(label = "Tasa de Costo Efectiva Anual - TCEA", value = uiState.tcea)
                        KeyValue(label = "Producto crediticio", value = uiState.creditProduct)

                        Spacer(Modifier.height(18.dp))
                        HorizontalDivider(color = cardBorder)
                        Spacer(Modifier.height(18.dp))

                        SectionTitle("Cuenta Bancaria")
                        Spacer(Modifier.height(10.dp))

                        KeyValue(label = "Forma de desembolso", value = uiState.disbursementMethod)
                        KeyValue(label = "Banco", value = uiState.bankName)
                        KeyValue(label = "Cuenta:", value = uiState.accountNumber)
                        KeyValue(label = "CCI:", value = uiState.cci)
                        KeyValue(label = "Titular de la cuenta", value = uiState.accountHolder)

                        Spacer(Modifier.height(8.dp))

                        /*Text(
                            text = uiState.paymentInfo,
                            style = MaterialTheme.typography.bodySmall,
                            color = cs.onSurfaceVariant
                        )*/
                    }
                }

                Spacer(Modifier.height(14.dp))

                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = softIndigoBg,
                    border = BorderStroke(1.dp, cardBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Filled.Info,
                                contentDescription = null,
                                tint = accentIndigo
                            )
                            Spacer(Modifier.width(10.dp))
                            Text(
                                text = "Pago de cuotas",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.ExtraBold,
                                color = accentIndigo
                            )
                        }

                        Spacer(Modifier.height(10.dp))

                        Text(
                            text = uiState.paymentInfo,
                            style = MaterialTheme.typography.bodyMedium,
                            color = cs.onBackground
                        )

                        Spacer(Modifier.height(14.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.Top
                        ) {
                            FortunaCheckbox(
                                checked = uiState.contractAccepted,
                                enabled = !uiState.isLoading,
                                onCheckedChange = onContractAcceptedChange
                            )

                            Spacer(Modifier.width(10.dp))

                            ContractLinkText(
                                linkStyles = contractLinkStyles,
                                onContractClick = {
                                    dialogController.showHtml("Contrato de Crédito", contractHtml)
                                },
                                modifier = Modifier.padding(top = 12.dp)
                            )
                        }

                        Spacer(Modifier.height(14.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.Top
                        ) {
                            FortunaCheckbox(
                                checked = uiState.termsAccepted,
                                enabled = !uiState.isLoading,
                                onCheckedChange = onTermsAcceptedChange
                            )

                            Spacer(Modifier.width(10.dp))

                            Text(
                                text = "Estoy conforme con la información proporcionada por el contrato",
                                style = MaterialTheme.typography.bodyMedium,
                                color = cs.onBackground,
                                modifier = Modifier.padding(top = 12.dp)
                            )
                        }
                    }
                }

                Spacer(Modifier.height(16.dp))
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .padding(bottom = 16.dp, top = 8.dp)
            ) {
                CustomButton(
                    label = "Confirmar",
                    enabled = uiState.canConfirm && !uiState.isLoading,
                    onClick = onConfirm
                )
            }
        }

        ErrorDialog(
            show = uiState.showBackendError,
            onDismiss = onDismissError,
            onGoHome = onGoHome,
            message = uiState.backendErrorMessage
        )

        if (uiState.isLoading) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                FortunaLoader(size = 64.dp)
            }
        }

        TermsAndConditionsDialog(controller = dialogController)
    }
}

@Composable
private fun SectionTitle(text: String) {
    val cs = MaterialTheme.colorScheme
    Text(
        text = text,
        style = MaterialTheme.typography.titleLarge,
        fontWeight = FontWeight.ExtraBold,
        color = cs.onBackground
    )
}

@Composable
private fun KeyValue(label: String, value: String) {
    val cs = MaterialTheme.colorScheme
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = cs.onSurfaceVariant
        )
        Spacer(Modifier.height(2.dp))
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.SemiBold,
            color = cs.onBackground
        )
        Spacer(Modifier.height(10.dp))
    }
}

@Composable
private fun ContractLinkText(
    linkStyles: TextLinkStyles,
    onContractClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val cs = MaterialTheme.colorScheme
    val annotatedString = buildAnnotatedString {
        withLink(
            LinkAnnotation.Clickable(
                tag = "contract",
                styles = linkStyles,
                linkInteractionListener = { onContractClick() }
            )
        ) {
            append("Contrato del crédito")
        }
    }

    Text(
        text = annotatedString,
        style = MaterialTheme.typography.bodyMedium.copy(color = cs.onBackground),
        modifier = modifier,
    )
}

@Preview(showBackground = true)
@Composable
private fun LoanConfirmationPreview_Disabled() {
    FortunaTheme {
        LoanConfirmationScreen(
            uiState = LoanConfirmationUiState(
                contractAccepted = false,
                termsAccepted = false,
                canConfirm = false
            ),
            onBack = {},
            onContractAcceptedChange = {},
            onTermsAcceptedChange = {},
            onConfirm = {},
            onDismissError = {},
            onGoHome = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun LoanConfirmationPreview_Enabled() {
    FortunaTheme {
        LoanConfirmationScreen(
            uiState = LoanConfirmationUiState(
                contractAccepted = true,
                termsAccepted = true,
                canConfirm = true
            ),
            onBack = {},
            onContractAcceptedChange = {},
            onTermsAcceptedChange = {},
            onConfirm = {},
            onDismissError = {},
            onGoHome = {}
        )
    }
}
