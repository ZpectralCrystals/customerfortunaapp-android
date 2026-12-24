package com.fortuna.customerfortuna.features.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fortuna.network.util.TokenStore
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val tokenStore: TokenStore
) : ViewModel() {

    private val _fullName = MutableStateFlow(DEFAULT_USER_NAME)
    val fullName: StateFlow<String> = _fullName.asStateFlow()

    private val _email = MutableStateFlow(DEFAULT_USER_EMAIL)
    val email: StateFlow<String> = _email.asStateFlow()

    private val _phone = MutableStateFlow(DEFAULT_USER_PHONE)
    val phone: StateFlow<String> = _phone.asStateFlow()

    init {
        loadProfileData()
    }

    private fun loadProfileData() {
        viewModelScope.launch {
            val storedName = tokenStore.getUserName()?.trim().orEmpty()
            val storedEmail = tokenStore.getUserEmail()?.trim().orEmpty()
            val storedPhone = tokenStore.getUserPhone()?.trim().orEmpty()

            _fullName.value = if (storedName.isNotEmpty()) storedName else DEFAULT_USER_NAME
            _email.value = if (storedEmail.isNotEmpty()) storedEmail else DEFAULT_USER_EMAIL
            _phone.value = if (storedPhone.isNotEmpty()) storedPhone else DEFAULT_USER_PHONE
        }
    }

    companion object {
        private const val DEFAULT_USER_NAME = "Usuario"
        private const val DEFAULT_USER_EMAIL = "correo@gmail.com"
        private const val DEFAULT_USER_PHONE = "999 999 999"
    }
}
