# Latihan Exception Handling di Java

Dokumentasi lengkap kumpulan soal latihan beserta jawaban dan pembahasannya mengenai penanganan eksepsi (*Exception Handling*) di bahasa pemrograman Java.

---

## Soal 1 — Tebak Output (`try`, `catch`, `finally`)

### Pertanyaan
Perhatikan potongan kode berikut. Tuliskan output lengkap yang akan muncul di console saat program dijalankan, lalu jelaskan singkat apakah baris `"B"` ikut tercetak atau tidak beserta alasannya.

```java
public class Soal1 {
    public static void main(String[] args) {
        int[] angka = {10, 20, 30};
        try {
            System.out.println("A");
            System.out.println(angka[3]);
            System.out.println("B");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("C");
        } finally {
            System.out.println("D");
        }
        System.out.println("E");
    }
}
```

### Jawaban & Pembahasan

#### Output Console
```text
A
C
D
E
```

#### Penjelasan
Baris `"B"` **tidak** ikut tercetak. Array `angka` hanya memiliki panjang 3 dengan indeks valid `0`, `1`, dan `2`. Ketika program mengeksekusi `angka[3]`, Java langsung melempar `ArrayIndexOutOfBoundsException` dan menghentikan sisa eksekusi di dalam blok `try`. Alur program langsung melompat ke blok `catch` (mencetak `"C"`), dilanjutkan ke blok `finally` yang selalu dieksekusi (mencetak `"D"`), dan terakhir menjalankan kode setelah blok `try-catch-finally` (mencetak `"E"`).

---

## Soal 2 — Identifikasi Jenis Exception

### Pertanyaan
Sebutkan nama class Exception di Java yang akan muncul pada masing-masing potongan kode berikut:

1. `int hasil = 15 / 0;`
2. `String nama = null; System.out.println(nama.length());`
3. `int nilai = Integer.parseInt("sepuluh");`
4. `int[] data = {1, 2}; System.out.println(data[5]);`

### Jawaban & Pembahasan

1. **`ArithmeticException`**
   * **Alasan:** Pembagian bilangan bulat dengan nol (`0`) tidak terdefinisi secara matematis pada operasi aritmetika integer di Java.
2. **`NullPointerException`**
   * **Alasan:** Program mencoba memanggil method `.length()` pada variabel referensi `nama` yang bernilai `null` (tidak menunjuk ke objek mana pun di memori).
3. **`NumberFormatException`**
   * **Alasan:** String `"sepuluh"` bukan format angka yang valid sehingga method `Integer.parseInt()` gagal mengonversinya menjadi tipe data `int`.
4. **`ArrayIndexOutOfBoundsException`**
   * **Alasan:** Array `data` hanya memiliki 2 elemen (indeks `0` dan `1`), sehingga akses ke indeks `5` berada di luar batas kapasitas array.

---

## Soal 3 — Cari dan Perbaiki Bug (Debugging)

### Pertanyaan
Kode di bawah ini bermaksud meminta input umur berupa angka secara berulang sampai valid. Namun terdapat 2 kesalahan pada kode tersebut. Temukan keduanya, jelaskan penyebabnya, lalu tulis versi perbaikannya.

```java
Scanner sc = new Scanner(System.in);
while (true) {
    try {
        System.out.print("Masukkan umur: ");
        int umur = sc.nextInt();
        System.out.println("Umur: " + umur);
        break;
    } catch (Exception e) {
        System.out.println("Terjadi error lain.");
    } catch (InputMismatchException e) {
        System.out.println("Harus berupa angka!");
    }
}
```

### Jawaban & Pembahasan

#### 2 Kesalahan pada Kode Awal
1. **Urutan blok `catch` terbalik (`Exception` sebelum `InputMismatchException`):**
   `Exception` adalah *superclass* dari `InputMismatchException`. Karena `catch (Exception e)` diletakkan lebih dulu, semua jenis exception akan tertangkap di blok pertama dan blok `catch (InputMismatchException e)` menjadi *unreachable code* (menyebabkan error saat kompilasi). Blok `catch` harus diurutkan dari yang paling spesifik ke yang paling umum.
2. **Buffer input `Scanner` tidak dibersihkan saat terjadi `InputMismatchException`:**
   Saat pengguna memasukkan teks (misalnya `"abc"`), `sc.nextInt()` gagal membaca input tersebut, tetapi token `"abc"` tetap tertinggal di dalam buffer `Scanner`. Pada iterasi `while (true)` berikutnya, `sc.nextInt()` akan mencoba membaca token yang sama terus-menerus sehingga memicu *infinite loop*. Solusinya adalah memanggil `sc.nextLine()` di dalam blok `catch` untuk membuang sisa input yang tidak valid.

