package com.fortuna.domain.usecase.register

import com.fortuna.domain.repository.RegisterRepository

class SendRecoverySmsUseCase(
    private val registerRepository: RegisterRepository
) {
    suspend operator fun invoke(dni: String, phone: String): Boolean {
        return registerRepository.sendRecoverySms(dni, phone)
    }
}