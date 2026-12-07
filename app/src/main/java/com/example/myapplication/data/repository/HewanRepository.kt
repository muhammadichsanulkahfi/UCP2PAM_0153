
package com.example.myapplication.data.repository

import com.example.myapplication.data.remote.RetrofitClient
import com.example.myapplication.model.Hewan

class HewanRepository {

    private val apiService = RetrofitClient.apiService

    suspend fun getHewan(token: String): Result<List<Hewan>> {
        return try {
            val response = apiService.getHewan(token)

            if (response.isSuccessful) {
                val data = response.body()?.data
                if (data != null) {
                    Result.success(data)
                } else {
                    Result.failure(Exception("Data hewan kosong"))
                }
            } else {
                Result.failure(Exception("Gagal mengambil data hewan"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun tambahHewan(
        token: String,
        hewan: Hewan
    ): Result<Hewan> {
        return try {
            val response = apiService.tambahHewan(token, hewan)

            if (response.isSuccessful) {
                val data = response.body()?.data
                if (data != null) {
                    Result.success(data)
                } else {
                    Result.failure(Exception("Data hewan tidak ditemukan"))
                }
            } else {
                Result.failure(Exception("Gagal menambahkan hewan"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun updateHewan(
        token: String,
        id: Int,
        hewan: Hewan
    ): Result<Hewan> {
        return try {
            val response = apiService.updateHewan(token, id, hewan)

            if (response.isSuccessful) {
                val data = response.body()?.data
                if (data != null) {
                    Result.success(data)
                } else {
                    Result.failure(Exception("Data hewan tidak ditemukan"))
                }
            } else {
                Result.failure(Exception("Gagal memperbarui hewan"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun hapusHewan(
        token: String,
        id: Int
    ): Result<Boolean> {
        return try {
            val response = apiService.hapusHewan(token, id)

            if (response.isSuccessful) {
                Result.success(true)
            } else {
                Result.failure(Exception("Gagal menghapus hewan"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
