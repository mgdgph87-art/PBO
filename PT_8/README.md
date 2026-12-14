# Sistem Manajemen Pelayanan Servis Bengkel (Java OOP)

## 1. Tema / Penjelasan Singkat
Repositori ini berisi implementasi program berbasis konsol (CLI) dalam bahasa pemrograman Java yang mensimulasikan **Sistem Manajemen Pelayanan Servis Bengkel**. Program ini memungkinkan pengguna (admin/pelanggan) untuk menginputkan data diri pelanggan, nomor polisi kendaraan, serta memilih jenis layanan servis yang diinginkan (Ganti Oli, Tune Up, Ganti Ban, atau Perbaikan Rem).

Secara teknis, kode ini merupakan studi kasus penerapan konsep **Pemrograman Berorientasi Objek (OOP)**—khususnya *Encapsulation* (Enkapsulasi), *Inheritance* (Pewarisan), dan *Polymorphism* (Polimorfisme)—yang dipadukan dengan dasar-dasar input/output serta struktur kontrol di Java.

---

## 2. Tujuan Pembelajaran
Setelah mempelajari dan mempraktikkan kode pada pertemuan ini, mahasiswa/pembelajar diharapkan mampu:
1. Memahami dan menerapkan konsep dasar **Input/Output (I/O)** di Java menggunakan kelas `Scanner`.
2. Menggunakan tipe data, variabel, operator penugasan, dan struktur percabangan (`switch-case` serta `if-else`) untuk alur logika program.
3. Menerapkan prinsip **Encapsulation** menggunakan *access modifier* (`private`, `public`) serta metode *Getter* dan *Setter* yang dilengkapi validasi data (termasuk penggunaan *Regular Expression* / Regex).
4. Mengimplementasikan konsep **Inheritance** (`extends` dan `super`) untuk membuat kelas turunan dari kelas induk.
5. Menerapkan **Polymorphism** melalui teknik *Method Overriding* (`@Override`) untuk menyesuaikan perilaku metode pada masing-masing kelas turunan.

---

## 3. Ringkasan Materi
Program ini menggabungkan dua fondasi utama dalam pemrograman Java:
* **Dasar Pemrograman Java:** Mengelola interaksi pengguna melalui terminal dengan menerima masukan teks dan angka, menyimpannya ke dalam variabel sementara, serta memproses pilihan menu menggunakan blok `switch-case`.
* **Pemrograman Berorientasi Objek (OOP):** 
  * **Kelas Induk (`SistemServis`):** Menyimpan atribut umum setiap transaksi servis (`namaPelanggan`, `alamat`, `noPolisi`, `jenisLayanan`, `statusServis`) dan melakukan validasi format nomor polisi kendaraan di Indonesia.
  * **Kelas Turunan (*Subclasses*):** Empat kelas spesifik (`ServisGantiOli`, `ServisTuneUp`, `ServisGantiBan`, dan `ServisRem`) mewarisi sifat dari `SistemServis` dan secara otomatis menetapkan jenis layanan sesuai kelasnya masing-masing.

---

## 4. Komponen Utama yang Diterapkan

### A. Membaca Input
Program menggunakan kelas bawaan Java `java.util.Scanner` untuk menangkap masukan dari pengguna melalui keyboard (`System.in`):
* `sc.nextLine()` digunakan untuk membaca input berupa teks/kalimat penuh (Nama Pelanggan, Alamat, dan Nomor Polisi).
* `sc.nextInt()` digunakan untuk membaca input berupa bilangan bulat (pilihan menu layanan 1–4).

### B. Variabel dan Operator
* **Variabel Lokal:** Di dalam `AplikasiBengkel.java`, variabel seperti `nama`, `alamat`, `noPolisi` (bertipe `String`), dan `pilih` (bertipe `int`) digunakan untuk menampung input sementara sebelum dikirim ke konstruktor objek.
* **Atribut Kelas (*Instance Variables*):** Di dalam `SistemServis.java`, variabel dideklarasikan dengan akses `private` untuk melindungi data.
* **Operator:** 
  * Operator penugasan (`=`) untuk mengisi nilai variabel/atribut.
  * Operator logika negasi (`!`) pada pengecekan `!namaPelanggan.isEmpty()` untuk memastikan input tidak kosong.
  * Operator penggabungan string (`+`) untuk merangkai teks saat mencetak informasi ke layar.

### C. Menampilkan Output
* `System.out.print(...)` digunakan untuk menampilkan teks *prompt* input agar kursor tetap berada di baris yang sama.
* `System.out.println(...)` digunakan untuk menampilkan header menu, pesan validasi error, serta rincian struk/data pengajuan servis melalui pemanggilan metode `tampilkanData()`.

