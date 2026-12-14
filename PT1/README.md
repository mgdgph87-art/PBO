# README -- Program Menghitung Luas Persegi Panjang

## 1. Tema / Penjelasan Singkat

Program ini membahas penggunaan dasar bahasa pemrograman Java untuk
menghitung luas persegi panjang. Program meminta pengguna memasukkan
nilai panjang dan lebar, kemudian mengalikan kedua nilai tersebut untuk
mendapatkan luas.

Rumus yang digunakan:

**Luas = panjang × lebar**

## 2. Tujuan Pembelajaran

Setelah mempelajari program ini, diharapkan dapat:

-   Memahami penggunaan `Scanner` untuk membaca input dari pengguna.
-   Mengenal deklarasi dan penggunaan variabel bertipe `double`.
-   Menggunakan operator perkalian dalam perhitungan.
-   Menampilkan hasil perhitungan menggunakan `System.out.println()`.
-   Memahami cara menutup objek `Scanner` setelah digunakan.

## 3. Ringkasan Materi

Program diawali dengan mengimpor `java.util.Scanner` agar dapat menerima
input melalui keyboard. Di dalam metode `main`, dibuat objek `Scanner`
bernama `input`.

Selanjutnya, program mendeklarasikan variabel `panjang` dan `lebar`
dengan tipe data `double`. Pengguna diminta memasukkan kedua nilai
tersebut. Nilai yang dimasukkan dibaca menggunakan `nextDouble()`.

Setelah input diterima, program menghitung luas dengan mengalikan
`panjang` dan `lebar`, lalu menyimpan hasilnya ke variabel `luas`. Hasil
perhitungan ditampilkan ke layar dan objek `Scanner` ditutup.

## 4. Komponen Utama yang Diterapkan

### a. Membaca Input

``` java
Scanner input = new Scanner(System.in);

System.out.print("Masukkan panjang : ");
panjang = input.nextDouble();

System.out.print("Masukkan lebar = ");
lebar = input.nextDouble();
```

`Scanner` digunakan untuk membaca masukan dari keyboard. Metode
`nextDouble()` mengambil input berupa angka desimal atau bilangan yang
dapat direpresentasikan sebagai `double`.

### b. Variabel dan Operator

``` java
double panjang;
double lebar;

double luas = panjang * lebar;
```

-   `panjang` dan `lebar` menyimpan ukuran persegi panjang.
-   `luas` menyimpan hasil perhitungan.
-   Tipe data `double` digunakan agar program dapat menerima nilai yang
    memiliki angka di belakang koma.
-   Operator `*` digunakan untuk mengalikan panjang dengan lebar.

### c. Menampilkan Output

``` java
System.out.println("Hasil luas : " + luas);
```

`System.out.println()` menampilkan teks dan nilai luas ke layar.
Operator `+` pada bagian ini digunakan untuk menggabungkan teks dengan
nilai variabel `luas`.

### d. Menutup Scanner

``` java
input.close();
```

Perintah `close()` digunakan untuk menutup objek `Scanner` setelah
proses input selesai.

## 5. Konsep Kunci & Catatan

-   **Input:** Data panjang dan lebar dimasukkan oleh pengguna.
-   **Variabel:** `panjang`, `lebar`, dan `luas` digunakan untuk
    menyimpan data.
-   **Tipe data:** `double` memungkinkan penyimpanan bilangan desimal.
-   **Operator aritmatika:** `*` melakukan operasi perkalian.
-   **Output:** `System.out.println()` menampilkan hasil perhitungan.
-   **Scanner:** `Scanner` membaca input dari `System.in` dan ditutup
    menggunakan `close()` setelah selesai.
-   **Catatan:** Walaupun nama file/class adalah `luas_persegi`, kode
    meminta input panjang dan lebar serta menghitung `panjang * lebar`.
    Jadi, perhitungan yang dilakukan adalah luas **persegi panjang**,
    bukan persegi.

## 6. File di Pertemuan Ini

  -----------------------------------------------------------------------
  Nama File                           Keterangan
  ----------------------------------- -----------------------------------
  `luas_persegi.java`                 Program Java untuk menerima input
                                      panjang dan lebar, menghitung luas
                                      persegi panjang, dan menampilkan
                                      hasilnya.

  -----------------------------------------------------------------------

## 7. Cara Menjalankan

Pastikan Java Development Kit (JDK) sudah terpasang. Buka terminal atau
Command Prompt pada folder tempat file berada, kemudian ikuti langkah
berikut:

1.  Kompilasi program:

    ``` bash
    javac luas_persegi.java
    ```

2.  Jalankan program:

    ``` bash
    java luas_persegi
    ```

3.  Masukkan nilai panjang saat diminta.

4.  Masukkan nilai lebar saat diminta.

5.  Program akan menampilkan hasil luas.

**Contoh penggunaan:**

``` text
Masukkan panjang : 10
Masukkan lebar = 5
Hasil luas : 50.0
```

## 8. Kesimpulan

Program `luas_persegi.java` menerapkan konsep dasar pemrograman Java,
yaitu membaca input menggunakan `Scanner`, menyimpan data dalam variabel
bertipe `double`, melakukan operasi perkalian, menampilkan output, dan
menutup `Scanner`. Melalui program sederhana ini, konsep input, proses,
dan output dapat dipahami melalui contoh perhitungan luas persegi
panjang.
