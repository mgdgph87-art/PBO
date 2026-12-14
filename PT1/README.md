# Praktikum Pemrograman Dasar Java: Perhitungan Luas Persegi Panjang

## 1. Tema & Penjelasan Singkat

Repositori/folder ini berisi program sederhana dalam bahasa pemrograman **Java** yang berfokus pada **implementasi operasi aritmatika dasar serta interaksi Input dan Output (I/O)** melalui terminal/konsol. Program ini dirancang untuk menghitung luas bangun datar persegi panjang berdasarkan nilai panjang dan lebar yang dimasukkan secara dinamis oleh pengguna.

## 2. Tujuan Pembelajaran

Setelah mempelajari dan mempraktikkan kode pada pertemuan ini, pembelajar diharapkan mampu:

1. Memahami kerangka dasar penulisan program Java (`class` dan method `main`).
2. Menggunakan pustaka `Scanner` untuk membaca input angka desimal (`double`) dari pengguna.
3. Mendeklarasikan variabel dan menerapkan operator aritmatika perkalian (`*`).
4. Menampilkan teks beserta hasil perhitungan ke layar konsol dengan rapi.
5. Menerapkan praktik pemrograman yang baik dengan menutup aliran input (`Scanner`).

## 3. Ringkasan Materi

Materi pada pertemuan ini membahas alur dasar pemrograman komputer yang dikenal dengan siklus **Input - Process - Output (IPO)**:
* **Input:** Program menerima dua masukan angka dari pengguna melalui *keyboard*.
* **Process:** Program mengalikan kedua angka tersebut menggunakan rumus luas persegi panjang ($\text{Luas} = \text{panjang} \times \text{lebar}$).
* **Output:** Program menampilkan hasil akhir perhitungan ke layar konsol.

## 4. Komponen Utama yang Diterapkan

### A. Membaca Input
Menggunakan kelas `Scanner` dari paket `java.util` untuk menangkap masukan dari pengguna:
* `import java.util.Scanner;` mengimpor pustaka `Scanner` ke dalam program.
* `Scanner input = new Scanner(System.in);` membuat objek `input` untuk membaca masukan dari sistem (*keyboard*).
* `input.nextDouble()` membaca nilai bertipe bilangan desimal yang diketikkan pengguna dan menyimpannya ke dalam variabel `panjang` dan `lebar`.

### B. Variabel dan Operator
* **Variabel:** Menggunakan tipe data primitif `double` untuk variabel `panjang`, `lebar`, dan `luas` agar program mampu menampung dan menghitung angka pecahan/desimal dengan akurat.
* **Operator:** Menggunakan operator penugasan (`=`) untuk menyimpan nilai ke variabel, serta operator aritmatika perkalian (`*`) pada baris `double luas = panjang * lebar;`.

### C. Menampilkan Output
Menggunakan perintah standar output Java untuk berkomunikasi dengan pengguna:
* `System.out.print(...)`: Menampilkan teks perintah masukan (`"Masukkan panjang : "` dan `"Masukkan lebar = "`) tanpa berpindah ke baris baru, sehingga kursor input berada tepat di sebelah teks.
* `System.out.println(...)`: Menampilkan teks hasil akhir (`"Hasil luas : "`) yang digabungkan dengan nilai variabel `luas` menggunakan operator penggabungan *string* (`+`), lalu berpindah ke baris baru.

### D. Menutup Scanner
* `input.close();` dipanggil pada baris terakhir program untuk menutup objek `Scanner` dan membebaskan sumber daya (*resource*) memori yang digunakan selama proses pembacaan input berlangsung.

## 5. Konsep Kunci & Catatan

* **Penamaan Class & File:** Dalam Java, nama `public class` harus sama persis dengan nama filenya. Karena kelas dideklarasikan sebagai `public class luas_persegi`, maka file wajib disimpan dengan nama `luas_persegi.java`.
* **Konvensi Penamaan (Catatan Tambahan):** Meskipun penggunaan *snake_case* (`luas_persegi`) valid dan dapat dijalankan, standar konvensi penamaan kelas di Java umumnya menggunakan *PascalCase* (contoh: `LuasPersegi`).
* **Fleksibilitas Tipe Data `double`:** Penggunaan `double` memungkinkan pengguna memasukkan bilangan bulat (misal: `10`) maupun bilangan desimal (misal: `10.5`) tanpa menyebabkan *error*.

## 6. File di Pertemuan Ini

Berikut adalah rincian file kode sumber (*source code*) yang digunakan pada pertemuan ini:

| Nama File | Deskripsi Program | Tipe Data Input | Rumus yang Diterapkan |
| :--- | :--- | :--- | :--- |
| `luas_persegi.java` | Menghitung luas persegi panjang berdasarkan input panjang dan lebar dari pengguna. | `double` | $\text{luas} = \text{panjang} \times \text{lebar}$ |

## 7. Cara Menjalankan

Pastikan **JDK (Java Development Kit)** sudah terinstal di perangkat Anda. Jalankan perintah berikut melalui Terminal atau Command Prompt (CMD):

1. **Buka terminal** dan arahkan ke folder tempat file `luas_persegi.java` berada:
   ```bash
   cd path/ke/folder/project
   ```

2. **Kompilasi (Compile)** file kode sumber menjadi *bytecode* (`.class`):
   ```bash
   javac luas_persegi.java
   ```

3. **Jalankan (Run)** program yang telah dikompilasi:
   ```bash
   java luas_persegi
   ```

4. Masukkan nilai **panjang** dan **lebar** saat diminta oleh program, lalu tekan **Enter** untuk melihat hasilnya.

## 8. Kesimpulan

Program `luas_persegi.java` memberikan gambaran praktis mengenai cara membangun aplikasi konsol interaktif sederhana di Java. Dengan memanfaatkan `Scanner`, variabel bertipe `double`, dan operator aritmatika dasar, program dapat memproses data dinamis dari pengguna secara efektif serta menutup sumber daya dengan aman setelah selesai digunakan.