### D. Menutup Scanner
* Pada akhir blok `main` di file `AplikasiBengkel.java`, dipanggil perintah `sc.close();`. Langkah ini merupakan praktik terbaik (*best practice*) untuk membebaskan sumber daya memori (*resource leak prevention*) yang dialokasikan untuk aliran input `System.in` setelah program selesai digunakan.

---

## 5. Konsep Kunci & Catatan
* **Validasi dengan Regex (*Regular Expression*):** Pada metode `setNoPolisi()`, input dibersihkan dari spasi berlebih (`trim()`) dan diubah menjadi huruf kapital (`toUpperCase()`), lalu dicocokkan dengan pola `[A-Z]{1,2}\s?[0-9]{1,4}\s?[A-Z]{1,3}`. Pola ini memvalidasi format plat nomor kendaraan standar (contoh valid: `B 1234 ABC` atau `D 12 XY`).
* **Catatan Perilaku Program (Bug Minor pada Validasi):** Jika pengguna memasukkan format nomor polisi yang salah, program akan menampilkan pesan peringatan *"Format Nomor Polisi tidak valid!"*, namun eksekusi tetap berlanjut dan nilai `noPolisi` akan tercetak sebagai `null` pada ringkasan akhir.
* **Penggunaan Keyword `super`:** Setiap kelas turunan memanggil `super(...)` pada konstruktornya untuk meneruskan data ke kelas induk `SistemServis`, serta `super.tampilkanData()` untuk mencetak data dasar sebelum menambahkan detail jenis layanan dan status servis.

---

## 6. File di Pertemuan Ini
Seluruh file berada dalam satu *package* bernama `bengkel`:

| Nama File | Peran / Deskripsi |
| :--- | :--- |
| `AplikasiBengkel.java` | **Main Class.** Berisi metode `main()` sebagai titik masuk program, menangani interaksi pengguna (`Scanner`), dan instansiasi objek berdasarkan pilihan menu. |
| `SistemServis.java` | **Parent Class (Superclass).** Berisi atribut dasar pelanggan & kendaraan, validasi *setter*, *getter*, serta metode dasar `tampilkanData()`. |
| `ServisGantiOli.java` | **Child Class.** Turunan dari `SistemServis` khusus untuk layanan *"Ganti Oli Mesin"*. |
| `ServisTuneUp.java` | **Child Class.** Turunan dari `SistemServis` khusus untuk layanan *"Tune Up & Pengecekan Mesin"*. |
| `ServisGantiBan.java` | **Child Class.** Turunan dari `SistemServis` khusus untuk layanan *"Ganti & Balancing Ban"*. |
| `ServisRem.java` | **Child Class.** Turunan dari `SistemServis` khusus untuk layanan *"Perbaikan Sistem Rem"*. |

---

## 7. Cara Menjalankan
Karena semua file menggunakan deklarasi `package bengkel;`, pastikan struktur folder sesuai dengan nama *package*-nya.

### Melalui Terminal / Command Prompt (CMD):
1. Pastikan seluruh file `.java` berada di dalam sebuah folder bernama `bengkel`.
2. Buka terminal dan arahkan ke direktori **di luar** folder `bengkel` (direktori *root* proyek).
3. Lakukan kompilasi semua file Java secara bersamaan:
   ```bash
   javac bengkel/*.java
   ```
4. Jalankan kelas utama (`AplikasiBengkel`):
   ```bash
   java bengkel.AplikasiBengkel
   ```

### Melalui IDE (NetBeans, IntelliJ IDEA, Eclipse, atau VS Code):
1. Buat proyek Java baru dan buat *package* bernama `bengkel`.
2. Masukkan keenam file `.java` ke dalam *package* tersebut.
3. Buka file `AplikasiBengkel.java`, lalu klik tombol **Run** (`Shift + F6` di NetBeans / `Ctrl + F5` di VS Code).

---

## 8. Kesimpulan
Melalui kode program **Sistem Manajemen Pelayanan Servis Bengkel** ini, kita dapat melihat bagaimana alur program prosedural sederhana (membaca input pengguna, memproses pilihan dengan `switch-case`, dan menutup `Scanner`) dapat diintegrasikan secara rapi dengan arsitektur **Object-Oriented Programming (OOP)**. Pemisahan kelas induk (`SistemServis`) dan kelas-kelas turunannya membuat kode menjadi lebih modular, terstruktur, mudah dibaca, serta mudah dikembangkan di masa depan jika bengkel ingin menambahkan jenis layanan servis baru.