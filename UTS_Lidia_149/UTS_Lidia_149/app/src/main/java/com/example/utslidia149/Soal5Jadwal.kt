package com.example.utslidia149

/*
 * SOAL 5 - Source code ke pseudocode
 * Pseudocode lengkap dan penjelasan ada di docs/soal5-pseudocode.md
 */
data class Jadwal(val mataKuliah: String, val hari: String, val jam: String)

fun jadwalHariIni(jadwal: List<Jadwal>): List<String> =
    jadwal
        .filter { it.hari == "Senin" }
        .map { "${it.jam} - ${it.mataKuliah}" }
