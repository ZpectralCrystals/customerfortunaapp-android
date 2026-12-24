package com.fortuna.network.dto.catalog

import com.google.gson.annotations.SerializedName

data class IdentiaCreateProcessResponseDto(
    @SerializedName("id") val id: String? = null,
    @SerializedName("code") val code: String? = null,
    @SerializedName("message") val message: String? = null
)
