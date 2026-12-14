# Aplikasi Penyewaan Kamera (`PenyewaanKamera.java`)

## 1. Tema & Penjelasan Singkat

Program ini merupakan aplikasi berbasis konsol (*Command Line Interface* / CLI) yang ditulis dalam bahasa pemrograman **Java** dengan tema **Sistem Penyewaan Kamera**. Aplikasi ini mensimulasikan proses transaksi penyewaan unit kamera (DSLR dan Mirrorless) mulai dari pengaturan stok awal, pencatatan identitas penyewa, pemilihan unit kamera, validasi stok dan durasi sewa, perhitungan diskon bertingkat serta pajak 10%, hingga pengecekan status pembayaran dan pembaruan sisa stok.

## 2. Tujuan Pembelajaran

Setelah mempelajari dan menjalankan program ini, pembelajar diharapkan mampu:

1. Memahami konsep dasar **Pemrograman Berorientasi Objek (OOP)** dalam Java melalui pembuatan *class*, *attribute*, *constructor*, dan *method*.
2. Mengelola interaksi input pengguna dari konsol menggunakan kelas `java.util.Scanner`, termasuk menangani perpindahan input antara angka dan teks.
3. Menerapkan struktur kontrol percabangan (`if-else` dan `switch` *expression*) untuk validasi dan pengambilan keputusan.
4. Membuat dan memanggil *static method* untuk memecah logika perhitungan bisnis (diskon dan total biaya).
5. Mengimplementasikan operator aritmatika, relasional, dan logika dalam simulasi transaksi nyata.

## 3. Ringkasan Materi

Kode `PenyewaanKamera.java` menggabungkan konsep pemrograman prosedural dan dasar-dasar OOP:

* **Class & Object:** Pemisahan entitas ke dalam kelas `Penyewa` (menyimpan nama dan nomor HP) dan `Kamera` (menyimpan jenis, harga sewa, stok, serta perilaku `kurangiStok()`).
* **Constructor & Instansiasi:** Penggunaan kata kunci `new` untuk menginisialisasi objek `dslr`, `mirrorless`, dan `penyewa`.
* **Percabangan Modern (`switch` expression):** Pemilihan objek kamera berdasarkan nomor menu menggunakan sintaks panah (`->`).
* **Perhitungan Finansial:** Penggunaan `Math.round()` untuk pembulatan nilai pajak 10% pada tipe data `long`.
* **Validasi Input & Early Return:** Menghentikan eksekusi program lebih awal (`return`) apabila pilihan menu salah, durasi tidak valid, atau stok habis.

## 4. Komponen Utama yang Diterapkan

### A. Membaca Input

Program mendeklarasikan `static Scanner input = new Scanner(System.in);` di tingkat kelas agar dapat diakses di seluruh metode `main`:

* `input.nextInt()`: Digunakan untuk membaca input bilangan bulat seperti `stokDslr`, `stokMirrorless`, `pilihan`, `durasi`, dan `bayar`.
* `input.nextLine()`: Digunakan untuk membaca input teks (`nama` dan `noHP`). Terdapat pemanggilan `input.nextLine();` tambahan setelah `nextInt()` untuk membersihkan karakter *newline* (`\n`) yang tersisa di buffer.

### B. Variabel dan Operator

* **Variabel & Tipe Data:**
  * `String`: `nama`, `noHP`, `jenis` (menyimpan data teks).
  * `int`: `hargaSewa`, `stok`, `stokDslr`, `stokMirrorless`, `pilihan`, `durasi`, `subtotal`, `bayar` (menyimpan bilangan bulat).
  * `long`: `total` (menyimpan total biaya hasil pembulatan `Math.round()`).
  * Tipe Referensi Objek: `Kamera` (`dslr`, `mirrorless`, `kamera`) dan `Penyewa` (`penyewa`).
