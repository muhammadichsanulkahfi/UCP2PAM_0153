
package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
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
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.model.Hewan
import com.example.myapplication.ui.screens.DetailHewanScreen
import com.example.myapplication.ui.screens.EditHewanScreen
import com.example.myapplication.ui.screens.KatalogScreen
import com.example.myapplication.ui.screens.LoginScreen
import com.example.myapplication.ui.screens.RegisterScreen
import com.example.myapplication.ui.screens.TambahHewanScreen
import com.example.myapplication.ui.theme.MyApplicationTheme
import com.example.myapplication.viewmodel.AuthViewModel
import com.example.myapplication.viewmodel.HewanViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            MyApplicationTheme {
                TernakKUApp()
            }
        }
    }
}

@Composable
fun TernakKUApp() {
    var currentScreen by remember { mutableStateOf("login") }
    var token by remember { mutableStateOf("") }
    var hewanTerpilih by remember { mutableStateOf<Hewan?>(null) }

    val authViewModel = remember { AuthViewModel() }
    val hewanViewModel = remember { HewanViewModel() }

    val logout: () -> Unit = {
        token = ""
        hewanTerpilih = null
        hewanViewModel.resetData()
        currentScreen = "login"
    }

    when (currentScreen) {

        "login" -> LoginScreen(
            viewModel = authViewModel,
            onLoginSuccess = {
                token = it
                currentScreen = "home"
            },
            onNavigateToRegister = {
                currentScreen = "register"
            }
        )

        "register" -> RegisterScreen(
            viewModel = authViewModel,
            onRegisterSuccess = {
                currentScreen = "login"
            },
            onNavigateToLogin = {
                currentScreen = "login"
            }
        )

        "home" -> HomeScreen(
            onLogout = logout,
            onOpenKatalog = {
                currentScreen = "katalog"
            }
        )

        "katalog" -> KatalogScreen(
            token = token,
            viewModel = hewanViewModel,
            onTambahClick = {
                currentScreen = "tambah"
            },
            onEditClick = { hewan ->
                hewanTerpilih = hewan
                currentScreen = "edit"
            },
            onDetailClick = { hewan ->
                hewanTerpilih = hewan
                currentScreen = "detail"
            },
            onKembali = {
                currentScreen = "home"
            },
            onLogout = logout
        )

        "tambah" -> TambahHewanScreen(
            token = token,
            viewModel = hewanViewModel,
            onKembali = {
                currentScreen = "katalog"
            }
        )

        "edit" -> hewanTerpilih?.let { hewan ->
            EditHewanScreen(
                token = token,
                hewan = hewan,
                viewModel = hewanViewModel,
                onKembali = {
                    hewanTerpilih = null
                    currentScreen = "katalog"
                }
            )
        }

        "detail" -> hewanTerpilih?.let { hewan ->
            DetailHewanScreen(
                hewan = hewan,
                onKembali = {
                    hewanTerpilih = null
                    currentScreen = "katalog"
                }
            )
        }
    }
}

@Composable
fun HomeScreen(
    onLogout: () -> Unit,
    onOpenKatalog: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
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
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "🐄",
                    fontSize = 64.sp
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Selamat Datang di TernakKU",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Platform katalog dan informasi produk peternakan. " +
                            "Kelola data hewan ternak dengan mudah melalui aplikasi TernakKU.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(28.dp))

                Button(
                    onClick = onOpenKatalog,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Lihat Katalog")
                }

                Spacer(modifier = Modifier.height(8.dp))

                TextButton(
                    onClick = onLogout,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Logout")
                }
            }
        }
    }
}
