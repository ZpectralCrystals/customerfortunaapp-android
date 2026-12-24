package com.fortuna.domain.usecase.auth

import com.fortuna.domain.model.AuthResult
import com.fortuna.domain.repository.AuthRepository

class LoginUseCase(
    private val authRepository: AuthRepository
) {

    suspend operator fun invoke(dni: String, password: String): AuthResult {
        return authRepository.login(dni, password)
    }
}