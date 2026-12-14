# Konsep Call Stack, Call Frames, & Variabel Referensi di Java (Tema: Peminjaman Buku Perpustakaan)

## 1. Tema & Penjelasan Singkat

Kumpulan program ini membahas cara kerja **aliran pemanggilan *method* (*calling sequence*)**, **ruang lingkup memori (*call frames*) pada variabel lokal**, serta **perbedaan perilaku antara variabel primitif dan variabel referensi (*reference variable*)** dalam bahasa pemrograman **Java**. Seluruh konsep tersebut diilustrasikan menggunakan studi kasus **Sistem Peminjaman Buku Perpustakaan** melalui tiga file program terpisah yang masing-masing dapat dijalankan secara mandiri.

## 2. Tujuan Pembelajaran

Setelah mempelajari dan menjalankan ketiga program ini, pembelajar diharapkan mampu:

1. Memahami urutan eksekusi program saat terjadi pemanggilan *method* secara bertingkat (*nested method calls*).
2. Menjelaskan konsep *call stack* dan *call frame* serta bagaimana variabel lokal diisolasi di dalam masing-masing *method*.
3. Membedakan cara kerja penyalinan nilai pada **tipe data primitif** (`int`) dibandingkan penyalinan alamat referensi pada **tipe data objek/referensi** (`BukuData`).
4. Menganalisis dampak perubahan atribut objek melalui dua variabel referensi yang menunjuk ke instans objek yang sama di memori *heap*.

## 3. Ringkasan Materi

Materi dalam pertemuan ini terbagi menjadi tiga demonstrasi utama:

* **Urutan Pemanggilan Method (`UrutanPeminjamanBuku`):** Menunjukkan bahwa ketika `main()` memanggil `prosesPeminjaman()`, eksekusi ditahan sementara hingga `prosesPeminjaman()` dan sub-pemanggilannya (`cetakKartuPinjam()`) selesai dijalankan sebelum kembali melanjutkan baris berikutnya di `main()`.
* **Call Frame & Variabel Sederhana (`CallFrameVariabelBuku`):** Menunjukkan bahwa variabel lokal primitif (`jumlahBuku` di `main()` dan `stokRak` di `cekRakBuku()`) disimpan dalam *call frame* yang terpisah di *stack memory*, sehingga tidak saling memengaruhi satu sama lain.
* **Variabel Primitif vs. Reference Variable (`CallFrameReferensiBuku`):**
  * Pada variabel primitif (`dendaAwal` dan `dendaBaru`), perubahan nilai `dendaBaru = 20000` tidak mengubah nilai `dendaAwal` karena masing-masing menyimpan salinan nilai sendiri.
  * Pada variabel referensi (`buku1` dan `buku2` bertipe `BukuData`), pernyataan `BukuData buku2 = buku1;` menyalin referensi objek yang sama di *heap*. Akibatnya, perubahan `buku2.kategori = "Non-Fiksi"` ikut mengubah hasil pembacaan pada `buku1.kategori`.

## 4. Komponen Utama yang Diterapkan

### A. Membaca Input
* Ketiga program ini **tidak menggunakan input interaktif dari pengguna** (tidak menggunakan kelas `Scanner` maupun `BufferedReader`). Seluruh nilai awal ditetapkan secara langsung di dalam kode (*hardcoded*), seperti `jumlahBuku = 20`, `stokRak = 30`, `dendaAwal = 15000`, dan `new BukuData("Fiksi")`, agar fokus pembelajaran tertuju pada alur memori dan eksekusi *method*.

### B. Variabel dan Operator
* **Variabel & Tipe Data:**
  * **Tipe Primitif (`int`):** `jumlahBuku`, `stokRak`, `dendaAwal`, dan `dendaBaru` untuk menyimpan data numerik bilangan bulat di *stack memory*.
  * **Tipe Referensi (`String` & `BukuData`):** `kategori` (di dalam kelas `BukuData`), serta objek `buku1` dan `buku2` yang menyimpan referensi menuju objek `BukuData` di *heap memory*.
