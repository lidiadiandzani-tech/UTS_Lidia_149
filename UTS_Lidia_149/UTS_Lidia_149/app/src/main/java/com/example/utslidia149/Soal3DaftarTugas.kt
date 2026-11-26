package com.example.utslidia149

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/*
 * SOAL 3 - Daftar tugas dengan LazyColumn dan Card
 *
 * Fungsi LazyColumn: menampilkan daftar vertikal yang dapat di-scroll dan hanya
 * menyusun (compose) item yang terlihat di layar beserta sekitarnya, sehingga
 * hemat memori dan lancar untuk daftar panjang (berbeda dengan Column biasa yang
 * menyusun semua item sekaligus). items(daftarTugas) membuat satu Card untuk
 * setiap data, sehingga daftar dapat bertambah/berkurang tanpa mengubah kode UI.
 */
data class Tugas(val judul: String, val tanggal: String)

@Composable
fun DaftarTugasScreen(
    daftarTugas: List<Tugas> = listOf(
        Tugas("Laporan Praktikum Compose", "30 November 2026"),
        Tugas("Makalah Pemrograman Mobile", "5 Desember 2026")
    ),
    onDetailClick: (Tugas) -> Unit = {}
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(daftarTugas) { tugas ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = tugas.judul,
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text(
                            text = "Dikumpulkan: ${tugas.tanggal}",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                    Button(onClick = { onDetailClick(tugas) }) {
                        Text("Detail")
                    }
                }
            }
        }
    }
}
