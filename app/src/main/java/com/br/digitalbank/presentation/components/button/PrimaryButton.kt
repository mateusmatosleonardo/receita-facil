package com.br.digitalbank.presentation.components.button

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.br.digitalbank.ui.theme.AppFontSize
import com.br.digitalbank.ui.theme.DigitalBankTheme
import com.br.digitalbank.ui.theme.PoppinsFontFamily

private val PrimaryButtonHeight = 56.dp
private val PrimaryButtonShape = RoundedCornerShape(percent = 16)

@Composable
fun PrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    isLoading: Boolean = false,
) {
    val isInteractionEnabled = enabled && !isLoading

    Button(
        onClick = onClick,
        modifier = modifier.height(PrimaryButtonHeight),
        enabled = isInteractionEnabled,
        shape = PrimaryButtonShape,
        colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary,
            disabledContainerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.38f),
            disabledContentColor = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.38f),
        ),
        elevation = ButtonDefaults.buttonElevation(
            defaultElevation = 0.dp,
            pressedElevation = 0.dp,
            disabledElevation = 0.dp,
            focusedElevation = 0.dp,
            hoveredElevation = 0.dp,
        ),
        contentPadding = PaddingValues(horizontal = 24.dp),
    ) {
        if (isLoading) {
            CircularProgressIndicator(
                modifier = Modifier.size(24.dp),
                color = MaterialTheme.colorScheme.onPrimary,
                strokeWidth = 2.dp,
            )
        } else {
            Text(
                text = text,
                fontFamily = PoppinsFontFamily,
                fontWeight = FontWeight.SemiBold,
                fontSize = AppFontSize.Size16,
            )
        }
    }
}

@Preview
@Composable
private fun PrimaryButtonPreview() {
    DigitalBankTheme {
        PrimaryButton(
            text = "Sign Up",
            onClick = {},
        )
    }
}

@Preview
@Composable
private fun PrimaryButtonDisabledPreview() {
    DigitalBankTheme {
        PrimaryButton(
            text = "Sign Up",
            onClick = {},
            enabled = false,
        )
    }
}