* **Operator yang Digunakan:**
  * **Operator Penugasan (`=`):** Digunakan untuk inisialisasi nilai variabel (`int jumlahBuku = 20`), menyalin nilai primitif (`int dendaBaru = dendaAwal`), menyalin referensi objek (`BukuData buku2 = buku1`), dan mengubah nilai atribut (`buku2.kategori = "Non-Fiksi"`).
  * **Operator Penggabungan String / Konkatenasi (`+`):** Digunakan di dalam `System.out.println(...)` untuk menggabungkan teks keterangan dengan nilai variabel.
  * **Operator Akses Anggota (`.`):** Digunakan untuk mengakses field objek (`buku1.kategori`, `buku2.kategori`) dan mengisi atribut di dalam *constructor* (`this.kategori`).

### C. Menampilkan Output
* `System.out.println()`: Digunakan di seluruh file untuk menampilkan tahapan alur pemanggilan *method*, perbandingan nilai variabel sebelum dan sesudah perubahan, serta baris kosong pemisah (`System.out.println()`).

### D. Menutup Scanner
* Karena ketiga program ini tidak membuka aliran input `Scanner`, **tidak diperlukan pemanggilan `input.close()`** di akhir program.

## 5. Konsep Kunci & Catatan

* **Stack vs. Heap Memory:** Variabel lokal primitif dan referensi disimpan di *stack* (di dalam *call frame* tiap *method*), sedangkan objek yang dibuat dengan kata kunci `new` (seperti `new BukuData("Fiksi")`) dialokasikan di memori *heap*.
* **LIFO (*Last-In, First-Out*) pada Call Stack:** *Method* yang terakhir dipanggil (`cetakKartuPinjam`) akan diselesaikan dan dihapus dari *call stack* terlebih dahulu sebelum kembali ke *method* pemanggilnya (`prosesPeminjaman`, lalu `main`).
* **Aliasing pada Reference Variable:** Ketika dua variabel referensi menunjuk ke objek yang sama (`buku2 = buku1`), keduanya merupakan alias untuk satu objek tunggal di *heap*.
* **Program Mandiri:** Setiap file memiliki metode `public static void main(String[] args)` masing-masing, sehingga dikompilasi dan dijalankan secara terpisah.

## 6. File di Pertemuan Ini

| Nama File | Keterangan |
| :--- | :--- |
| `UrutanPeminjamanBuku.java` | Mendemonstrasikan urutan pemanggilan *method* bertingkat (*typical calling sequence*) dari `main()` $\rightarrow$ `prosesPeminjaman()` $\rightarrow$ `cetakKartuPinjam()`. |
| `CallFrameVariabelBuku.java` | Mendemonstrasikan isolasi *call frame* dan ruang lingkup variabel lokal bertipe primitif antar-`method`. |
| `CallFrameReferensiBuku.java` | Membandingkan perilaku penyalinan nilai pada variabel primitif (`int`) dengan penyalinan referensi objek pada kelas `BukuData`. |
| `README.md` | Dokumentasi pembelajaran untuk ketiga program Java bertema Peminjaman Buku Perpustakaan. |

## 7. Cara Menjalankan

Pastikan **Java Development Kit (JDK)** sudah terpasang di sistem Anda, lalu ikuti langkah berikut melalui terminal atau Command Prompt:

1. **Arahkan terminal ke direktori tempat file disimpan:**
   ```bash
   cd path/ke/folder/proyek
   ```

2. **Kompilasi seluruh file `.java`:**
   ```bash
   javac UrutanPeminjamanBuku.java CallFrameVariabelBuku.java CallFrameReferensiBuku.java
   ```
   *(Atau cukup gunakan `javac *.java`)*

3. **Jalankan masing-masing program secara terpisah sesuai topik yang ingin diamati:**
   * **Menjalankan program urutan pemanggilan *method*:**
     ```bash
     java UrutanPeminjamanBuku
     ```
   * **Menjalankan program *call frame* variabel sederhana:**
     ```bash
     java CallFrameVariabelBuku
     ```
   * **Menjalankan program perbandingan variabel primitif dan referensi:**
     ```bash
     java CallFrameReferensiBuku
     ```

## 8. Kesimpulan

Ketiga program dengan tema **Peminjaman Buku Perpustakaan** ini memberikan pemahaman mendasar tentang bagaimana Java mengelola eksekusi *method* dan alokasi memori. Dengan memahami perbedaan antara *call frame* variabel primitif yang berdiri sendiri dan variabel referensi yang berbagi alamat objek di *heap*, programmer dapat menghindari bug akibat perubahan data objek yang tidak disengaja saat menulis aplikasi Java yang lebih kompleks.