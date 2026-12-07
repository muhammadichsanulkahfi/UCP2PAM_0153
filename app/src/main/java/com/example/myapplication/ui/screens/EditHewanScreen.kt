
package com.example.myapplication.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.myapplication.model.Hewan
import com.example.myapplication.viewmodel.HewanViewModel
import java.text.ParsePosition
import java.text.SimpleDateFormat
import java.util.Locale

private fun isValidDate(value: String): Boolean {
    if (!Regex("""\d{4}-\d{2}-\d{2}""").matches(value)) {
        return false
    }

    val formatter = SimpleDateFormat("yyyy-MM-dd", Locale.US)
    formatter.isLenient = false

    val position = ParsePosition(0)
    val date = formatter.parse(value, position)

    return date != null && position.index == value.length
}

@Composable
fun EditHewanScreen(
    token: String,
    hewan: Hewan,
    viewModel: HewanViewModel,
    onKembali: () -> Unit
) {
    var nama by remember(hewan.id) { mutableStateOf(hewan.nama) }
    var jenis by remember(hewan.id) { mutableStateOf(hewan.jenis) }
    var tanggalLahir by remember(hewan.id) {
        mutableStateOf(hewan.tanggal_lahir ?: "")
    }
    var harga by remember(hewan.id) {
        mutableStateOf(hewan.harga.toString())
    }
    var errorValidasi by remember { mutableStateOf("") }

    val isLoading by viewModel.isLoading.collectAsState()
    val pesan by viewModel.pesan.collectAsState()

    LaunchedEffect(pesan) {
        if (pesan == "Hewan berhasil diperbarui") {
            onKembali()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Edit Data Hewan",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Perbarui informasi hewan pada katalog.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            ),
            elevation = CardDefaults.cardElevation(
                defaultElevation = 3.dp
            )
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                OutlinedTextField(
                    value = nama,
                    onValueChange = {
                        nama = it
                        errorValidasi = ""
                    },
                    label = { Text("Nama Hewan") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    enabled = !isLoading
                )

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = jenis,
                    onValueChange = {
                        jenis = it
                        errorValidasi = ""
                    },
                    label = { Text("Jenis Hewan") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    enabled = !isLoading
                )

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = tanggalLahir,
                    onValueChange = {
                        tanggalLahir = it
                        errorValidasi = ""
                    },
                    label = { Text("Tanggal Lahir (YYYY-MM-DD)") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    enabled = !isLoading
                )

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = harga,
                    onValueChange = {
                        harga = it
                        errorValidasi = ""
                    },
                    label = { Text("Harga") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    enabled = !isLoading
                )

                Spacer(modifier = Modifier.height(16.dp))

                if (errorValidasi.isNotBlank()) {
                    Text(
                        text = errorValidasi,
                        color = MaterialTheme.colorScheme.error
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                }

                if (pesan != null &&
                    pesan != "Hewan berhasil diperbarui"
                ) {
                    Text(
                        text = pesan ?: "",
                        color = MaterialTheme.colorScheme.error
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                }

                Button(
                    onClick = {
                        val hargaAngka = harga.toIntOrNull()
                        val id = hewan.id

                        errorValidasi = when {
                            nama.isBlank() ->
                                "Nama hewan wajib diisi"

                            jenis.isBlank() ->
                                "Jenis hewan wajib diisi"

                            tanggalLahir.isBlank() ->
                                "Tanggal lahir wajib diisi"

                            !isValidDate(tanggalLahir) ->
                                "Format tanggal harus YYYY-MM-DD"

                            hargaAngka == null ->
                                "Harga harus berupa angka"

                            hargaAngka <= 0 ->
                                "Harga harus lebih dari 0"

                            id == null ->
                                "ID hewan tidak ditemukan"

                            else -> ""
                        }

                        if (errorValidasi.isEmpty() && id != null) {
                            viewModel.updateHewan(
                                "Bearer $token",
                                id,
                                Hewan(
                                    id = id,
                                    nama = nama.trim(),
                                    jenis = jenis.trim(),
                                    tanggal_lahir = tanggalLahir,
                                    harga = hargaAngka!!,
                                    status = hewan.status
                                )
                            )
                        }
                    },
                    enabled = !isLoading,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    if (isLoading) {
                        CircularProgressIndicator()
                    } else {
                        Text("Simpan Perubahan")
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                Button(
                    onClick = onKembali,
                    enabled = !isLoading,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Kembali")
                }
            }
        }
    }
}
