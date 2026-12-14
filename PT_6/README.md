# Sistem Penjualan Tanaman Hias

## 1. Tema & Penjelasan Singkat
Program ini merupakan aplikasi berbasis konsol (*Command Line Interface* / CLI) yang ditulis dalam bahasa pemrograman **Java** dengan tema **Sistem Penjualan Tanaman Hias**. Aplikasi ini menerapkan arsitektur berorientasi objek (*multi-class*) untuk mengelola inventaris toko tanaman hias sekaligus memproses transaksi penjualan—mulai dari menampilkan daftar tanaman, menambah, menghapus, mengubah stok, menghitung total belanja beserta diskon bertingkat, memvalidasi pembayaran, memperbarui sisa stok, hingga mencetak struk pembelian.

---

## 2. Tujuan Pembelajaran
Setelah mempelajari dan menjalankan program ini, pembelajar diharapkan mampu:
1. Menerapkan prinsip **Pemrograman Berorientasi Objek (OOP)** dengan membagi tanggung jawab program ke dalam beberapa kelas terpisah (*separation of concerns*).
2. Mengimplementasikan konsep **Enkapsulasi (*Encapsulation*)** menggunakan *access modifier* `private` serta metode *getter* dan *setter*.
3. Mengelola kumpulan objek menggunakan **Array** statis beserta operasi manipulasi data (tambah, tampil, ubah, dan hapus elemen dengan pergeseran indeks).
4. Mengelola input pengguna lintas metode dan kelas menggunakan satu objek `Scanner` yang diteruskan sebagai parameter.
5. Menerapkan struktur kontrol perulangan (`do-while`, `for`) dan percabangan (`if-else`, `switch-case`) dalam alur aplikasi menu interaktif.

---

## 3. Ringkasan Materi
Sistem ini dibangun menggunakan empat kelas yang saling berinteraksi:
* **Model Data (`Tanaman`):** Merepresentasikan entitas tanaman hias dengan atribut terenkapsulasi (`nama`, `harga`, `stok`).
* **Manajemen Inventaris (`PengelolaanTanaman`):** Menyimpan array `daftarTanaman` berkapasitas 100 item, menginisialisasi 4 data tanaman bawaan di dalam *constructor*, serta menyediakan fitur CRUD (*Create, Read, Update, Delete*).
* **Logika Bisnis & Kasir (`TransaksiTanaman`):** Menghitung subtotal, menerapkan diskon bertingkat (5% dan 10%), memvalidasi ketersediaan stok dan kecukupan uang bayar, mengurangi stok setelah transaksi berhasil, dan mencetak struk.
* **Titik Masuk Program (`MainProgramPenjualanTanaman`):** Menyediakan menu utama berbasis perulangan `do-while` dan `switch` untuk menghubungkan pengguna dengan fitur pengelolaan dan transaksi.

---

## 4. Komponen Utama yang Diterapkan

### A. Membaca Input
* Satu objek `Scanner input = new Scanner(System.in);` diinstansiasi di `MainProgramPenjualanTanaman` lalu dikirimkan sebagai parameter ke metode-metode di `PengelolaanTanaman` dan `TransaksiTanaman`.
* `input.nextInt()`: Digunakan untuk membaca pilihan menu, nomor urut tanaman, harga, stok baru, jumlah pembelian, dan nominal uang pembayaran.
* `input.nextLine()`: Digunakan untuk membaca input teks seperti `nama` tanaman dan `pembeli`, sekaligus untuk membersihkan sisa karakter *newline* (`\n`) di buffer setelah pemanggilan `nextInt()`.

### B. Variabel dan Operator
* **Variabel & Tipe Data:**
  * `String`: `nama`, `pembeli` (menyimpan nama tanaman dan nama pembeli).
  * `int`: `harga`, `stok`, `jumlahTanaman`, `pilihan`, `nomor`, `stokBaru`, `jumlah`, `total`, `diskon`, `bayar`, `uang` (menyimpan nilai bilangan bulat).
  * Array & Referensi Objek: `Tanaman[] daftarTanaman`, `Tanaman tanaman`, `PengelolaanTanaman pengelolaan`, `TransaksiTanaman transaksi`.
* **Operator yang Digunakan:**
  * **Aritmatika (`*`, `/`, `+`, `-`):** Menghitung subtotal (`harga * jumlah`), persentase diskon (`total * 10 / 100`), total bayar (`total - diskon`), dan uang kembalian (`uang - bayar`).
  * **Unary Increment & Decrement (`++`, `--`):** Digunakan pada `jumlahTanaman++`, `i++`, dan `jumlahTanaman--`.
  * **Relasional & Logika (`==`, `!=`, `<`, `>`, `<=`, `>=`, `||`):** Digunakan pada kondisi berhenti perulangan (`pilihan != 0`), pengecekan batas indeks array, validasi nilai positif, penentuan syarat diskon, dan pengecekan kecukupan uang bayar.

