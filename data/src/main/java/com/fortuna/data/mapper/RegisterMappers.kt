package com.fortuna.data.mapper

import com.fortuna.domain.model.RegisterUserRequest
import com.fortuna.domain.model.RegisterUserResult
import com.fortuna.network.dto.ApiResponse
import com.fortuna.network.dto.register.RegisterUserRequestDto

fun RegisterUserRequest.toDto(): RegisterUserRequestDto =
    RegisterUserRequestDto(
        dni = dni,
        nombres = nombres,
        apellidos = apellidos,
        empresa = empresa,
        ingresoMensual = ingresoMensual,
        ocupacion = ocupacion,
        estadoCivil = estadoCivil,
        gradoInstruccion = gradoInstruccion,
        diaCuota = diaCuota,
        celular = celular,
        correo = correo,
        comoConociste = comoConociste,
        departamento = departamento,
        provincia = provincia,
        distrito = distrito,
        domicilio = domicilio,
        password = password
    )

fun ApiResponse<Any>.toDomain(): RegisterUserResult =
    RegisterUserResult(
        code = code.orEmpty(),
        message = message.orEmpty(),
        data = data
    )