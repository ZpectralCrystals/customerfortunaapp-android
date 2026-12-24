
package com.fortuna.network.dto

data class ApiResponse<T>(
    val data: T?,
    val code: String?,
    val message: String?
)