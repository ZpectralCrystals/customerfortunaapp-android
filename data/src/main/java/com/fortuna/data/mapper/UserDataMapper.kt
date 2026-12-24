package com.fortuna.data.mapper

import com.fortuna.domain.model.UserDniData
import com.fortuna.network.dto.register.UserDataDniDto

fun UserDataDniDto.toDomain(): UserDniData {
    return UserDniData(
        dni = dni,
        nombres = nombres,
        apellidos = apellidos
    )
}