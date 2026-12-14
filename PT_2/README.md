# Praktikum Pemrograman Dasar Java: Perhitungan Luas Bangun Datar & Ruang

## 1. Tema & Penjelasan Singkat
Repositori/folder ini berisi kumpulan program dasar dalam bahasa pemrograman **Java** yang berfokus pada **implementasi operasi aritmatika dan interaksi pengguna (Input/Output)** melalui konsol/terminal. Program-program ini dirancang untuk menghitung luas dari beberapa bangun datar dan bangun ruang sederhana (Segitiga, Persegi Panjang, Trapesium, dan Kubus) berdasarkan nilai yang dimasukkan langsung oleh pengguna.

---

## 2. Tujuan Pembelajaran
Setelah mempelajari dan mempraktikkan kode pada pertemuan ini, mahasiswa/pembelajar diharapkan mampu:
1. Memahami struktur dasar program Java (`class` dan method `main`).
2. Menggunakan class `Scanner` untuk membaca berbagai tipe data input dari pengguna (`int` dan `double`).
3. Mendeklarasikan variabel dan menerapkan operator aritmatika untuk menyelesaikan rumus matematika.
4. Membuat dan memanggil fungsi/method statis (`static method`) sederhana dengan parameter dan nilai kembalian (*return value*).
5. Menampilkan hasil pemrosesan data ke layar konsol dengan rapi.

---

## 3. Ringkasan Materi
Pada materi ini, dipelajari bagaimana komputer menerima masukan (*input*), memprosesnya menggunakan logika matematika (*process*), dan menampilkan hasilnya (*output*). Selain menggunakan pendekatan sekuensial langsung di dalam fungsi utama (`main`), diperkenalkan pula konsep modularisasi sederhana dengan memisahkan rumus perhitungan ke dalam *method* tersendiri (seperti pada program Trapesium dan Kubus) serta penggunaan fungsi bawaan kelas `Math` untuk pembulatan angka.

---

## 4. Komponen Utama yang Diterapkan

### A. Membaca Input
Menggunakan pustaka `java.util.Scanner` untuk menangkap masukan dari *keyboard*:
* `Scanner input = new Scanner(System.in);` digunakan untuk menginisialisasi objek pembaca input.
* `input.nextDouble()` digunakan untuk membaca angka desimal (diterapkan pada `LuasSegitiga` dan `LuasPersegiPanjang`).
* `input.nextInt()` digunakan untuk membaca bilangan bulat (diterapkan pada `LuasTrapesium` dan `LuasKubus`).

### B. Variabel dan Operator
* **Variabel:** Menggunakan tipe data primitif `double` (untuk presisi desimal seperti `alas`, `tinggi`, `panjang`, `lebar`, `luas`) dan `int` (untuk bilangan bulat seperti `a`, `b`, `t`, `sisi`).
* **Operator Aritmatika:** Menggunakan operator perkalian (`*`) dan penjumlahan (`+`), serta tanda kurung `()` untuk mengatur prioritas operasi perhitungan rumus.

### C. Menampilkan Output
Menggunakan perintah standar Java untuk mencetak teks dan nilai variabel ke layar:
* `System.out.print(...)`: Menampilkan teks tanpa membuat baris baru (digunakan saat meminta input pengguna).
* `System.out.println(...)`: Menampilkan teks/hasil akhir dan otomatis berpindah ke baris baru. Menggabungkan teks (*String*) dan nilai variabel menggunakan operator `+`.

### D. Menutup Scanner
* `input.close();` dipanggil di akhir setiap program untuk menutup aliran (*stream*) input dan membebaskan memori/sumber daya (*resource*) yang digunakan oleh objek `Scanner`.

---

## 5. Konsep Kunci & Catatan
* **Penggunaan Method (`static`)**: Pada `LuasTrapesium.java` dan `LuasKubus.java`, rumus perhitungan dipisahkan ke dalam method `hitungluas()` dan `luaskubus()`. Ini adalah praktik yang baik (*best practice*) agar kode lebih rapi dan mudah dibaca.
* **Fungsi `Math.ceil()`**: Digunakan untuk membulatkan angka desimal ke atas ke bilangan bulat terdekat (contoh: `Math.ceil(luas)`).
* **⚠️ Catatan Koreksi Logika (Bug Minor) pada `LuasKubus.java`**:
  Pada baris kode `return 6*(sisi * 2);`, rumus yang tertulis adalah $6 \times (\text{sisi} \times 2)$. Secara matematis, rumus luas permukaan kubus yang benar adalah $6 \times s^2$ atau dalam kode Java ditulis `6 * (sisi * sisi)` (atau `6 * Math.pow(sisi, 2)`). Anda dapat memperbaikinya agar hasil perhitungan kubus menjadi akurat.

---

## 6. File di Pertemuan Ini
Berikut adalah daftar file kode sumber (*source code*) yang terdapat di dalam pertemuan ini:

| Nama File | Deskripsi Program | Tipe Data Input | Fitur Tambahan |
| :--- | :--- | :--- | :--- |
| `LuasSegitiga.java` | Menghitung luas bangun datar segitiga ($0.5 \times \text{alas} \times \text{tinggi}$). | `double` | Operasi aritmatika langsung di `main`. |
| `LuasPersegiPanjang.java` | Menghitung luas persegi panjang ($\text{panjang} \times \text{lebar}$). | `double` | Operasi aritmatika langsung di `main`. |
| `LuasTrapesium.java` | Menghitung luas trapesium ($0.5 \times (a + b) \times t$). | `int` | Menggunakan *custom method* `hitungluas()` dan `Math.ceil()`. |
| `LuasKubus.java` | Menghitung luas permukaan kubus. | `int` | Menggunakan *custom method* `luaskubus()` dan `Math.ceil()`. |

---

## 7. Cara Menjalankan
Pastikan **JDK (Java Development Kit)** sudah terinstal di komputer Anda. Ikuti langkah berikut melalui Terminal atau Command Prompt (CMD):

1. **Buka terminal** dan arahkan ke direktori tempat file `.java` disimpan:
   ```bash
   cd path/ke/folder/project
   ```

2. **Kompilasi (Compile)** file Java menjadi bytecode (`.class`). Contoh untuk `LuasSegitiga.java`:
   ```bash
   javac LuasSegitiga.java
   ```
   *(Ulangi perintah `javac NamaFile.java` untuk file lainnya).*

3. **Jalankan (Run)** program yang sudah dikompilasi:
   ```bash
   java LuasSegitiga
   ```

4. Masukkan angka yang diminta pada layar terminal dan tekan **Enter** untuk melihat hasilnya.

---

## 8. Kesimpulan
Melalui keempat program ini, konsep dasar pemrograman berbasis konsol di Java telah berhasil diterapkan dengan baik. Penggunaan `Scanner` memungkinkan program menjadi dinamis karena nilai tidak lagi di-*hardcode*, melainkan bergantung pada masukan pengguna. Selain itu, penerapan tipe data yang sesuai serta pemisahan logika ke dalam *method* memberikan fondasi yang kuat sebelum melangkah ke materi pemrograman berorientasi objek (OOP) yang lebih kompleks.