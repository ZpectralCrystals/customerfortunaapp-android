package com.fortuna.domain.usecase.Catalog

import com.fortuna.domain.repository.CatalogRepository
import com.fortuna.domain.util.Result

class GuardarSelfieUseCase(
    private val repository: CatalogRepository
) {
    suspend operator fun invoke(idUsuario: Int, imagen: String): Result<Unit> {
        return repository.guardarSelfie(idUsuario, imagen)
    }
}
