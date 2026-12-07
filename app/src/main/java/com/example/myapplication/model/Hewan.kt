
package com.example.myapplication.model

data class Hewan(
    val id: Int? = null,
    val nama: String,
    val jenis: String,
    val tanggal_lahir: String? = null,
    val harga: Int,
    val status: String = "tersedia"
)
