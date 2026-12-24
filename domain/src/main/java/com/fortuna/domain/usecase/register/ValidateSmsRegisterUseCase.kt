package com.fortuna.domain.usecase.register

import com.fortuna.domain.repository.RegisterRepository

class ValidateSmsRegisterUseCase(
    private val registerRepository: RegisterRepository
) {
    suspend operator fun invoke(
        dni: String,
        code: String
    ): Boolean {
        return registerRepository.validateSmsCode(dni, code)
    }
}