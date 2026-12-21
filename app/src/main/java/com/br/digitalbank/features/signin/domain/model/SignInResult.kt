package com.br.digitalbank.features.signin.domain.model

sealed interface SignInResult {
    data class Success(val accessToken: String) : SignInResult

    data class Error(val type: SignInError) : SignInResult
}

sealed interface SignInError {
    data object InvalidInput : SignInError

    data class Network(val message: String) : SignInError

    data class Http(val code: Int, val message: String) : SignInError

    data class Unknown(val message: String) : SignInError
}
