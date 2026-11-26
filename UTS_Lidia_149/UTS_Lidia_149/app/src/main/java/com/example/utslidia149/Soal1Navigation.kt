package com.example.utslidia149

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

/*
 * SOAL 1 - Analisis alur Navigation Compose
 *
 * (a) Halaman pertama   : HomeScreen, karena startDestination = "home".
 * (b) Route tombol detail: "detail/42" (mengisi placeholder {id} pada "detail/{id}").
 * (c) Asal nilai id      : dari argument route, entry.arguments?.getString("id").
 * (d) Nilai pengganti    : "-" (operator elvis ?: bila arguments/getString bernilai null).
 * (e) Fungsi NavHost     : wadah navigation graph; mendefinisikan route + Composable tujuan,
 *                          menentukan startDestination, dan menampilkan destination aktif
 *                          sesuai perintah navController.
 */
@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController, startDestination = "home") {
        composable("home") {
            HomeScreen(
                onDetail = {
                    navController.navigate("detail/42")
                }
            )
        }
        composable("detail/{id}") { entry ->
            val id = entry.arguments?.getString("id") ?: "-"
            DetailScreen(id = id)
        }
    }
}

// Stub sederhana agar kode dapat dikompilasi (tidak dibahas pada soal).
@Composable
fun HomeScreen(onDetail: () -> Unit) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Home")
        Button(onClick = onDetail) { Text("Lihat Detail") }
    }
}

@Composable
fun DetailScreen(id: String) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Detail, id = $id")
    }
}
