package com.fortuna.customerfortuna.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.fortuna.customerfortuna.ui.theme.stepActiveColor
import com.fortuna.customerfortuna.ui.theme.stepInactiveColor

@Composable
fun CustomStepHeaderTopBar(
    step: Int,
    totalSteps: Int,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    horizontalPadding: Dp = 20.dp
) {
    val cs = MaterialTheme.colorScheme
    val safeTotalSteps = totalSteps.coerceAtLeast(1)
    val safeStep = step.coerceIn(1, safeTotalSteps)

    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(cs.background)
            .statusBarsPadding()
            .padding(horizontal = horizontalPadding, vertical = 10.dp)
            .heightIn(min = 40.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        CustomBackButton(
            label = "Atrás",
            onClick = onBack,
            modifier = Modifier.heightIn(min = 36.dp)
        )

        Spacer(Modifier.width(12.dp))

        SegmentedProgressBar(
            modifier = Modifier.weight(1f),
            step = safeStep,
            total = safeTotalSteps,
            active = stepActiveColor(),
            inactive = stepInactiveColor()
        )

        Spacer(Modifier.width(10.dp))

        Text(
            text = "$safeStep/$safeTotalSteps",
            style = MaterialTheme.typography.labelLarge,
            color = cs.onSurfaceVariant,
            fontWeight = FontWeight.SemiBold
        )
    }
}
