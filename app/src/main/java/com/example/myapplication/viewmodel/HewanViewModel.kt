
package com.example.myapplication.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.repository.HewanRepository
import com.example.myapplication.model.Hewan
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class HewanViewModel : ViewModel() {

    private val repository = HewanRepository()

    private val _daftarHewan =
        MutableStateFlow<List<Hewan>>(emptyList())
    val daftarHewan: StateFlow<List<Hewan>> = _daftarHewan

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _pesan = MutableStateFlow<String?>(null)
    val pesan: StateFlow<String?> = _pesan

    // Mengambil data hewan
    fun getHewan(token: String) {
        viewModelScope.launch {
            _isLoading.value = true

            repository.getHewan(token)
                .onSuccess {
                    _daftarHewan.value = it
                    _pesan.value = null
                }
                .onFailure {
                    _pesan.value = it.message
                }

            _isLoading.value = false
        }
    }

    // Menambahkan hewan
    fun tambahHewan(token: String, hewan: Hewan) {
        viewModelScope.launch {
            _isLoading.value = true

            repository.tambahHewan(token, hewan)
                .onSuccess {
                    _pesan.value = "Hewan berhasil ditambahkan"
                    getHewan(token)
                }
                .onFailure {
                    _pesan.value = it.message
                }

            _isLoading.value = false
        }
    }

    // Menghapus hewan
    fun hapusHewan(token: String, id: Int) {
        viewModelScope.launch {
            _isLoading.value = true

            repository.hapusHewan(token, id)
                .onSuccess {
                    _pesan.value = "Hewan berhasil dihapus"
                    getHewan(token)
                }
                .onFailure {
                    _pesan.value = it.message
                }

            _isLoading.value = false
        }
    }

    // Mengubah hewan
    fun updateHewan(token: String, id: Int, hewan: Hewan) {
        viewModelScope.launch {
            _isLoading.value = true

            repository.updateHewan(token, id, hewan)
                .onSuccess {
                    _pesan.value = "Hewan berhasil diperbarui"
                    getHewan(token)
                }
                .onFailure {
                    _pesan.value = it.message
                }

            _isLoading.value = false
        }
    }

    // Membersihkan data saat Logout
    fun resetData() {
        _daftarHewan.value = emptyList()
        _pesan.value = null
        _isLoading.value = false
    }
}
