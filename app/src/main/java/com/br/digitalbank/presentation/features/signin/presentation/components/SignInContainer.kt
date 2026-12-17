package com.br.digitalbank.presentation.features.signin.presentation.components

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.RemoveRedEye
import androidx.compose.material.icons.filled.VpnKey
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.br.digitalbank.presentation.components.textfield.TextEntryModule
import com.br.digitalbank.ui.theme.DigitalBankTheme

@Composable
fun SignInContainer(
    modifier: Modifier = Modifier,
    isLoading: Boolean,
    emailValue: String,
    passwordValue: String,
    buttonEnabled: Boolean,
    onEmailChanged: (String) -> Unit,
    onPasswordChanged: (String) -> Unit,
    onButtonClick: () -> Unit,
    onTrailingPasswordIconClick: () -> Unit,
    onTrailingPasswordRepeatedIconClick: () -> Unit,
) {
    Column(
        modifier = Modifier,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        TextEntryModule(
            modifier = Modifier.fillMaxWidth(),
            description = "Email",
            hint = "example@email.com",
            leadingIcon = Icons.Default.Email,
            textValue = emailValue,
            onValueChange = onEmailChanged,
            textColor = MaterialTheme.colorScheme.onSurfaceVariant,
            cursorColor = MaterialTheme.colorScheme.onSurfaceVariant,
            imeAction = ImeAction.Next,
            trailingIcon = null,
            onTrailingIconClick = null
        )

        TextEntryModule(
            modifier = Modifier.fillMaxWidth(),
            description = "Senha",
            hint = "********",
            leadingIcon = Icons.Default.VpnKey,
            textValue = passwordValue,
            onValueChange = onPasswordChanged,
            textColor = MaterialTheme.colorScheme.onSurfaceVariant,
            cursorColor = MaterialTheme.colorScheme.onSurfaceVariant,
            imeAction = ImeAction.Next,
            trailingIcon = Icons.Default.RemoveRedEye,
            onTrailingIconClick = onTrailingPasswordIconClick
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun SignInContainerPreview() {
    DigitalBankTheme {
        SignInContainer(
            emailValue = "",
            passwordValue = "",
            buttonEnabled = true,
            onEmailChanged = {},
            onPasswordChanged = {},
            onButtonClick = { /*TODO*/ },
            onTrailingPasswordIconClick = { /*TODO*/ },
            onTrailingPasswordRepeatedIconClick = { /*TODO*/ },
            isLoading = false
        )
    }
}