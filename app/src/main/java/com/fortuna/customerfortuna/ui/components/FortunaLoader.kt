package com.fortuna.customerfortuna.ui.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.fortuna.customerfortuna.R
import com.fortuna.customerfortuna.ui.theme.FortunaTheme

@Composable
fun FortunaLoader(
    modifier: Modifier = Modifier,
    size: Dp = 56.dp,
    rotationDurationMs: Int = 900
) {
    val infinite = rememberInfiniteTransition(label = "fortuna-loader")

    val rotation by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = rotationDurationMs,
                easing = LinearEasing
            )
        ),
        label = "rotation"
    )

    Image(
        painter = painterResource(id = R.drawable.ic_fortuna_loader),
        contentDescription = null,
        modifier = modifier
            .size(size)
            .rotate(rotation)
    )
}

@Preview(showBackground = true)
@Composable
fun FortunaLoaderPreview() {
    FortunaTheme {
        FortunaLoader()
    }
}
