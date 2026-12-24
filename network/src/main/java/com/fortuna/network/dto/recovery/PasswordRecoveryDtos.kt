package com.fortuna.network.dto.recovery

import com.fortuna.network.dto.ApiResponse

// =====================================
// STEP 1: Request SMS Code
// POST /usuario/password-recovery/solicitar-codigo-sms
// =====================================

data class SolicitarCodigoSmsRequestDto(
    val dni: String,
    val celular: String
)

typealias SolicitarCodigoSmsResponseDto = ApiResponse<SolicitarCodigoSmsDataDto?>

data class SolicitarCodigoSmsDataDto(
    val mensaje: String? = null
)

// =====================================
// STEP 2: Validate SMS Code
// POST /usuario/password-recovery/validar-codigo-sms
// =====================================

data class ValidarCodigoSmsRequestDto(
    val dni: String,
    val codigo: String
)

typealias ValidarCodigoSmsResponseDto = ApiResponse<ValidarCodigoSmsDataDto?>

/**
 * Response data containing the token for step 3.
 * Token is at response.data.token and already includes "Bearer " prefix.
 */
data class ValidarCodigoSmsDataDto(
    val token: String? = null,
    val mensaje: String? = null
)

// =====================================
// STEP 3: Change Password
// POST /usuario/password-recovery/cambiar-password
// Header: Authorization: <tokenTemporal>
// Body: { newPassword: "..." }
// =====================================

data class CambiarPasswordRequestDto(
    val newPassword: String
)

typealias CambiarPasswordResponseDto = ApiResponse<CambiarPasswordDataDto?>

data class CambiarPasswordDataDto(
    val mensaje: String? = null
)
