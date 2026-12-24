package com.fortuna.network.api

import com.fortuna.network.dto.recovery.CambiarPasswordRequestDto
import com.fortuna.network.dto.recovery.CambiarPasswordResponseDto
import com.fortuna.network.dto.recovery.SolicitarCodigoSmsRequestDto
import com.fortuna.network.dto.recovery.SolicitarCodigoSmsResponseDto
import com.fortuna.network.dto.recovery.ValidarCodigoSmsRequestDto
import com.fortuna.network.dto.recovery.ValidarCodigoSmsResponseDto
import retrofit2.http.Body
import retrofit2.http.Header
import retrofit2.http.POST

/**
 * Retrofit API for the 3-step password recovery flow.
 * 
 * Flow:
 * 1. Request SMS code -> POST /usuario/password-recovery/solicitar-codigo-sms
 * 2. Validate SMS code -> POST /usuario/password-recovery/validar-codigo-sms (returns token)
 * 3. Change password -> POST /usuario/password-recovery/cambiar-password (requires Authorization header)
 */
interface PasswordRecoveryApi {

    /**
     * STEP 1: Request SMS code to be sent to user's phone
     * 
     * @param request Contains dni and celular
     */
    @POST("usuario/password-recovery/solicitar-codigo-sms")
    suspend fun solicitarCodigoSms(
        @Body request: SolicitarCodigoSmsRequestDto
    ): SolicitarCodigoSmsResponseDto

    /**
     * STEP 2: Validate the SMS code entered by user
     * 
     * @param request Contains dni and codigo (OTP)
     * @return Response containing the tokenTemporal at data.token
     */
    @POST("usuario/password-recovery/validar-codigo-sms")
    suspend fun validarCodigoSms(
        @Body request: ValidarCodigoSmsRequestDto
    ): ValidarCodigoSmsResponseDto

    /**
     * STEP 3: Change password using the tokenTemporal from step 2
     * 
     * @param authorization The tokenTemporal from step 2 (already includes "Bearer ")
     * @param request Contains only newPassword
     */
    @POST("usuario/password-recovery/cambiar-password")
    suspend fun cambiarPassword(
        @Header("Authorization") authorization: String,
        @Body request: CambiarPasswordRequestDto
    ): CambiarPasswordResponseDto
}
