package com.br.digitalbank.presentation.navigation.screens

import kotlinx.serialization.Serializable

sealed interface Screens {
    @Serializable
    data object LoginScreen: Screens

    @Serializable
    data object RegisterScreen: Screens
}
