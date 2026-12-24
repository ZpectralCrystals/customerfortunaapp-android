package com.fortuna.domain.usecase.Catalog

import com.fortuna.domain.repository.CatalogRepository

class GetDistritosUseCase(
    private val repository: CatalogRepository
) {
    suspend operator fun invoke(
        departamento: String,
        provincia: String
    ): List<String> {
        return repository.getDistritos(departamento, provincia)
    }
}