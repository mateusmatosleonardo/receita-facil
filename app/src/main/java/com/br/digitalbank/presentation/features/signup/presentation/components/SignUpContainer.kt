package com.br.digitalbank.presentation.features.signup.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.RemoveRedEye
import androidx.compose.material.icons.filled.VpnKey
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.br.digitalbank.presentation.components.button.PrimaryButton
import com.br.digitalbank.presentation.components.textfield.AppTextField
import com.br.digitalbank.ui.theme.DigitalBankTheme

@Composable
fun SignUpContainer(
    modifier: Modifier = Modifier,
    name: String,
    phone: String,
    email: String,
    password: String,
    isLoading: Boolean,
    isSignUpEnabled: Boolean,
    onNameChange: (String) -> Unit,
    onPhoneChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onSignUpClick: () -> Unit,
    onTogglePasswordVisibility: () -> Unit,
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        AppTextField(
            modifier = Modifier.fillMaxWidth(),
            label = "Nome Completo",
            hint = "Seu nome completo",
            leadingIcon = Icons.Default.Person,
            value = name,
            onValueChange = onNameChange,
            textColor = MaterialTheme.colorScheme.onSurfaceVariant,
            cursorColor = MaterialTheme.colorScheme.onSurfaceVariant,
            imeAction = ImeAction.Next,
            trailingIcon = null,
            onTrailingIconClick = null,
        )

        AppTextField(
            modifier = Modifier.fillMaxWidth(),
            label = "Telefone",
            hint = "(00) 00000-0000",
            leadingIcon = Icons.Default.Phone,
            value = phone,
            onValueChange = onPhoneChange,
            textColor = MaterialTheme.colorScheme.onSurfaceVariant,
            cursorColor = MaterialTheme.colorScheme.onSurfaceVariant,
            imeAction = ImeAction.Next,
            keyboardType = KeyboardType.Phone,
            trailingIcon = null,
            onTrailingIconClick = null,
        )

        AppTextField(
            modifier = Modifier.fillMaxWidth(),
            label = "Email",
            hint = "example@email.com",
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
            trailingIcon = Icons.Default.RemoveRedEye,
            onTrailingIconClick = onTogglePasswordVisibility,
        )

        PrimaryButton(
            text = "Cadastrar",
            onClick = onSignUpClick,
            modifier = Modifier.fillMaxWidth(),
            enabled = isSignUpEnabled,
            isLoading = isLoading,
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun SignUpContainerPreview() {
    DigitalBankTheme {
        SignUpContainer(
            name = "",
            phone = "",
            email = "",
            password = "",
            isLoading = false,
            isSignUpEnabled = true,
            onNameChange = {},
            onPhoneChange = {},
            onEmailChange = {},
            onPasswordChange = {},
            onSignUpClick = {},
            onTogglePasswordVisibility = {},
        )
    }
}