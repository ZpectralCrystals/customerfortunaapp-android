
package com.fortuna.network.util

import kotlinx.coroutines.runBlocking
import okhttp3.FormBody
import okhttp3.Interceptor
import okhttp3.Request
import okhttp3.Response
import org.json.JSONObject
import java.util.Base64
import javax.inject.Inject

class AuthInterceptor @Inject constructor(
    private val tokenStore: TokenStore
) : Interceptor {

    companion object {
        private const val RETRY_HEADER = "X-Auth-Refresh-Retry"
    }

    override fun intercept(chain: Interceptor.Chain): Response {
        val originalRequest = chain.request()

        val path = originalRequest.url.encodedPath
        
        // Skip Authorization header for public endpoints and password recovery flow
        // where we handle the token manually.
        if (path == "/v1/api/login" ||
            path == "/v1/api/refresh" ||
            path.contains("/password-recovery/solicitar-codigo-sms") ||
            path.contains("/password-recovery/validar-codigo-sms") ||
            path.contains("/password-recovery/cambiar-password") ||
            path.contains("/registro/solicitar-codigo-sms") ||
            path.contains("/registro/verificar-codigo-sms") ||
            path.contains("/usuario/registrar") ||
            path.contains("/usuario/get-user-data-by-dni")
        ) {
            return chain.proceed(originalRequest)
        }

        val rawToken = runBlocking { tokenStore.getToken() }?.trim()

        val request = if (!rawToken.isNullOrEmpty()) {
            val bearerToken = if (rawToken.startsWith("Bearer ", ignoreCase = true)) {
                rawToken
            } else {
                "Bearer $rawToken"
            }

            originalRequest.newBuilder()
                .header("Authorization", bearerToken)
                .build()
        } else {
            originalRequest
        }

        val response = chain.proceed(request)
        val alreadyRetried = request.header(RETRY_HEADER) == "true"

        if (response.code != 403 || alreadyRetried || rawToken.isNullOrEmpty()) {
            return response
        }

        val dni = extractJwtSub(rawToken)
        if (dni.isNullOrBlank()) {
            return response
        }

        val refreshedBearer = refreshSessionToken(chain, dni, rawToken) ?: return response

        response.close()

        return chain.proceed(
            request.newBuilder()
                .header("Authorization", refreshedBearer)
                .header(RETRY_HEADER, "true")
                .build()
        )
    }

    private fun refreshSessionToken(chain: Interceptor.Chain, dni: String, currentToken: String): String? {
        val bearerToken = if (currentToken.startsWith("Bearer ", ignoreCase = true)) {
            currentToken
        } else {
            "Bearer $currentToken"
        }

        val refreshRequest = Request.Builder()
            .url("${ApiConstants.BASE_URL}refresh")
            .header("Authorization", bearerToken)
            .post(
                FormBody.Builder()
                    .add("usuario", dni)
                    .build()
            )
            .build()

        val refreshResponse = chain.proceed(refreshRequest)
        refreshResponse.use { response ->
            if (!response.isSuccessful) return null

            val rawBody = response.body?.string().orEmpty()
            val token = runCatching {
                val root = JSONObject(rawBody)
                val data = root.optJSONObject("data")
                data?.optString("token").orEmpty()
            }.getOrDefault("")

            if (token.isBlank()) return null

            runBlocking { tokenStore.setToken(token) }
            return if (token.startsWith("Bearer ", ignoreCase = true)) token else "Bearer $token"
        }
    }

    private fun extractJwtSub(rawToken: String): String? {
        val normalized = rawToken.removePrefix("Bearer ").trim()
        val parts = normalized.split(".")
        if (parts.size < 2) return null

        return runCatching {
            val payload = String(Base64.getUrlDecoder().decode(parts[1]))
            JSONObject(payload).optString("sub").takeIf { it.isNotBlank() }
        }.getOrNull()
    }
}
