package com.example.utslidia149

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

/*
 * SOAL 4 - Menu utama aplikasi akademik (LazyVerticalGrid, 2 kolom)
 * Setiap kartu berisi nama menu dan dapat ditekan (callback onMenuClick).
 */
data class MenuItem(val nama: String)

@Composable
fun MenuUtamaScreen(
    onMenuClick: (String) -> Unit = {}
) {
    val menus = listOf(
        MenuItem("Profil"),
        MenuItem("Jadwal"),
        MenuItem("Nilai"),
        MenuItem("Tagihan")
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Menu Akademik",
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            textAlign = TextAlign.Center
        )

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(menus) { menu ->
                MenuCard(
                    nama = menu.nama,
                    onClick = { onMenuClick(menu.nama) }
                )
            }
        }
    }
}

@Composable
fun MenuCard(
    nama: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .height(100.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(text = nama, style = MaterialTheme.typography.titleMedium)
        }
    }
}

/*
 * Contoh callback navigasi (dipakai bersama NavHost):
 *
 * MenuUtamaScreen(
 *     onMenuClick = { namaMenu ->
 *         when (namaMenu) {
 *             "Profil"  -> navController.navigate("profil")
 *             "Jadwal"  -> navController.navigate("jadwal")
 *             "Nilai"   -> navController.navigate("nilai")
 *             "Tagihan" -> navController.navigate("tagihan")
 *         }
 *     }
 * )
 */
