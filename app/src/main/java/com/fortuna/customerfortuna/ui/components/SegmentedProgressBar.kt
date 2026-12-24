package com.fortuna.customerfortuna.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun SegmentedProgressBar(
    modifier: Modifier = Modifier,
    step: Int,
    total: Int,
    active: androidx.compose.ui.graphics.Color,
    inactive: androidx.compose.ui.graphics.Color
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        for (i in 1..total) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(6.dp)
                    .clip(CircleShape)
                    .background(if (i <= step) active else inactive)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SegmentedProgressBarPreviewComplete() {
    MaterialTheme {
        SegmentedProgressBar(
            step = 4,
            total = 5,
            active = MaterialTheme.colorScheme.primary,
            inactive = MaterialTheme.colorScheme.surfaceVariant,
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        )
    }
}