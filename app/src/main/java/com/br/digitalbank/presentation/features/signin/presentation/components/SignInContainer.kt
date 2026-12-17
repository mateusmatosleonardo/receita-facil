package com.br.digitalbank.presentation.features.signin.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.RemoveRedEye
import androidx.compose.material.icons.filled.VpnKey
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.br.digitalbank.presentation.components.button.PrimaryButton
import com.br.digitalbank.presentation.components.textfield.AppTextField
import com.br.digitalbank.ui.theme.DigitalBankTheme

@Composable
fun SignInContainer(
    modifier: Modifier = Modifier,
    email: String,
    password: String,
    isPasswordVisible: Boolean,
    isLoading: Boolean,
    isSignInEnabled: Boolean,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onSignInClick: () -> Unit,
    onTogglePasswordVisibility: () -> Unit,
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(20.dp),
    ) {
        AppTextField(
            modifier = Modifier.fillMaxWidth(),
            label = "Email",
            hint = "examplo@email.com",
            leadingIcon = Icons.Default.Email,
            value = email,
            onValueChange = onEmailChange,
            textColor = MaterialTheme.colorScheme.onSurfaceVariant,
            cursorColor = MaterialTheme.colorScheme.onSurfaceVariant,
            imeAction = ImeAction.Next,
            trailingIcon = null,
            onTrailingIconClick = null,
        )

        AppTextField(
            modifier = Modifier.fillMaxWidth(),
            label = "Senha",
            hint = "********",
            leadingIcon = Icons.Default.VpnKey,
            value = password,
            onValueChange = onPasswordChange,
            textColor = MaterialTheme.colorScheme.onSurfaceVariant,
            cursorColor = MaterialTheme.colorScheme.onSurfaceVariant,
            imeAction = ImeAction.Done,
            visualTransformation = if (isPasswordVisible) {
                VisualTransformation.None
            } else {
                PasswordVisualTransformation()
            },
            trailingIcon = Icons.Default.RemoveRedEye,
            onTrailingIconClick = onTogglePasswordVisibility,
        )

        PrimaryButton(
            text = "Entrar",
            onClick = onSignInClick,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 20.dp),
            enabled = isSignInEnabled,
            isLoading = isLoading,
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun SignInContainerPreview() {
    DigitalBankTheme {
        SignInContainer(
            email = "",
            password = "",
            isPasswordVisible = false,
            isLoading = false,
            isSignInEnabled = true,
            onEmailChange = {},
            onPasswordChange = {},
            onSignInClick = {},
            onTogglePasswordVisibility = {},
        )
    }
}