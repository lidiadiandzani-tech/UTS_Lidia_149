package com.example.utslidia149

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/*
 * SOAL 2 - Perbaikan state hoisting
 *
 * State "nama" diangkat (hoisted) dari InputNama ke ParentScreen.
 * InputNama menjadi stateless: hanya menerima value dan callback.
 *
 * Disebut state hoisting karena state dipindahkan ke pemanggil (parent).
 * Data mengalir turun (value), event mengalir naik (onValueChange)
 * = unidirectional data flow. Keuntungan: komponen reusable & mudah diuji,
 * parent menjadi single source of truth, aliran data jelas.
 */
@Composable
fun ParentScreen() {
    var nama by remember { mutableStateOf("") }

    InputNama(
        value = nama,
        onValueChange = { nama = it },
        modifier = Modifier.padding(16.dp)
    )
}

@Composable
fun InputNama(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    TextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text("Nama") },
        modifier = modifier
    )
}
