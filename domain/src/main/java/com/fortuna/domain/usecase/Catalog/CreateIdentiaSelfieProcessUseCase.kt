package com.fortuna.domain.usecase.Catalog

import com.fortuna.domain.model.IdentiaProcessResult
import com.fortuna.domain.repository.CatalogRepository
import com.fortuna.domain.util.Result

class CreateIdentiaSelfieProcessUseCase(
    private val repository: CatalogRepository
) {
    suspend operator fun invoke(docId: String): Result<IdentiaProcessResult> {
        return repository.createIdentiaSelfieProcess(docId)
    }
}