#### Versi Perbaikan
```java
import java.util.InputMismatchException;
import java.util.Scanner;

public class Soal3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            try {
                System.out.print("Masukkan umur: ");
                int umur = sc.nextInt();
                System.out.println("Umur: " + umur);
                break;
            } catch (InputMismatchException e) {
                System.out.println("Harus berupa angka!");
                sc.nextLine(); // Membersihkan token tidak valid di buffer Scanner
            } catch (Exception e) {
                System.out.println("Terjadi error lain.");
                sc.nextLine();
            }
        }
        sc.close();
    }
}
```

---

## Soal 4 — Penggunaan `throw` dan `throws`

### Pertanyaan
Buatlah sebuah method `public static void tarikSaldo(int saldo, int jumlah) throws Exception` dengan ketentuan:

* Jika `jumlah <= 0`, lempar exception dengan pesan `"Jumlah penarikan harus lebih dari 0"`.
* Jika `jumlah > saldo`, lempar exception dengan pesan `"Saldo tidak mencukupi"`.
* Jika valid, tampilkan `"Penarikan berhasil. Sisa saldo: " + (saldo - jumlah)`.

Kemudian panggil method tersebut dari `main()` di dalam blok `try-catch` (uji dengan kasus gagal, misalnya `tarikSaldo(50000, 100000)`) dan tampilkan pesan error menggunakan `e.getMessage()`.

### Jawaban & Pembahasan

#### Kode Program
```java
public class Soal4 {
    public static void tarikSaldo(int saldo, int jumlah) throws Exception {
        if (jumlah <= 0) {
            throw new Exception("Jumlah penarikan harus lebih dari 0");
        }
        if (jumlah > saldo) {
            throw new Exception("Saldo tidak mencukupi");
        }
        System.out.println("Penarikan berhasil. Sisa saldo: " + (saldo - jumlah));
    }

    public static void main(String[] args) {
        try {
            tarikSaldo(50000, 100000);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
```

#### Penjelasan
* Keyword **`throws Exception`** pada deklarasi method menandakan bahwa method `tarikSaldo` berpotensi melempar *checked exception* sehingga pemanggilnya wajib menanganinya dengan `try-catch` (atau meneruskannya kembali).
* Keyword **`throw new Exception(...)`** digunakan untuk memicu eksepsi secara manual beserta pesan error spesifik sesuai kondisi validasi yang dilanggar.
* Pada `main()`, pemanggilan `tarikSaldo(50000, 100000)` gagal pada pengecekan kedua (`100000 > 50000`), langsung masuk ke blok `catch`, dan mencetak `Error: Saldo tidak mencukupi` melalui `e.getMessage()`.

---

## Soal 5 — Praktik Ngoding (Multi-catch + Loop + `finally`)

### Pertanyaan
Buat program Java sederhana yang meminta user memasukkan dua bilangan bulat `a` dan `b` melalui `Scanner`, lalu menampilkan hasil pembagian `a / b`. Ketentuan:

1. Tangani jika user memasukkan bukan angka (`InputMismatchException`).
2. Tangani jika `b` bernilai `0` (`ArithmeticException`).
3. Gunakan `while (true)` agar user diminta mengulang input sampai pembagian berhasil.
4. Gunakan blok `finally` untuk mencetak `"--- Proses pengecekan selesai ---"` pada setiap percobaan.

### Jawaban & Pembahasan

#### Kode Program
```java
import java.util.InputMismatchException;
import java.util.Scanner;

public class Soal5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan bilangan bulat a: ");
                int a = sc.nextInt();

                System.out.print("Masukkan bilangan bulat b: ");
                int b = sc.nextInt();

                int hasil = a / b;
                System.out.println("Hasil pembagian (" + a + " / " + b + ") = " + hasil);
                break; // Keluar dari loop jika pembagian berhasil
            } catch (InputMismatchException | ArithmeticException e) {
                if (e instanceof InputMismatchException) {
                    System.out.println("Input harus berupa bilangan bulat!");
                    sc.nextLine(); // Buang input yang salah agar tidak infinite loop
                } else {
                    System.out.println("Pembagi (b) tidak boleh 0!");
                }
            } finally {
                System.out.println("--- Proses pengecekan selesai ---");
            }
        }

        sc.close();
    }
}
```

#### Penjelasan
* **Multi-catch (`InputMismatchException | ArithmeticException e`):** Memungkinkan satu blok `catch` menangani beberapa tipe eksepsi berbeda secara ringkas. Di dalamnya, operator `instanceof` dipakai untuk membedakan tindakan penanganan (membersihkan buffer `Scanner` khusus saat terjadi `InputMismatchException`).
* **Perulangan `while (true)` & `break`:** Program terus mengulang permintaan input apabila terjadi eksepsi. Pernyataan `break` hanya tercapai jika `a / b` berhasil dijalankan tanpa error.
* **Blok `finally`:** Tetap dijalankan pada setiap akhir iterasi—baik saat percobaan gagal karena eksepsi maupun pada percobaan terakhir tepat sebelum perintah `break` keluar dari perulangan.