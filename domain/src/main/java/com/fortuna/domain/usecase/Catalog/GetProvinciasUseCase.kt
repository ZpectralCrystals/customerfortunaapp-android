package com.fortuna.domain.usecase.Catalog

import com.fortuna.domain.repository.CatalogRepository

class GetProvinciasUseCase(
    private val repository: CatalogRepository
) {
    suspend operator fun invoke(departamento: String): List<String> {
        return repository.getProvincias(departamento)
    }
}