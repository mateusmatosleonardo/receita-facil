package com.br.digitalbank.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import com.br.digitalbank.presentation.navigation.screens.Screens

@Composable
fun RootHost(
    startDestination: Screens,
    navController: NavHostController
) {
    NavHost(startDestination = startDestination, navController = navController) {

    }
}