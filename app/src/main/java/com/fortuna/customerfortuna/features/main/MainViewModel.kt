package com.fortuna.customerfortuna.features.main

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
class MainViewModel @Inject constructor(
    private val tokenStore: TokenStore
) : ViewModel() {

    private val _userName = MutableStateFlow(DEFAULT_USER_NAME)
    val userName: StateFlow<String> = _userName.asStateFlow()

    init {
        loadUserName()
    }

    private fun loadUserName() {
        viewModelScope.launch {
            val storedName = tokenStore.getUserName()?.trim().orEmpty()
            _userName.value = if (storedName.isNotEmpty()) storedName else DEFAULT_USER_NAME
        }
    }

    companion object {
        private const val DEFAULT_USER_NAME = "Usuario"
    }
}