package com.br.digitalbank.presentation.features.signin.presentation.state

data class SignInUiState(
    val email: String = "",
    val password: String = "",
    val isPasswordVisible: Boolean = false,
    val isLoading: Boolean = false,
    val isSignInEnabled: Boolean = false,
)