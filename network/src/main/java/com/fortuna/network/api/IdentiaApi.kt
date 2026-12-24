package com.fortuna.network.api

import com.fortuna.network.dto.catalog.IdentiaCreateProcessResponseDto
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.Header
import retrofit2.http.PUT

interface IdentiaApi {
    @FormUrlEncoded
    @PUT("api/id_process")
    suspend fun createIdProcess(
        @Header("Authorization") authorization: String,
        @Field("doc_country") docCountry: String,
        @Field("doc_type") docType: String,
        @Field("doc_id") docId: String,
        @Field("nat") nat: String,
        @Field("description") description: String,
        @Field("challenges") challenges: String
    ): IdentiaCreateProcessResponseDto

    @FormUrlEncoded
    @PUT("api/id_process")
    suspend fun createIdProcessWithNat(
        @Header("Authorization") authorization: String,
        @Field("doc_id") docId: String,
        @Field("nat") nat: String,
        @Field("description") description: String,
        @Field("challenges") challenges: String
    ): IdentiaCreateProcessResponseDto
}
