package com.fortuna.domain.usecase.register

import com.fortuna.domain.model.RegisterUserRequest
import com.fortuna.domain.model.RegisterUserResult
import com.fortuna.domain.repository.RegisterRepository
import com.fortuna.domain.util.Result

class RegisterUseCase(
    private val repository: RegisterRepository
) {
    suspend operator fun invoke(
        request: RegisterUserRequest
    ): Result<RegisterUserResult> {
        return repository.registerUser(request)
    }
}