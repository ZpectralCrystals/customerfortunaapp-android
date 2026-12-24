package com.fortuna.domain.usecase

import com.fortuna.domain.repository.RegisterRepository

class ValidateOtpUseCase(
    private val registerRepository: RegisterRepository
) {

    suspend operator fun invoke(dni: String, code: String): Boolean {
        return registerRepository.validateSmsCode(dni, code)
    }
}
