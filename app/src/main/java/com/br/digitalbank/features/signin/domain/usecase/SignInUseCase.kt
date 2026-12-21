package com.br.digitalbank.features.signin.domain.usecase

import com.br.digitalbank.features.signin.domain.model.SignInError
import com.br.digitalbank.features.signin.domain.model.SignInInputModel
import com.br.digitalbank.features.signin.domain.model.SignInResult
import com.br.digitalbank.features.signin.domain.repository.SignInRepository

class SignInUseCase(
    private val signInRepository: SignInRepository,
) {
    suspend fun execute(input: SignInInputModel): SignInResult {
        if (!isInputValid(input)) {
            return SignInResult.Error(SignInError.InvalidInput)
        }
        return signInRepository.signIn(input)
    }

    private fun isInputValid(input: SignInInputModel): Boolean {
        return input.email.isNotBlank() && input.password.length >= 6
    }
}
