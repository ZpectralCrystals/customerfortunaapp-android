package com.fortuna.customerfortuna.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun OtpInputBoxes(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    length: Int = 6,
    isError: Boolean = false,
    enabled: Boolean = true,
    autoFocus: Boolean = true,
    clearFocusOnComplete: Boolean = true,
    onUserInput: () -> Unit = {},
    boxWidth: Dp = 48.dp,
    boxHeight: Dp = 58.dp,
    cornerRadius: Dp = 12.dp,
    spacing: Dp = 10.dp,
) {
    val cs = MaterialTheme.colorScheme
    val focusManager = LocalFocusManager.current
    val focusRequester = remember { FocusRequester() }

    val digits = value.filter(Char::isDigit).take(length)

    BasicTextField(
        value = digits,
        enabled = enabled,
        onValueChange = { input ->
            onUserInput()
            val clean = input.filter(Char::isDigit).take(length)
            onValueChange(clean)
            if (clearFocusOnComplete && clean.length == length) {
                focusManager.clearFocus()
            }
        },
        modifier = modifier
            .wrapContentWidth(Alignment.CenterHorizontally)
            .focusRequester(focusRequester)
            .clickable(enabled = enabled) { focusRequester.requestFocus() },

        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Number,
            imeAction = ImeAction.Done
        ),
        keyboardActions = KeyboardActions(
            onDone = { focusManager.clearFocus() }
        ),
        textStyle = TextStyle(color = androidx.compose.ui.graphics.Color.Transparent),
        cursorBrush = SolidColor(androidx.compose.ui.graphics.Color.Transparent),
        decorationBox = {
            val borderColor = if (isError) cs.error else cs.outline

            Row(
                modifier = Modifier.wrapContentWidth(),
                horizontalArrangement = Arrangement.spacedBy(spacing)
            ) {

                repeat(length) { index ->
                    val ch = digits.getOrNull(index)?.toString() ?: ""

                    Box(
                        modifier = Modifier
                            .width(boxWidth)
                            .height(boxHeight)
                            .border(
                                1.dp,
                                borderColor,
                                androidx.compose.foundation.shape.RoundedCornerShape(cornerRadius)
                            )
                            .background(
                                cs.background,
                                androidx.compose.foundation.shape.RoundedCornerShape(cornerRadius)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = ch,
                            textAlign = TextAlign.Center,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Medium,
                            color = if (enabled) cs.onBackground else cs.onSurfaceVariant
                        )
                    }
                }
            }
        }
    )

    LaunchedEffect(autoFocus, enabled) {
        if (autoFocus && enabled) focusRequester.requestFocus()
    }
}
