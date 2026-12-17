package com.br.digitalbank.presentation.features.signin.presentation

import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.br.digitalbank.presentation.features.signin.presentation.components.SignInContent

@Composable
fun SignInScreen(
    onNavigateToSignUp: () -> Unit = {},
    viewModel: SignInViewModel = viewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold { paddingValues ->
        SignInContent(
            modifier = Modifier,
            paddingValues = paddingValues,
            email = uiState.email,
            password = uiState.password,
            isPasswordVisible = uiState.isPasswordVisible,
            isLoading = uiState.isLoading,
            isSignInEnabled = uiState.isSignInEnabled,
            onSignInClick = viewModel::onSignInClick,
            onNavigateToSignUp = onNavigateToSignUp,
            onEmailChange = viewModel::onEmailChange,
            onPasswordChange = viewModel::onPasswordChange,
            onTogglePasswordVisibility = viewModel::onTogglePasswordVisibility,
        )
    }
}