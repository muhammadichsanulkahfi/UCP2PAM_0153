
package com.example.myapplication.data.repository

import com.example.myapplication.data.remote.AuthApiService
import com.example.myapplication.model.AuthRequest
import com.example.myapplication.model.AuthResponse
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class AuthRepository {

    private val apiService: AuthApiService by lazy {
        Retrofit.Builder()
            .baseUrl("http://192.168.125.140:3000/api/v1/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(AuthApiService::class.java)
    }

    suspend fun register(
        username: String,
        email: String,
        password: String
    ): Result<AuthResponse> {
        return try {
            val response = apiService.register(
                AuthRequest(
                    username = username,
                    email = email,
                    password = password
                )
            )

            if (response.isSuccessful) {
                response.body()?.let {
                    Result.success(it)
                } ?: Result.failure(Exception("Respons registrasi kosong"))
            } else {
                Result.failure(Exception("Registrasi gagal: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun login(
        email: String,
        password: String
    ): Result<AuthResponse> {
        return try {
            val response = apiService.login(
                AuthRequest(
                    email = email,
                    password = password
                )
            )

            if (response.isSuccessful) {
                response.body()?.let {
                    Result.success(it)
                } ?: Result.failure(Exception("Respons login kosong"))
            } else {
                Result.failure(Exception("Login gagal: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
