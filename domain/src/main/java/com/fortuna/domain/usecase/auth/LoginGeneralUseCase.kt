package com.fortuna.domain.usecase.auth

import com.fortuna.domain.model.AuthResult
import com.fortuna.domain.repository.AuthRepository

class LoginGeneralUseCase(
    private val authRepository: AuthRepository
) {

    suspend operator fun invoke(): AuthResult {
        return authRepository.login("admin.fortuna", "Fortun@dmin$$")
    }
}