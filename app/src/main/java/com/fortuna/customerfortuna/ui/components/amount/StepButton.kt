package com.fortuna.customerfortuna.ui.components.amount

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun StepButton(
    symbol: String,
    enabled: Boolean = true,
    onClick: () -> Unit
) {
    val bg = if (enabled) MaterialTheme.colorScheme.onBackground
    else MaterialTheme.colorScheme.outlineVariant

    val content = if (enabled) MaterialTheme.colorScheme.background
    else MaterialTheme.colorScheme.onSurfaceVariant

    Box(
        modifier = Modifier
            .size(46.dp)
            .background(bg, RoundedCornerShape(12.dp))
            .clickable(enabled = enabled, onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = symbol,
            fontSize = 18.sp,
            fontWeight = FontWeight.Black,
            color = content
        )
    }
}
