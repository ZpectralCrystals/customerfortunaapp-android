package com.fortuna.domain.usecase

import com.fortuna.domain.repository.UserRepository
import javax.inject.Inject

class DeleteAccountUseCase @Inject constructor(
    private val userRepository: UserRepository
) {
    suspend operator fun invoke(userId: String): Result<String> {
        return userRepository.deleteAccount(userId)
    }
}
