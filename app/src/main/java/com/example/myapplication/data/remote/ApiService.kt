
package com.example.myapplication.data.remote

import com.example.myapplication.model.Hewan
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

data class ApiResponse<T>(
    val success: Boolean,
    val message: String,
    val data: T? = null
)

interface ApiService {

    @GET("hewan")
    suspend fun getHewan(
        @Header("Authorization") token: String
    ): Response<ApiResponse<List<Hewan>>>

    @GET("hewan/{id}")
    suspend fun getHewanById(
        @Header("Authorization") token: String,
        @Path("id") id: Int
    ): Response<ApiResponse<Hewan>>

    @POST("hewan")
    suspend fun tambahHewan(
        @Header("Authorization") token: String,
        @Body hewan: Hewan
    ): Response<ApiResponse<Hewan>>

    @PUT("hewan/{id}")
    suspend fun updateHewan(
        @Header("Authorization") token: String,
        @Path("id") id: Int,
        @Body hewan: Hewan
    ): Response<ApiResponse<Hewan>>

    @DELETE("hewan/{id}")
    suspend fun hapusHewan(
        @Header("Authorization") token: String,
        @Path("id") id: Int
    ): Response<ApiResponse<Map<String, String>>>
}
