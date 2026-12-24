package com.fortuna.domain.usecase.auth

import com.fortuna.domain.model.AuthResult
import com.fortuna.domain.repository.AuthRepository

class RefreshSessionUseCase(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(dni: String): AuthResult {
        return authRepository.refreshSession(dni)
    }
}
