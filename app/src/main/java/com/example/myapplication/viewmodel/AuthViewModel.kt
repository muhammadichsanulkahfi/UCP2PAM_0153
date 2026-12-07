
package com.example.myapplication.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.repository.AuthRepository
import com.example.myapplication.model.AuthResponse
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AuthViewModel : ViewModel() {

    private val repository = AuthRepository()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _pesan = MutableStateFlow<String?>(null)
    val pesan: StateFlow<String?> = _pesan

    private val _hasilLogin = MutableStateFlow<AuthResponse?>(null)
    val hasilLogin: StateFlow<AuthResponse?> = _hasilLogin

    fun register(username: String, email: String, password: String) {
        viewModelScope.launch {
            _isLoading.value = true

            repository.register(username, email, password)
                .onSuccess {
                    _pesan.value = it.message
                }
                .onFailure {
                    _pesan.value = it.message
                }

            _isLoading.value = false
        }
    }

    fun login(email: String, password: String) {
        viewModelScope.launch {
            _isLoading.value = true

            repository.login(email, password)
                .onSuccess {
                    _hasilLogin.value = it
                    _pesan.value = it.message
                }
                .onFailure {
                    _pesan.value = it.message
                }

            _isLoading.value = false
        }
    }
}
