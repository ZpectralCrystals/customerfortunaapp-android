
package com.fortuna.customerfortuna.di

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.fortuna.network.util.TokenStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.firstOrNull
import javax.inject.Inject

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "auth_preferences")

class DataStoreTokenStore @Inject constructor(
    @ApplicationContext private val context: Context
) : TokenStore {

    companion object {
        private val TOKEN_KEY = stringPreferencesKey("auth_token")
        private val IDENTIA_TOKEN_KEY = stringPreferencesKey("identia_token")
        private val USER_ID_KEY = stringPreferencesKey("user_id")
        private val USER_NAME_KEY = stringPreferencesKey("user_name")
        private val USER_EMAIL_KEY = stringPreferencesKey("user_email")
        private val USER_PHONE_KEY = stringPreferencesKey("user_phone")
    }

    override suspend fun getToken(): String? {
        return context.dataStore.data.firstOrNull()?.get(TOKEN_KEY)
    }

    override suspend fun setToken(token: String?) {
        context.dataStore.edit { prefs ->
            if (token.isNullOrBlank()) prefs.remove(TOKEN_KEY)
            else prefs[TOKEN_KEY] = token
        }
    }

    override suspend fun getIdentiaToken(): String? {
        return context.dataStore.data.firstOrNull()?.get(IDENTIA_TOKEN_KEY)
    }

    override suspend fun setIdentiaToken(token: String?) {
        context.dataStore.edit { prefs ->
            if (token.isNullOrBlank()) prefs.remove(IDENTIA_TOKEN_KEY)
            else prefs[IDENTIA_TOKEN_KEY] = token
        }
    }

    override suspend fun getUserId(): String? {
        return context.dataStore.data.firstOrNull()?.get(USER_ID_KEY)
    }

    override suspend fun setUserId(id: String?) {
        context.dataStore.edit { prefs ->
            if (id.isNullOrBlank()) prefs.remove(USER_ID_KEY)
            else prefs[USER_ID_KEY] = id
        }
    }

    override suspend fun getUserName(): String? {
        return context.dataStore.data.firstOrNull()?.get(USER_NAME_KEY)
    }

    override suspend fun setUserName(name: String?) {
        context.dataStore.edit { prefs ->
            if (name.isNullOrBlank()) prefs.remove(USER_NAME_KEY)
            else prefs[USER_NAME_KEY] = name
        }
    }

    override suspend fun getUserEmail(): String? {
        return context.dataStore.data.firstOrNull()?.get(USER_EMAIL_KEY)
    }

    override suspend fun setUserEmail(email: String?) {
        context.dataStore.edit { prefs ->
            if (email.isNullOrBlank()) prefs.remove(USER_EMAIL_KEY)
            else prefs[USER_EMAIL_KEY] = email
        }
    }

    override suspend fun getUserPhone(): String? {
        return context.dataStore.data.firstOrNull()?.get(USER_PHONE_KEY)
    }

    override suspend fun setUserPhone(phone: String?) {
        context.dataStore.edit { prefs ->
            if (phone.isNullOrBlank()) prefs.remove(USER_PHONE_KEY)
            else prefs[USER_PHONE_KEY] = phone
        }
    }

    override suspend fun clear() {
        context.dataStore.edit { prefs ->
            prefs.remove(TOKEN_KEY)
            prefs.remove(IDENTIA_TOKEN_KEY)
            prefs.remove(USER_ID_KEY)
            prefs.remove(USER_NAME_KEY)
            prefs.remove(USER_EMAIL_KEY)
            prefs.remove(USER_PHONE_KEY)
        }
    }
}
