# Aplikasi Layanan Ganti Ban Mobil (`GantiBanMobil.java`)

## 1. Deskripsi Singkat & Tema
Program ini merupakan aplikasi berbasis konsol (*Command Line Interface* / CLI) yang ditulis dalam bahasa pemrograman **Java** dengan tema **Layanan Ganti Ban Mobil**. Program ini mensimulasikan sistem pencatatan transaksi sederhana pada bengkel ban mobil, di mana pengguna dapat memasukkan data kendaraan (plat nomor, merk mobil, nama pemilik) dan memilih paket layanan ganti ban yang tersedia untuk kemudian menghitung serta menampilkan rincian total biayanya.

---

## 2. Tujuan Pembelajaran
Setelah mempelajari dan menjalankan kode program ini, diharapkan pembelajar mampu:
1. Memahami struktur dasar program Java menggunakan kelas dan metode `main`.
2. Menerapkan input interaktif dari pengguna menggunakan kelas `java.util.Scanner`.
3. Menggunakan berbagai tipe data primitif dan non-primitif (`String`, `int`, `double`) beserta operator aritmatika sederhana.
4. Mengimplementasikan struktur kontrol percabangan (`switch-case`) untuk menangani pilihan menu.
5. Membuat dan memanggil fungsi (*method*) statis dengan parameter untuk memisahkan logika tampilan output.

---

## 3. Ringkasan Materi
Kode ini merangkum konsep-konsep fundamental dalam pemrograman berorientasi objek dan prosedural di Java:
* **Input/Output Standar:** Interaksi antara pengguna dan sistem melalui terminal menggunakan `Scanner` dan `System.out`.
* **Deklarasi Variabel & Tipe Data:** Penyimpanan data sementara di memori selama program berjalan.
* **Percabangan (*Control Statement*):** Pengambilan keputusan berdasarkan input angka menggunakan blok `switch`.
* **Ekspresi (*Expression*):** Evaluasi nilai dan operasi matematika untuk menentukan total biaya.
* **Modularitas dengan Method:** Penggunaan *method* `tampilData(...)` untuk menjaga kode di dalam `main` tetap rapi dan terstruktur.

---

## 4. Komponen Utama yang Diterapkan

### A. Membaca Input
Program mengimpor kelas `java.util.Scanner` dan membuat objek `input` untuk menangkap masukan dari keyboard (`System.in`):
* `input.nextLine()` digunakan untuk membaca data teks berupa `plat`, `merk`, dan `pemilik`.
* `input.nextInt()` digunakan untuk membaca pilihan menu layanan berupa bilangan bulat (`pilihan`).

### B. Variabel dan Operator
* **Variabel:**
  * `String`: `plat`, `merk`, `pemilik`, `layanan` (menyimpan teks).
  * `int`: `pilihan` (menyimpan nomor pilihan menu).
  * `double`: `biaya`, `total` (menyimpan nominal harga dan total pembayaran dalam format desimal).
* **Operator & Ekspresi:**
  * Operator penugasan (`=`) digunakan untuk memberikan nilai pada variabel di dalam blok `switch` dan saat inisialisasi.
  * Operator penjumlahan (`+`) digunakan pada ekspresi `total = biaya + 0;` serta untuk menggabungkan teks (*string concatenation*) saat mencetak hasil.

### C. Menampilkan Output
* Menggunakan `System.out.print()` untuk menampilkan prompt input agar kursor tetap berada di baris yang sama.
* Menggunakan `System.out.println()` untuk mencetak judul, daftar menu, dan rincian struk transaksi di dalam *method* `tampilData(...)`.

### D. Menutup Scanner
* Pada akhir metode `main`, dipanggil perintah `input.close();` untuk membebaskan sumber daya (*resource*) sistem yang digunakan oleh objek `Scanner` setelah proses input selesai dilakukan.

---

## 5. Konsep Kunci & Catatan
* **Nama File vs Nama Kelas:** Karena kelas dideklarasikan sebagai `public class GantiBanMobil`, nama file **wajib** disimpan sebagai `GantiBanMobil.java` (bersifat *case-sensitive*).
* **Penanganan Kasus Default (`default`):** Blok `switch` menyertakan cabang `default` sebagai validasi sederhana jika pengguna memasukkan angka selain `1` atau `2`, sehingga program tidak mengalami *error* dan tetap memberikan nilai default (`"Tidak tersedia"` dan biaya `0.0`).
* **Static Method:** Metode `tampilData` menggunakan kata kunci `static` agar dapat dipanggil langsung dari dalam metode `main` yang juga bersifat `static` tanpa perlu membuat objek dari kelas `GantiBanMobil`.

---

## 6. File di Pertemuan Ini
| Nama File | Keterangan |
| :--- | :--- |
| `GantiBanMobil.java` | Kode sumber utama program simulasi layanan ganti ban mobil. |
| `README.md` | Dokumentasi penjelasan struktur, materi, dan cara menjalankan program. |

---

## 7. Cara Menjalankan
Pastikan **Java Development Kit (JDK)** sudah terpasang di komputer Anda. Ikuti langkah-langkah berikut melalui terminal atau *Command Prompt*:

1. **Arahkan terminal ke direktori tempat file disimpan:**
   ```bash
   cd lokasi/folder/anda
   ```
2. **Kompilasi kode sumber Java menjadi bytecode (`.class`):**
   ```bash
   javac GantiBanMobil.java
   ```
3. **Jalankan program yang telah dikompilasi:**
   ```bash
   java GantiBanMobil
   ```
4. **Masukkan data sesuai instruksi yang muncul di layar.**

---

## 8. Kesimpulan
Program `GantiBanMobil.java` berhasil mendemonstrasikan bagaimana konsep dasar pemrograman Java—mulai dari pembacaan input, pengelolaan variabel, kontrol alur `switch-case`, hingga pembuatan *method* berparameter—dapat digabungkan untuk membangun aplikasi transaksi sederhana yang terstruktur, mudah dibaca, dan fungsional.