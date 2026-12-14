# Sistem Penyewaan Ruang Studio Musik

## 1. Deskripsi Singkat
Program ini merupakan aplikasi berbasis konsol (*Command Line Interface*) yang dibuat menggunakan bahasa pemrograman **Java** untuk mensimulasikan **Sistem Penyewaan Ruang Studio Musik**. Aplikasi ini memungkinkan pengguna (kasir atau pelanggan) untuk memasukkan nama pelanggan, memilih jenis ruangan studio beserta fasilitas dan tarifnya, menentukan durasi penyewaan, menghitung total biaya secara otomatis (termasuk potongan diskon jika memenuhi syarat), dan mencetak struk transaksi penyewaan.

---

## 2. Tujuan Pembelajaran
Setelah mempelajari dan menjalankan kode pada proyek ini, pembelajar diharapkan mampu:
1. Memahami dan menerapkan konsep dasar **Pemrograman Berorientasi Objek (OOP)** di Java, meliputi *Class*, *Object*, *Encapsulation*, *Inheritance*, dan *Polymorphism*.
2. Mengelola interaksi pengguna melalui terminal menggunakan kelas `Scanner`.
3. Menerapkan struktur kontrol percabangan (`if-else`) untuk validasi data, pemilihan objek, dan perhitungan diskon.
4. Mengorganisasikan beberapa kelas ke dalam satu *package* (`package studio`).

---

## 3. Ringkasan Materi
Program ini menggabungkan konsep fundamental pemrograman Java dan pilar utama OOP:
* **Package:** Mengelompokkan seluruh kelas terkait ke dalam namespace `studio`.
* **Encapsulation (Enkapsulasi):** Melindungi atribut kelas menggunakan *access modifier* `private` dan menyediakan akses terkontrol melalui metode *Getter* dan *Setter* (contohnya pada kelas `Pelanggan`, `RuangStudio`, dan `TransaksiSewa`).
* **Inheritance (Pewarisan):** Kelas `StudioLatihan`, `StudioBandPro`, dan `StudioRekamanLive` mewarisi atribut dan metode dari kelas induk `RuangStudio` menggunakan kata kunci `extends` dan `super()`.
* **Polymorphism (Polimorfisme):** Variabel bertipe `RuangStudio` di kelas utama dapat menampung objek dari berbagai kelas turunannya sesuai dengan pilihan pengguna saat *runtime*.

---

## 4. Komponen Utama yang Diterapkan

### A. Membaca Input
Program menggunakan kelas `java.util.Scanner` untuk menangkap masukan dari pengguna melalui keyboard:
* `input.nextLine()` digunakan untuk membaca teks nama pelanggan (`String`).
* `input.nextInt()` digunakan untuk membaca angka pilihan tipe studio dan lama durasi sewa (`int`).

### B. Variabel dan Operator
* **Variabel & Tipe Data:** Menggunakan tipe data primitif seperti `int` (untuk pilihan dan durasi jam), `double` (untuk harga, diskon, dan total bayar), serta tipe data referensi seperti `String` dan objek kustom (`Pelanggan`, `RuangStudio`, `TransaksiSewa`).
* **Operator Aritmatika:** Menggunakan perkalian (`*`) untuk menghitung harga awal (`lamaSewa * hargaPerJam`) dan persentase diskon (`totalHarga * 0.20`), serta pengurangan (`-`) untuk mengurangi harga awal dengan diskon.
* **Operator Relasional & Logika:** Menggunakan operator perbandingan (`==`, `>`) pada blok `if-else` untuk menentukan tipe ruangan, memvalidasi durasi sewa minimal (`lamaSewa > 0`), dan mengecek syarat diskon (`lamaSewa > 3`).

### C. Menampilkan Output
Program menggunakan `System.out.println()` dan `System.out.print()` untuk menampilkan antarmuka menu pilihan dan mencetak rincian struk pembayaran. Penggunaan karakter *escape* seperti `\n` (baris baru) dan `\t` (tabulasi) diterapkan agar tampilan struk terlihat rapi dan sejajar.

### D. Menutup Scanner
Di akhir eksekusi pada metode `main`, program memanggil `input.close();` untuk membebaskan sumber daya sistem (*resource leak prevention*) yang digunakan oleh objek `Scanner`.

---

## 5. Konsep Kunci & Catatan
* **Aturan Diskon Otomatis:** Pelanggan yang menyewa studio **lebih dari 3 jam** (`lamaSewa > 3`) secara otomatis mendapatkan potongan diskon sebesar **20%**.
* **Pembulatan Ke Atas:** Perhitungan diskon dan total harga menggunakan fungsi bawaan Java `Math.ceil()` untuk membulatkan nilai pecahan desimal ke atas.
* **Validasi Durasi Sewa:** Pada metode `setLamaSewa()`, terdapat pengecekan agar nilai jam yang dimasukkan tidak bernilai negatif. Jika pengguna memasukkan angka $\le 0$, durasi akan otomatis diatur menjadi `0`.
* **Default Pilihan Studio:** Jika pengguna memasukkan angka selain `2` atau `3` pada menu pilihan studio, sistem secara *default* akan memilih `StudioLatihan` (Reguler).

---

## 6. File di Pertemuan Ini
Seluruh file berada di dalam direktori/package `studio`:

| Nama File | Deskripsi / Peran |
| :--- | :--- |
| `RuangStudio.java` | Berisi kelas induk `RuangStudio` serta 3 kelas turunannya (`StudioLatihan`, `StudioBandPro`, dan `StudioRekamanLive`) yang menyimpan data tipe ruangan, harga per jam, dan daftar fasilitas. |
| `Pelanggan.java` | Merepresentasikan entitas penyewa studio dengan atribut `nama` beserta metode *getter* dan *setter*-nya. |
| `TransaksiSewa.java` | Mengelola logika bisnis transaksi, mulai dari penyimpanan lama sewa, kalkulasi harga awal, pengecekan syarat diskon 20%, hingga total akhir. |
| `MainStudio.java` | Kelas utama (*entry point*) yang berisi metode `main` untuk menjalankan alur interaksi input/output dan menampilkan struk pembayaran. |

---

## 7. Cara Menjalankan
Pastikan **Java Development Kit (JDK)** sudah terinstal di komputer Anda. Karena seluruh file menggunakan deklarasi `package studio;`, pastikan keempat file `.java` berada di dalam folder bernama `studio`.

1. Buka terminal atau Command Prompt (CMD) pada direktori induk (satu tingkat di atas folder `studio`).
2. Kompilasi seluruh file Java dengan perintah:
   ```bash
   javac studio/*.java
   ```
3. Jalankan program utama dengan perintah:
   ```bash
   java studio.MainStudio
   ```
4. Ikuti instruksi yang muncul di layar terminal untuk memasukkan nama pelanggan, memilih studio, dan mengisi lama waktu sewa.

---

## 8. Kesimpulan
Proyek **Sistem Penyewaan Ruang Studio Musik** ini memberikan gambaran nyata bagaimana struktur pemrograman dasar (input/output, variabel, operator, percabangan) dipadukan dengan arsitektur *Object-Oriented Programming* (OOP) di Java. Dengan memisahkan tanggung jawab ke dalam kelas-kelas yang spesifik (`Pelanggan`, `RuangStudio`, `TransaksiSewa`, dan `MainStudio`), kode menjadi lebih terstruktur, mudah dibaca, dan mudah dikembangkan di masa mendatang (misalnya untuk penambahan jenis ruangan baru atau skema promo lainnya).