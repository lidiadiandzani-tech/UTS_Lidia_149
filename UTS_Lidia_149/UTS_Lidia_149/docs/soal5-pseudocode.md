# Soal 5 - Source code ke pseudocode

```
DEFINISIKAN struktur Jadwal: mataKuliah, hari, jam

MULAI
  jadwalHariIni <- daftar kosong
  UNTUK SETIAP item DALAM daftar jadwal (urut dari awal sampai akhir)
      JIKA item.hari = "Senin" MAKA
          teks <- item.jam + " - " + item.mataKuliah
          tambahkan teks ke akhir jadwalHariIni
      AKHIR JIKA
  AKHIR UNTUK
  KEMBALIKAN jadwalHariIni
SELESAI
```

**Data yang dipilih `filter`:** `filter { it.hari == "Senin" }` hanya meloloskan objek `Jadwal`
yang `hari`-nya tepat `"Senin"`. Jadwal hari lain dibuang. Hasilnya `List<Jadwal>`.

**Informasi yang diambil `map`:** `map { "${it.jam} - ${it.mataKuliah}" }` mengubah tiap `Jadwal`
hasil filter menjadi satu String gabungan `jam` dan `mataKuliah` dengan pemisah `" - "`,
misalnya `"08.00 - Pemrograman Mobile"`. Properti `hari` tidak ikut dibawa. Hasil akhirnya `List<String>`.

**Urutan data:** Urutan dipertahankan karena `filter` dan `map` memproses elemen satu per satu dari
indeks pertama sampai terakhir dan tidak melakukan pengurutan. Jadwal Senin yang lebih awal di list
asli tetap lebih awal pada hasil. Keduanya membuat list baru tanpa mengubah list `jadwal` asli.
