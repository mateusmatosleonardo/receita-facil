package com.br.digitalbank.presentation.features.signup.presentation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.br.digitalbank.presentation.features.signup.presentation.components.SignUpContainer

@Composable
fun SignUpScreen() {
    Scaffold { paddingValues ->
        SignUpContainer(
            modifier = Modifier.padding(paddingValues),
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