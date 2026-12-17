package com.br.digitalbank.presentation.features.signin.presentation

import androidx.lifecycle.ViewModel
import com.br.digitalbank.presentation.features.signin.presentation.state.SignInUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class SignInViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(SignInUiState())
    val uiState: StateFlow<SignInUiState> = _uiState.asStateFlow()

    fun onEmailChange(email: String) {
        _uiState.update { current ->
            current.copy(
                email = email,
                isSignInEnabled = isSignInFormValid(email, current.password),
            )
        }
    }

    fun onPasswordChange(password: String) {
        _uiState.update { current ->
            current.copy(
                password = password,
                isSignInEnabled = isSignInFormValid(current.email, password),
            )
        }
    }

    fun onTogglePasswordVisibility() {
        _uiState.update { it.copy(isPasswordVisible = !it.isPasswordVisible) }
    }

    fun onSignInClick() {
        val state = _uiState.value
        if (!state.isSignInEnabled || state.isLoading) return

        // Login de verdade virá depois (repositório + DI).
        _uiState.update { it.copy(isLoading = true) }
        _uiState.update { it.copy(isLoading = false) }
    }

    private fun isSignInFormValid(email: String, password: String): Boolean {
        return email.isNotBlank() && password.length >= 6
    }
}