* **Operator yang Digunakan:**
  * **Aritmatika (`*`, `-`, `/`, `+`):** Menghitung `subtotal`, potongan diskon `(subtotal * hitungDiskon(durasi) / 100)`, pajak, serta kembalian atau kekurangan bayar.
  * **Unary Decrement (`--`):** Digunakan pada `stok--` di dalam metode `kurangiStok()`.
  * **Relasional & Logika (`>`, `<=`, `>=`, `||`):** Digunakan untuk menentukan persentase diskon, memvalidasi kondisi `durasi <= 0 || kamera.stok <= 0`, dan mengecek status pelunasan `bayar >= total`.

### C. Menampilkan Output

* `System.out.print()`: Menampilkan label pertanyaan input di konsol tanpa berpindah baris.
* `System.out.println()`: Menampilkan daftar pilihan kamera beserta stoknya, struk rincian penyewaan (nama, no. HP, kamera, durasi, total biaya), status pembayaran (lunas/belum lunas), serta sisa stok terkini.

### D. Menutup Scanner

* Perintah `input.close();` dipanggil sebelum program berakhir—baik pada jalur normal di akhir metode `main` maupun di dalam blok validasi `default` dan `if` saat terjadi *early return*—untuk memastikan sumber daya *stream* input ditutup dengan aman.

## 5. Konsep Kunci & Catatan

* **Buffer `Scanner` (`nextInt()` ke `nextLine()`):** Saat pengguna menekan *Enter* setelah memasukkan angka pada `nextInt()`, karakter baris baru tidak ikut terbaca. Pemanggilan `input.nextLine();` sebelum membaca `Nama Penyewa` sangat krusial agar input nama tidak terlewati.
* **Aturan Diskon & Pajak:**
  * Durasi $> 5$ hari mendapatkan diskon **10%**.
  * Durasi $> 3$ hari (4–5 hari) mendapatkan diskon **5%**.
  * Durasi $\le 3$ hari tidak mendapatkan diskon (**0%**).
  * Pajak sebesar **10%** dihitung dari subtotal *setelah* dikurangi diskon.
* **Struktur Multi-Class dalam Satu File:** File ini memiliki tiga kelas (`Penyewa`, `Kamera`, dan `PenyewaanKamera`), namun hanya kelas utama `PenyewaanKamera` yang memiliki modifier `public` sehingga nama file harus sesuai dengannya.

## 6. File di Pertemuan Ini

| Nama File | Keterangan |
| :--- | :--- |
| `PenyewaanKamera.java` | Kode sumber utama yang berisi kelas `Penyewa`, `Kamera`, dan kelas utama `PenyewaanKamera`. |
| `README.md` | Dokumentasi lengkap mengenai konsep, komponen kode, dan panduan menjalankan program. |

## 7. Cara Menjalankan

Pastikan **Java Development Kit (JDK)** (minimal versi 14 ke atas karena menggunakan *switch expression* dengan tanda `->`) sudah terpasang di sistem Anda:

1. **Buka terminal / Command Prompt dan masuk ke folder penyimpanan file:**
   ```bash
   cd path/ke/folder/anda
   ```
2. **Kompilasi kode sumber Java:**
   ```bash
   javac PenyewaanKamera.java
   ```
3. **Jalankan program:**
   ```bash
   java PenyewaanKamera
   ```
4. **Ikuti instruksi di layar** untuk memasukkan stok awal kamera, data penyewa, pilihan kamera, durasi sewa, dan nominal pembayaran.

## 8. Kesimpulan

Program `PenyewaanKamera.java` memberikan gambaran nyata bagaimana pemodelan objek sederhana menggunakan `class` dapat dipadukan dengan logika percabangan, validasi input, dan perhitungan aritmatika untuk membangun sistem transaksi penyewaan berbasis konsol yang terstruktur dan mudah dikembangkan lebih lanjut (seperti menambahkan *access modifier* `private` beserta *getter/setter* untuk enkapsulasi penuh).