### C. Menampilkan Output
* `System.out.print()`: Menampilkan label prompt input agar kursor tetap berada pada baris yang sama.
* `System.out.println()`: Menampilkan menu utama, tabel daftar tanaman hias, pesan validasi/error, rincian tagihan, serta format struk pembelian lengkap.

### D. Menutup Scanner
* Perintah `input.close();` dipanggil satu kali di bagian paling akhir metode `main` pada kelas `MainProgramPenjualanTanaman` setelah pengguna memilih menu `0` (keluar dari perulangan `do-while`), sehingga seluruh operasi pembacaan input selesai sebelum *stream* ditutup.

---

## 5. Konsep Kunci & Catatan
* **Enkapsulasi Penuh pada Kelas `Tanaman`:** Semua atribut (`nama`, `harga`, `stok`) bersifat `private` sehingga kelas luar seperti `TransaksiTanaman` wajib menggunakan `tanaman.getStok()` dan `tanaman.setStok(...)` untuk memperbarui jumlah stok.
* **Pergeseran Array saat Hapus Data:** Pada `hapusTanaman()`, saat sebuah elemen dihapus, elemen-elemen di sebelah kanannya digeser satu posisi ke kiri menggunakan perulangan `for` agar tidak menyisakan celah `null` di tengah array.
* **Aturan Diskon Transaksi:**
  * Total belanja $\ge \text{Rp } 200.000$ mendapatkan diskon **10%**.
  * Total belanja $\ge \text{Rp } 100.000$ (hingga $< \text{Rp } 200.000$) mendapatkan diskon **5%**.
  * Total belanja $< \text{Rp } 100.000$ mendapatkan diskon **0%**.
* **Pemisahan File Kelas:** Setiap kelas `public` wajib disimpan dalam file `.java` dengan nama yang sama persis dengan nama kelasnya.

---

## 6. File di Pertemuan Ini
| Nama File | Keterangan |
| :--- | :--- |
| `Tanaman.java` | Kelas model yang merepresentasikan entitas tanaman hias beserta atribut `private`, *constructor*, *getter*, dan *setter*. |
| `PengelolaanTanaman.java` | Kelas pengelola daftar tanaman menggunakan array statis (tampil daftar, tambah, hapus, dan edit stok). |
| `TransaksiTanaman.java` | Kelas pemroses transaksi penjualan, perhitungan total & diskon, validasi stok/pembayaran, dan pencetak struk. |
| `MainProgramPenjualanTanaman.java` | Kelas utama (*entry point*) berisi metode `main` dan perulangan menu interaktif aplikasi. |
| `README.md` | Dokumentasi lengkap proyek Sistem Penjualan Tanaman Hias. |

---

## 7. Cara Menjalankan
Pastikan seluruh file `.java` berada di dalam **satu folder yang sama** dan **Java Development Kit (JDK)** sudah terpasang:

1. **Buka terminal / Command Prompt dan arahkan ke folder proyek:**
   ```bash
   cd path/ke/folder/proyek
   ```
2. **Kompilasi seluruh file sumber Java:**
   ```bash
   javac Tanaman.java PengelolaanTanaman.java TransaksiTanaman.java MainProgramPenjualanTanaman.java
   ```
   *(Atau cukup jalankan `javac *.java`)*
3. **Jalankan kelas utama yang memiliki metode `main`:**
   ```bash
   java MainProgramPenjualanTanaman
   ```
4. **Gunakan menu interaktif** dengan mengetikkan angka `1`–`5` untuk mengelola data atau melakukan transaksi, dan angka `0` untuk keluar dari program.

---

## 8. Kesimpulan
Proyek **Sistem Penjualan Tanaman Hias** mendemonstrasikan penerapan arsitektur OOP yang rapi dan modular dalam bahasa Java. Dengan memisahkan model data (`Tanaman`), manajemen koleksi (`PengelolaanTanaman`), logika transaksi (`TransaksiTanaman`), dan antarmuka menu utama (`MainProgramPenjualanTanaman`), kode menjadi lebih terstruktur, mudah dibaca, dan mudah dikembangkan di masa mendatang (misalnya dengan mengganti array statis menjadi `ArrayList` atau menyimpan riwayat transaksi ke file).