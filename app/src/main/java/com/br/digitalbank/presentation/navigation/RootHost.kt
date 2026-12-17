package com.br.digitalbank.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.br.digitalbank.presentation.features.signin.presentation.SignInScreen
import com.br.digitalbank.presentation.features.signup.presentation.SignUpScreen
import com.br.digitalbank.presentation.navigation.screens.Screens

@Composable
fun RootHost(
    startDestination: Screens,
    navController: NavHostController,
) {
    NavHost(
        navController = navController,
        startDestination = startDestination,
    ) {
        composable<Screens.SignInScreen> {
            SignInScreen(
                onNavigateToSignUp = {
                    navController.navigate(Screens.SignUpScreen)
                },
            )
        }
        composable<Screens.SignUpScreen> {
            SignUpScreen()
        }
    }
}