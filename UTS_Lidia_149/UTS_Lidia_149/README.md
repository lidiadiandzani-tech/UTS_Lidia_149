# UTS Pemrograman Mobile - Paket Soal C (Jetpack Compose)

Nama : ................
NIM  : ................
Kelas: ................

Repository ini berisi jawaban Paket Soal C berupa proyek Android (Kotlin + Jetpack Compose).

## Struktur

| Soal | Topik | File |
|------|-------|------|
| 1 | Analisis Navigation Compose | `app/src/main/java/com/example/utslidia149/Soal1Navigation.kt` |
| 2 | State hoisting | `.../Soal2StateHoisting.kt` |
| 3 | LazyColumn + Card (daftar tugas) | `.../Soal3DaftarTugas.kt` |
| 4 | Menu utama LazyVerticalGrid | `.../Soal4MenuUtama.kt` |
| 5 | Source code ke pseudocode | `.../Soal5Jadwal.kt` dan `docs/soal5-pseudocode.md` |

## Cara menjalankan

1. Buka folder ini di Android Studio (Koala atau lebih baru), lalu tunggu Gradle sync.
2. Jalankan modul `app` di emulator/perangkat. Tekan tombol "Soal 1" sampai "Soal 4" untuk melihat demo tiap soal.

---

## Jawaban Soal 1 - Analisis alur Navigation Compose

- **(a) Halaman pertama:** `HomeScreen`, karena `startDestination = "home"`.
- **(b) Route saat tombol detail ditekan:** `"detail/42"`. Nilai `42` mengisi placeholder `{id}` pada route `"detail/{id}"`.
- **(c) Asal nilai `id`:** dari argument route, lewat `entry.arguments?.getString("id")`. Nama `"id"` cocok dengan `{id}` pada route, sehingga bernilai `"42"` (String).
- **(d) Nilai pengganti:** `"-"`. Operator elvis `?:` dipakai ketika `arguments` atau `getString("id")` bernilai `null`.
- **(e) Fungsi `NavHost`:** wadah navigation graph. Ia mendefinisikan route beserta Composable tujuannya, menentukan halaman awal (`startDestination`), dan menampilkan destination yang aktif sesuai perintah `navController`.

## Jawaban Soal 2 - State hoisting

Kode: lihat `Soal2StateHoisting.kt`.

State `nama` dikelola di `ParentScreen`, sedangkan `InputNama` menjadi stateless dan hanya menerima `value` serta `onValueChange`.

Disebut **state hoisting** karena state "diangkat" dari komponen anak ke pemanggilnya (parent). State turun lewat `value` dan event naik lewat callback `onValueChange` (*unidirectional data flow*). Keuntungannya:
1. `InputNama` mudah dipakai ulang dan diuji.
2. Parent menjadi *single source of truth*, sehingga nilai bisa dipakai komponen lain (validasi, ViewModel).
3. Aliran data lebih jelas dan mudah dilacak.

## Jawaban Soal 3 - LazyColumn dan Card

Kode: lihat `Soal3DaftarTugas.kt`.

**Fungsi `LazyColumn`:** menampilkan daftar vertikal yang bisa di-scroll dan hanya menyusun item yang terlihat di layar (serta sekitarnya). Hasilnya hemat memori dan lancar untuk daftar panjang, berbeda dengan `Column` biasa yang menyusun semua item sekaligus. `items(daftarTugas)` membuat satu `Card` untuk setiap data sehingga daftar dapat berubah tanpa mengubah kode tampilan.

## Jawaban Soal 4 - Menu utama

Kode: lihat `Soal4MenuUtama.kt`. Menu ditampilkan dengan `LazyVerticalGrid(columns = GridCells.Fixed(2))`. Setiap `MenuCard` dapat ditekan dan memanggil callback `onMenuClick(nama)`. Callback tersebut dapat dihubungkan ke `navController.navigate(...)` tanpa harus membuat halaman tujuannya.

## Jawaban Soal 5 - Pseudocode

Lihat `docs/soal5-pseudocode.md`.

Ringkasan: `filter` memilih jadwal yang `hari`-nya `"Senin"`; `map` mengambil `jam` dan `mataKuliah` lalu menggabungkannya menjadi String `"jam - mataKuliah"`; urutan asli dipertahankan karena kedua fungsi memproses elemen berurutan tanpa pengurutan.
