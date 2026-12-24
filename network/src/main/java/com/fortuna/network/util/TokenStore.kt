
package com.fortuna.network.util

interface TokenStore {

    suspend fun getToken(): String?
    suspend fun setToken(token: String?)

    suspend fun getIdentiaToken(): String?
    suspend fun setIdentiaToken(token: String?)

    suspend fun getUserId(): String?
    suspend fun setUserId(id: String?)

    suspend fun getUserName(): String?
    suspend fun setUserName(name: String?)

    suspend fun getUserEmail(): String?
    suspend fun setUserEmail(email: String?)

    suspend fun getUserPhone(): String?
    suspend fun setUserPhone(phone: String?)

    suspend fun clear()
}
