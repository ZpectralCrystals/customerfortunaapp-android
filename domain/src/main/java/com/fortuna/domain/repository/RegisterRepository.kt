package com.fortuna.domain.repository

import com.fortuna.domain.model.RegisterUserRequest
import com.fortuna.domain.model.RegisterUserResult
import com.fortuna.domain.model.UserDniData
import com.fortuna.domain.util.Result

interface RegisterRepository {
    suspend fun sendRecoverySms(dni: String, phone: String): Boolean
    suspend fun validateSmsCode(dni: String, code: String): Boolean
    suspend fun getUserDataByDni(dni: String): Result<UserDniData>
    suspend fun registerUser(request: RegisterUserRequest): Result<RegisterUserResult>
}