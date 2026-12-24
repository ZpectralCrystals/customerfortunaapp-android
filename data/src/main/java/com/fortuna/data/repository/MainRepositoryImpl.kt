    package com.fortuna.data.repository

    import com.fortuna.data.mapper.toDomain
    import com.fortuna.data.mapper.toDto
    import com.fortuna.domain.model.DashBoard.Dashboard
    import com.fortuna.domain.model.DashBoard.EmpresaDatosResult
    import com.fortuna.domain.model.DashBoard.PrestamoCalificaResult
    import com.fortuna.domain.model.DashBoard.PrestamoEvaluacionResult
    import com.fortuna.domain.model.DashBoard.PrestamoEvaluarRequest
    import com.fortuna.domain.model.DashBoard.PrestamoRegistroRequest
    import com.fortuna.domain.model.DashBoard.PrestamoRegistroResult
    import com.fortuna.domain.model.DashBoard.PrestamoValidacionResult
    import com.fortuna.domain.repository.MainRepository
    import com.fortuna.network.api.DashboardApi
    import javax.inject.Inject
    import com.fortuna.domain.util.Result
    import org.json.JSONObject
    import retrofit2.HttpException
    import kotlin.coroutines.cancellation.CancellationException

    class MainRepositoryImpl @Inject constructor(
        private val dashboardApi: DashboardApi
    ) : MainRepository {

        override suspend fun getDashboard(userId: String): Result<Dashboard> {
            return try {
                val response = dashboardApi.getDashboard(userId)

                if (response.code != "0") {
                    return Result.Error(response.message ?: "Error al obtener dashboard")
                }

                val data = response.data
                    ?: return Result.Error("Dashboard vacío (data=null)")

                Result.Success(data.toDomain())

            } catch (e: HttpException) {
                if (e.code() == 403) {
                    return Result.Error("HTTP 403")
                }

                val backendMessage = e.response()
                    ?.errorBody()
                    ?.string()
                    ?.let(::extractBackendMessage)

                Result.Error(backendMessage ?: "Error al obtener dashboard")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Result.Error(e.message ?: "Error inesperado al obtener dashboard")
            }
        }

        override suspend fun getEmpresaDatos(ruc: String): Result<EmpresaDatosResult> {
            return try {
                val response = dashboardApi.getEmpresaDatos(ruc)

                if (response.code != "0") {
                    return Result.Error(response.message ?: "Error al obtener datos de empresa")
                }

                val data = response.data
                    ?: return Result.Error("Empresa vacía (data=null)")

                Result.Success(data.toDomain())

            } catch (e: HttpException) {
                val backendMessage = e.response()
                    ?.errorBody()
                    ?.string()
                    ?.let(::extractBackendMessage)

                Result.Error(backendMessage ?: "Error al obtener datos de empresa")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Result.Error(e.message ?: "Error inesperado al obtener empresa")
            }
        }

        override suspend fun getPrestamoCalifica(dni: String): Result<PrestamoCalificaResult> {
            return try {
                val response = dashboardApi.getPrestamoCalifica(dni)

                if (response.code != "0") {
                    return Result.Error(response.message ?: "Error al validar calificación del préstamo")
                }

                val data = response.data
                    ?: return Result.Error("Calificación vacía (data=null)")

                Result.Success(data.toDomain())

            } catch (e: HttpException) {
                if (e.code() == 403) {
                    return Result.Error("HTTP 403")
                }

                val backendMessage = e.response()
                    ?.errorBody()
                    ?.string()
                    ?.let(::extractBackendMessage)

                Result.Error(backendMessage ?: "Error al validar calificación del préstamo")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Result.Error(e.message ?: "Error inesperado al calificar préstamo")
            }
        }

        override suspend fun getPrestamoValidacion(dni: String): Result<PrestamoValidacionResult> {
            return try {
                val response = dashboardApi.getPrestamoValidacion(dni)

                if (response.code != "0") {
                    return Result.Error(response.message ?: "Error al validar préstamo")
                }

                val data = response.data
                    ?: return Result.Error("Validación vacía (data=null)")

                Result.Success(data.toDomain())

            } catch (e: HttpException) {
                if (e.code() == 403) {
                    return Result.Error("HTTP 403")
                }

                val backendMessage = e.response()
                    ?.errorBody()
                    ?.string()
                    ?.let(::extractBackendMessage)

                Result.Error(backendMessage ?: "Error al validar préstamo")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Result.Error(e.message ?: "Error inesperado al validar préstamo")
            }
        }

        override suspend fun evaluarPrestamo(
            request: PrestamoEvaluarRequest
        ): Result<PrestamoEvaluacionResult> {
            return try {
                val response = dashboardApi.evaluarPrestamo(request.toDto())

                if (response.code != "0") {
                    return Result.Error(response.message ?: "Error al evaluar préstamo")
                }

                val data = response.data
                    ?: return Result.Error("Evaluación vacía (data=null)")

                Result.Success(data.toDomain())

            } catch (e: HttpException) {
                if (e.code() == 403) {
                    return Result.Error("HTTP 403")
                }

                val backendMessage = e.response()
                    ?.errorBody()
                    ?.string()
                    ?.let(::extractBackendMessage)

                Result.Error(backendMessage ?: "Error al evaluar préstamo")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Result.Error(e.message ?: "Error inesperado al evaluar préstamo")
            }
        }

        override suspend fun registrarPrestamo(
            request: PrestamoRegistroRequest
        ): Result<PrestamoRegistroResult> {
            return try {
                val response = dashboardApi.registrarPrestamo(request.toDto())

                if (response.code != "0") {
                    return Result.Error(response.message ?: "Error al registrar préstamo")
                }

                val data = response.data
                    ?: return Result.Error("Registro vacío (data=null)")

                Result.Success(data.toDomain())

            } catch (e: HttpException) {
                if (e.code() == 403) {
                    return Result.Error("HTTP 403")
                }

                val backendMessage = e.response()
                    ?.errorBody()
                    ?.string()
                    ?.let(::extractBackendMessage)

                Result.Error(formatHttpError(e.code(), backendMessage ?: "Error al registrar préstamo"))
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Result.Error(e.message ?: "Error inesperado al registrar préstamo")
            }
        }

        private fun formatHttpError(code: Int, message: String): String {
            return "HTTP $code\n$message"
        }

        private fun extractBackendMessage(rawBody: String): String? {
            return runCatching {
                JSONObject(rawBody).optString("message").takeIf { it.isNotBlank() }
            }.getOrNull()
        }
    }
