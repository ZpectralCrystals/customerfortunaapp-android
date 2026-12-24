package com.fortuna.domain.usecase.Catalog

import com.fortuna.domain.repository.CatalogRepository
import com.fortuna.domain.util.Result

class FirmarPdfIdentiaUseCase(
    private val repository: CatalogRepository
) {
    suspend operator fun invoke(id: String): Result<Unit> {
        return repository.firmarPdfIdentia(id)
    }
}
