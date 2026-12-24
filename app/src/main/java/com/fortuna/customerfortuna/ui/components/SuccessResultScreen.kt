package com.fortuna.customerfortuna.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.fortuna.customerfortuna.ui.copy.SuccessCopy
import com.fortuna.customerfortuna.ui.theme.FortunaTheme
import com.fortuna.customerfortuna.ui.theme.StatusColors

@Composable
fun SuccessResultScreen(
    title: String,

    infoTitle: String,
    infoDescription: String,
    scheduleLines: List<Pair<String, String>> = emptyList(),

    buttonLabel: String,
    onButtonClick: () -> Unit,

    topDecoration: (@Composable () -> Unit)? = null,
    hero: (@Composable () -> Unit)? = null,

    isLoading: Boolean = false,
    modifier: Modifier = Modifier
) {
    val cs = MaterialTheme.colorScheme

    Scaffold(containerColor = cs.background) { padding ->

        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(Modifier.height(44.dp))

            if (topDecoration != null || hero != null) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(240.dp),
                    contentAlignment = Alignment.Center
                ) {

                    if (topDecoration != null) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize(),
                            contentAlignment = Alignment.TopCenter
                        ) {
                            topDecoration()
                        }
                    }

                    if (hero != null) {
                        hero()
                    }
                }
            }

            Spacer(Modifier.height(18.dp))

            Text(
                text = title,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.ExtraBold,
                color = cs.onBackground,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(22.dp))

            Surface(
                shape = RoundedCornerShape(14.dp),
                color = StatusColors.InfoBackground,
                border = BorderStroke(1.dp, StatusColors.InfoBorder),
                tonalElevation = 0.dp,
                shadowElevation = 0.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Filled.Info,
                            contentDescription = null,
                            tint = StatusColors.Info
                        )
                        Spacer(Modifier.width(8.dp))
                        Text(
                            text = infoTitle,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.ExtraBold,
                            color = StatusColors.Info
                        )
                    }

                    Spacer(Modifier.height(10.dp))

                    Text(
                        text = infoDescription,
                        style = MaterialTheme.typography.bodyMedium,
                        color = cs.onBackground
                    )

                    if (scheduleLines.isNotEmpty()) {
                        Spacer(Modifier.height(14.dp))

                        scheduleLines.forEach { (left, right) ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = left,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = cs.onSurfaceVariant
                                )
                                Text(
                                    text = right,
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.SemiBold,
                                    color = cs.onBackground
                                )
                            }
                            Spacer(Modifier.height(6.dp))
                        }
                    }
                }
            }

            Spacer(Modifier.weight(1f))

            CustomButton(
                label = buttonLabel,
                enabled = !isLoading,
                onClick = onButtonClick
            )

            Spacer(Modifier.height(18.dp))
        }
    }
}

@Preview(showBackground = true, heightDp = 820)
@Composable
private fun SuccessResultScreenPreview() {
    FortunaTheme {
        SuccessResultScreen(
            title = SuccessCopy.TITLE,
            infoTitle = SuccessCopy.INFO_TITLE,
            infoDescription = SuccessCopy.INFO_DESCRIPTION,
            scheduleLines = SuccessCopy.SCHEDULE_LINES,
            buttonLabel = SuccessCopy.PRIMARY_BUTTON,
            onButtonClick = {},
            topDecoration = {

                Box(
                    modifier = Modifier
                        .fillMaxSize(),
                    contentAlignment = Alignment.TopCenter
                ) {  }
            },
            hero = {

                Surface(
                    shape = RoundedCornerShape(999.dp),
                    color = StatusColors.Success.copy(alpha = 0.15f),
                    modifier = Modifier.size(92.dp)
                ) {}
            }
        )
    }
}
