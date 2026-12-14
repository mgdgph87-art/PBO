# Praktikum Pemrograman Java: Struktur Kontrol Percabangan (Selection)

## 1. Tema / Penjelasan Singkat
Kumpulan kode program ini membahas mengenai **Struktur Kontrol Percabangan (Decision Making / Selection)** dalam bahasa pemrograman Java. Program-program ini mendemonstrasikan bagaimana komputer mengambil keputusan dan mengeksekusi blok kode tertentu berdasarkan kondisi logika yang diberikan oleh pengguna melalui input keyboard.

---

## 2. Tujuan Pembelajaran
Setelah mempelajari dan mempraktikkan kode pada pertemuan ini, diharapkan mampu:
1. Memahami konsep dasar pengambilan keputusan (*conditional statements*) dalam Java.
2. Menerapkan struktur percabangan `if-else` dan `if-else if-else` untuk menangani berbagai kondisi rentang nilai dan perbandingan.
3. Menggunakan operator aritmatika (seperti modulus `%`), operator relasional (`<`, `>`, `>=`, `==`), dan operator logika (`||`).
4. Menerapkan struktur percabangan `switch` (khususnya sintaks *Enhanced Switch* dengan tanda panah `->`) untuk pencocokan nilai tetap yang lebih ringkas.
5. Mengelola input pengguna menggunakan kelas `Scanner` dan menutupnya dengan benar.

---

## 3. Ringkasan Materi
Dalam pemrograman, tidak semua baris kode dijalankan secara berurutan dari atas ke bawah. **Percabangan** memungkinkan program untuk memilih jalur eksekusi yang berbeda berdasarkan evaluasi kondisi bernilai boolean (`true` atau `false`):
* **`if-else`**: Digunakan ketika hanya ada dua kemungkinan kondisi (benar atau salah).
* **`if-else if-else`**: Digunakan ketika terdapat lebih dari dua kondisi berjenjang yang harus diperiksa secara berurutan (misalnya: konversi rentang nilai angka ke huruf).
* **`switch` (Rule Switch)**: Alternatif yang lebih bersih dan mudah dibaca dibandingkan `if-else if` yang panjang, sangat cocok digunakan ketika membandingkan satu variabel dengan banyak nilai konstan yang pasti (seperti nomor bulan 1 sampai 12).

---

## 4. Komponen Utama yang Diterapkan

### Membaca Input
Menggunakan pustaka `java.util.Scanner` untuk menangkap masukan pengguna dari konsol:
* `Scanner in = new Scanner(System.in);` digunakan untuk membuat objek pembaca input.
* `in.nextInt()` digunakan untuk membaca bilangan bulat (pada file `NilaiPadaHuruf`, `CekKelipatanLima`, dan `NamaBulanKalender`).
* `in.nextDouble()` digunakan untuk membaca bilangan desimal/pecahan (pada file `BilanganTerkecil`).

### Variabel dan Operator
* **Variabel & Tipe Data:** Menggunakan `int` untuk bilangan bulat (`skor`, `angka`, `bulan`), `double` untuk bilangan desimal (`a`, `b`), dan `String` untuk teks (`huruf`).
* **Operator Aritmatika:** Menggunakan operator modulus (`%`) pada `angka % 5` untuk mendapatkan sisa hasil bagi.
* **Operator Relasional (Perbandingan):** Menggunakan `<`, `>`, `>=`, dan `==` untuk membandingkan dua nilai.
* **Operator Logika:** Menggunakan operator *OR* (`||`) pada kondisi `skor < 0 || skor > 100` untuk memvalidasi batas input.

### Menampilkan Output
Menggunakan `System.out.print()` untuk menampilkan teks *prompt* agar kursor tetap berada di baris yang sama saat pengguna mengetik input, serta `System.out.println()` untuk mencetak hasil akhir beserta baris baru (*newline*) dengan menggabungkan teks dan variabel menggunakan tanda `+` (*string concatenation*).

### Menutup Scanner
Setiap program diakhiri dengan perintah `in.close();`. Langkah ini sangat penting sebagai praktik terbaik (*best practice*) untuk membebaskan memori dan mencegah kebocoran sumber daya (*resource leak*) setelah proses pembacaan input selesai dilakukan.

---

## 5. Konsep Kunci & Catatan
* **Validasi Input:** Pada `NilaiPadaHuruf.java`, pengecekan nilai tidak valid (`skor < 0 || skor > 100`) diletakkan paling atas agar program langsung menolak angka di luar rentang sebelum mengecek kriteria nilai huruf.
* **Urutan Kondisi Berjenjang:** Pada pengecekan `if-else if`, urutan kondisi sangat berpengaruh. Pengecekan nilai terbesar (`>= 85`) harus didahulukan sebelum nilai yang lebih kecil (`>= 70`, dst.) agar logika tidak tumpang tindih.
* **Enhanced Switch (`->`):** Pada `NamaBulanKalender.java`, penggunaan tanda panah (`case 1 -> ...`) merupakan fitur modern Java (mulai Java 14+) yang otomatis mencegah *fall-through*, sehingga tidak perlu lagi menulis kata kunci `break;` di setiap akhir `case`.

---

## 6. File di Pertemuan Ini
Berikut adalah daftar file Java beserta fungsi masing-masing:

1. **`NilaiPadaHuruf.java`**
   Mengonversi input skor numerik (0–100) menjadi predikat nilai huruf (`A`, `B`, `C`, `D`, `E`) menggunakan `if-else if-else`, dilengkapi validasi jika skor di luar batas.
2. **`CekKelipatanLima.java`**
   Memeriksa apakah suatu bilangan bulat habis dibagi 5 menggunakan operator modulus (`%`) dan percabangan `if-else`, sekaligus menampilkan sisa baginya jika bukan kelipatan 5.
3. **`BilanganTerkecil.java`**
   Membandingkan dua bilangan desimal (`double`) untuk menentukan mana yang lebih kecil atau apakah keduanya bernilai sama besar.
4. **`NamaBulanKalender.java`**
   Menerjemahkan input angka bulan (1–12) menjadi nama bulan dalam bahasa Indonesia menggunakan struktur *Enhanced Switch* (`switch` dengan `->`).

---

## 7. Cara Menjalankan
Pastikan **Java Development Kit (JDK)** (minimal versi 14 atau lebih baru agar mendukung fitur *Enhanced Switch*) sudah terpasang di komputer Anda.

1. Buka terminal atau *Command Prompt* (CMD), lalu arahkan ke direktori tempat file `.java` disimpan.
2. Kompilasi file Java yang ingin dijalankan menggunakan perintah `javac`. Contoh:
   ```bash
   javac NilaiPadaHuruf.java
   ```
   *(Lakukan hal yang sama untuk file lainnya seperti `CekKelipatanLima.java`, `BilanganTerkecil.java`, dan `NamaBulanKalender.java`)*
3. Jalankan program hasil kompilasi menggunakan perintah `java` (tanpa ekstensi `.java`). Contoh:
   ```bash
   java NilaiPadaHuruf
   ```
4. Masukkan angka sesuai permintaan yang muncul di layar konsol dan tekan **Enter**.

---

## 8. Kesimpulan
Keempat program ini memberikan gambaran menyeluruh tentang penerapan logika percabangan di Java. Pemilihan antara `if-else`, `if-else if`, dan `switch` bergantung pada kebutuhan kasus: gunakan `if-else` untuk kondisi rentang nilai, operator logika, atau perbandingan dua variabel, serta gunakan `switch` untuk pencocokan nilai tunggal yang spesifik agar kode tetap rapi, efisien, dan mudah dipelihara.