package com.br.digitalbank.features.signin.domain.repository

import com.br.digitalbank.features.signin.domain.model.SignInInputModel
import com.br.digitalbank.features.signin.domain.model.SignInResult

interface SignInRepository {
    suspend fun signIn(input: SignInInputModel): SignInResult
}
