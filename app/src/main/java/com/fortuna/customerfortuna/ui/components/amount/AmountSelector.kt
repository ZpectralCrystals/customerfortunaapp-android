package com.fortuna.customerfortuna.ui.components.amount

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun AmountSelector(
    amount: Int,
    onAmountChange: (Int) -> Unit,
    onPlus: () -> Unit,
    onMinus: () -> Unit,
    canPlus: Boolean = true,
    canMinus: Boolean = amount > 0,
    currencyPrefix: String = "S/"
) {
    val outline = MaterialTheme.colorScheme.outlineVariant
    val text = MaterialTheme.colorScheme.onSurface
    val subtle = MaterialTheme.colorScheme.onSurfaceVariant

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        StepButton(symbol = "–", enabled = canMinus, onClick = onMinus)

        Spacer(modifier = Modifier.width(10.dp))

        Row(
            modifier = Modifier
                .weight(1f)
                .height(46.dp)
                .border(1.dp, outline, RoundedCornerShape(12.dp))
                .background(MaterialTheme.colorScheme.surface, RoundedCornerShape(12.dp))
                .padding(horizontal = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = currencyPrefix,
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                color = text
            )

            Spacer(modifier = Modifier.width(8.dp))

            BasicTextField(
                value = if (amount == 0) "" else amount.toString(),
                onValueChange = { raw ->
                    val cleaned = raw.filter { it.isDigit() }
                    onAmountChange(cleaned.toIntOrNull() ?: 0)
                },
                modifier = Modifier.weight(1f),
                singleLine = true,
                cursorBrush = SolidColor(text),
                textStyle = TextStyle(
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = text,
                    textAlign = TextAlign.Center
                ),
                decorationBox = { inner ->
                    Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                        if (amount == 0) {
                            Text(
                                text = "0",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = subtle
                            )
                        }
                        inner()
                    }
                }
            )
        }

        Spacer(modifier = Modifier.width(10.dp))

        StepButton(symbol = "+", enabled = canPlus, onClick = onPlus)
    }
}
