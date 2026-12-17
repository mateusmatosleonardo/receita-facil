package com.br.digitalbank.presentation.features.signin.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.br.digitalbank.ui.theme.AppFontSize
import com.br.digitalbank.ui.theme.PoppinsFontFamily

@Composable
fun SignInContent(
    modifier: Modifier,
    paddingValues: PaddingValues,
    email: String,
    password: String,
    isPasswordVisible: Boolean,
    isLoading: Boolean,
    isSignInEnabled: Boolean,
    onSignInClick: () -> Unit,
    onNavigateToSignUp: () -> Unit = {},
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onTogglePasswordVisibility: () -> Unit,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(paddingValues),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
                .padding(top = 38.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.Start,
        ) {
            Text(
                text = "Entrar",
                fontSize = AppFontSize.Size32,
                fontFamily = PoppinsFontFamily,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.onSurface,
            )

            SignInContainer(
                modifier = Modifier.padding(top = 38.dp),
                email = email,
                password = password,
                isPasswordVisible = isPasswordVisible,
                isLoading = isLoading,
                isSignInEnabled = isSignInEnabled,
                onEmailChange = onEmailChange,
                onPasswordChange = onPasswordChange,
                onSignInClick = onSignInClick,
                onTogglePasswordVisibility = onTogglePasswordVisibility,
            )
        }
    }
}