package com.fortuna.domain.usecase.Catalog

import com.fortuna.domain.repository.CatalogRepository

class GetDepartamentosUseCase(
    private val repository: CatalogRepository
) {
    suspend operator fun invoke(): List<String> = repository.getDepartamentos()
}