package com.fortuna.domain.usecase.Catalog

import com.fortuna.domain.model.IdentiaTokenResult
import com.fortuna.domain.repository.CatalogRepository
import com.fortuna.domain.util.Result

class GetTokenIdentiaUseCase(
    private val repository: CatalogRepository
) {
    suspend operator fun invoke(): Result<IdentiaTokenResult> {
        return repository.getTokenIdentia()
    }
}
