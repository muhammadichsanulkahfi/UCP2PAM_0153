
package com.example.myapplication.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication.model.Hewan
import com.example.myapplication.viewmodel.HewanViewModel

@Composable
fun KatalogScreen(
    token: String,
    viewModel: HewanViewModel,
    onTambahClick: () -> Unit,
    onEditClick: (Hewan) -> Unit,
    onDetailClick: (Hewan) -> Unit,
    onKembali: () -> Unit,
    onLogout: () -> Unit
) {
    val daftarHewan by viewModel.daftarHewan.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val pesan by viewModel.pesan.collectAsState()

    LaunchedEffect(token) {
        if (token.isNotBlank()) {
            viewModel.getHewan("Bearer $token")
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Katalog Hewan",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = onLogout,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Logout")
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = onTambahClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Tambah Hewan")
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = onKembali,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Kembali")
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                if (token.isNotBlank()) {
                    viewModel.getHewan("Bearer $token")
                }
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = !isLoading
        ) {
            Text("Refresh Katalog")
        }

        Spacer(modifier = Modifier.height(12.dp))

        if (isLoading) {
            CircularProgressIndicator()
        } else if (pesan != null && daftarHewan.isEmpty()) {
            Text(pesan ?: "Gagal mengambil data")
        } else if (daftarHewan.isEmpty()) {
            Text("Belum ada data hewan.")
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(daftarHewan) { hewan ->
                    HewanCard(
                        hewan = hewan,
                        onEditClick = {
                            onEditClick(hewan)
                        },
                        onDeleteClick = {
                            hewan.id?.let { id ->
                                viewModel.hapusHewan(
                                    "Bearer $token",
                                    id
                                )
                            }
                        },
                        onDetailClick = {
                            onDetailClick(hewan)
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun HewanCard(
    hewan: Hewan,
    onEditClick: () -> Unit,
    onDeleteClick: () -> Unit,
    onDetailClick: () -> Unit
) {
    var tampilDialogHapus by remember {
        mutableStateOf(false)
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = hewan.nama,
                style = MaterialTheme.typography.titleLarge
            )

            Text("Jenis: ${hewan.jenis}")
            Text("Tanggal lahir: ${hewan.tanggal_lahir ?: "-"}")
            Text("Harga: Rp ${hewan.harga}")
            Text("Status: ${hewan.status}")

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(onClick = onDetailClick) {
                    Text("Detail")
                }

                Button(onClick = onEditClick) {
                    Text("Edit")
                }

                Button(
                    onClick = {
                        tampilDialogHapus = true
                    }
                ) {
                    Text("Hapus")
                }
            }
        }
    }

    if (tampilDialogHapus) {
        AlertDialog(
            onDismissRequest = {
                tampilDialogHapus = false
            },
            title = {
                Text("Konfirmasi Hapus")
            },
            text = {
                Text("Apakah kamu yakin ingin menghapus ${hewan.nama}?")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        tampilDialogHapus = false
                        onDeleteClick()
                    }
                ) {
                    Text("Ya, Hapus")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        tampilDialogHapus = false
                    }
                ) {
                    Text("Batal")
                }
            }
        )
    }
}
