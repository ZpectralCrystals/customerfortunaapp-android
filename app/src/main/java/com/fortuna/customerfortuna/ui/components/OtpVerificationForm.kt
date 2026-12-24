package com.fortuna.customerfortuna.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun OtpVerificationScreen(
    title: String,
    subtitle: String,
    otpValue: String,
    onOtpChange: (String) -> Unit,
    isError: Boolean,
    errorText: String?,
    primaryLabel: String,
    primaryEnabled: Boolean,
    onPrimaryClick: () -> Unit,
    resendLabel: String,
    resendEnabled: Boolean,
    onResendClick: () -> Unit,
    onBack: () -> Unit,
) {
    val cs = MaterialTheme.colorScheme

    Scaffold(
        containerColor = cs.background,
        topBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(cs.background)
                    .statusBarsPadding()
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                CustomBackButton(
                    onClick = onBack,
                    modifier = Modifier.heightIn(min = 36.dp)
                )
            }
        }
    ) { inner ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(inner)
                .padding(horizontal = 16.dp)
        ) {
            Spacer(Modifier.height(26.dp))

            Text(
                text = title,
                fontSize = 24.sp,
                fontWeight = FontWeight.SemiBold,
                color = cs.onBackground,
                lineHeight = 30.sp
            )

            Spacer(Modifier.height(10.dp))

            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = cs.onSurfaceVariant
            )

            Spacer(Modifier.height(26.dp))

            OtpInputBoxes(
                value = otpValue,
                onValueChange = onOtpChange,
                modifier = Modifier.fillMaxWidth(),
                length = 6,
                isError = isError,
                enabled = true,
                autoFocus = true
            )

            Spacer(Modifier.height(14.dp))

            if (isError && !errorText.isNullOrBlank()) {
                Text(
                    text = errorText,
                    style = MaterialTheme.typography.bodySmall,
                    color = cs.error
                )
            }

            Spacer(Modifier.weight(1f))

            Column(modifier = Modifier.navigationBarsPadding()) {
                CustomButton(
                    label = primaryLabel,
                    enabled = primaryEnabled,
                    onClick = onPrimaryClick
                )

                Spacer(Modifier.height(12.dp))

                OutlinedButton(
                    onClick = onResendClick,
                    enabled = resendEnabled,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    shape = RoundedCornerShape(28.dp)
                ) {
                    Text(resendLabel)
                }

                Spacer(Modifier.height(22.dp))
            }
        }
    }
}
