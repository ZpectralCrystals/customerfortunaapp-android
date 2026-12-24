package com.fortuna.domain.repository

interface UserRepository {
    suspend fun deleteAccount(userId: String): Result<String>
}
