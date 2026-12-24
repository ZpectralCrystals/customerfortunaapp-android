package com.fortuna.domain.usecase.register

import com.fortuna.domain.model.UserDniData
import com.fortuna.domain.repository.RegisterRepository
import com.fortuna.domain.util.Result

class GetUserDataByDniUseCase(
    private val repository: RegisterRepository
) {
    suspend operator fun invoke(dni: String): Result<UserDniData> {
        return repository.getUserDataByDni(dni)
    }
}