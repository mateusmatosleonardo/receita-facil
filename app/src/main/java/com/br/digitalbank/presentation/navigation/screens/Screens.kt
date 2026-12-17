package com.br.digitalbank.presentation.navigation.screens

import kotlinx.serialization.Serializable

@Serializable
sealed interface Screens {
    @Serializable
    data object SignInScreen : Screens

    @Serializable
    data object SignUpScreen : Screens
}
