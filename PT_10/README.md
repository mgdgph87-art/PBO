# Pemrograman Berorientasi Objek (PBO): Inheritance & Polymorphism pada Java

## 1. Tema / Penjelasan Singkat
Repositori ini membahas implementasi konsep dasar **Pemrograman Berorientasi Objek (OOP)** dalam bahasa pemrograman Java, khususnya mengenai **Pewarisan (*Inheritance*)**, **Polimorfisme (*Polymorphism*)**, dan **Enkapsulasi (*Encapsulation*)**. Studi kasus yang digunakan adalah pemodelan berbagai jenis kendaraan (`Mobil`, `Motor`, dan `Pesawat`) yang mewarisi sifat serta perilaku dasar dari satu kelas induk (`Kendaraan`).

---

## 2. Tujuan Pembelajaran
Setelah mempelajari dan menjalankan kode pada pertemuan ini, diharapkan mampu:
1. Memahami konsep pewarisan (*inheritance*) menggunakan kata kunci `extends` dan `super`.
2. Menerapkan teknik *Method Overriding* (`@Override`) untuk mengubah perilaku *method* dari kelas induk agar sesuai dengan karakteristik kelas anak.
3. Memahami konsep polimorfisme (*polymorphism*) dengan mendeklarasikan objek bertipe kelas induk (`Kendaraan`) yang mengacu pada instansiasi kelas anak (`Mobil`, `Motor`, `Pesawat`).
4. Menerapkan hak akses (*access modifier*) seperti `private`, `protected`, dan `public` dengan tepat.

---

## 3. Ringkasan Materi
Dalam paradigma OOP, kita dapat menghindari penulisan kode yang berulang (*DRY - Don't Repeat Yourself*) dengan cara membuat hierarki kelas:
* **Superclass (Kelas Induk):** `Kendaraan` bertindak sebagai kerangka umum yang menyimpan atribut `nama` serta perilaku umum seperti `melaju()`, `bunyiKlakson()`, dan `sumberEnergi()`.
* **Subclass (Kelas Anak):** `Mobil`, `Motor`, dan `Pesawat` mewarisi seluruh atribut dan *method* yang diizinkan dari `Kendaraan`, namun masing-masing memberikan implementasi spesifik (menimpa/*override* method) sesuai dengan jenis kendaraannya.
* **Polymorphism:** Pada kelas `Main`, objek dibuat menggunakan tipe referensi `Kendaraan`, namun perilaku yang dieksekusi saat program berjalan (*runtime*) mengikuti objek spesifik yang diinstansiasi (`new Mobil()`, `new Motor()`, `new Pesawat()`).

---

## 4. Komponen Utama yang Diterapkan

> **Catatan Konteks Kode:** Berdasarkan kode program yang dilampirkan, program menggunakan data statis (*hardcoded*) langsung di dalam kode dan tidak menggunakan pustaka input interaktif (`java.util.Scanner`). Berikut adalah penyesuaian penjelasan komponen berdasarkan kode aktual:

* **Membaca Input:**
  Program ini tidak menggunakan kelas `Scanner` untuk membaca input dari pengguna secara interaktif melalui terminal. Sebagai gantinya, nilai data awal (nama kendaraan seperti `"Avanza"`, `"Vario"`, dan `"Garuda"`) langsung dimasukkan melalui **parameter konstruktor** saat proses instansiasi objek di dalam `Main.java`.
* **Variabel dan Operator:**
  * **Variabel Atribut (Instance Variable):** `private String nama;` pada kelas `Kendaraan` untuk menyimpan nama kendaraan.
  * **Variabel Referensi Objek:** `kendaraan1`, `kendaraan2`, dan `kendaraan3` bertipe `Kendaraan` pada kelas `Main`.
  * **Operator Penugasan (`=`):** Digunakan untuk menginisialisasi nilai variabel dan referensi objek (contoh: `this.nama = nama;` dan `Kendaraan kendaraan1 = new Mobil("Avanza");`).
  * **Operator Penggabungan String (`+`):** Digunakan untuk menggabungkan teks dengan nilai kembalian *method* `getNama()` saat mencetak informasi ke konsol.
* **Menampilkan Output:**
  Program menggunakan perintah standar `System.out.println(...)` untuk mencetak informasi status setiap kendaraan (cara melaju, bunyi klakson, dan sumber energi) ke layar konsol.
* **Menutup Scanner:**
  Karena program tidak menginisialisasi maupun menggunakan objek `Scanner` untuk aliran input (*input stream*), maka pemanggilan *method* `scanner.close()` **tidak diperlukan** dan tidak diterapkan dalam kode ini.

---

## 5. Konsep Kunci & Catatan
* **`private` & Getter (`getNama()`):** Atribut `nama` pada kelas `Kendaraan` dibuat `private` untuk menjaga keamanan data (enkapsulasi). Kelas anak mengakses nilai tersebut melalui *method* `getNama()`.
* **`protected`:** *Method* pada kelas `Kendaraan` menggunakan modifier `protected` sehingga hanya dapat diakses oleh kelas itu sendiri, kelas dalam *package* yang sama (`package kendaraan;`), dan kelas turunannya.
* **`super(nama)`:** Digunakan di dalam konstruktor kelas anak (`Mobil`, `Motor`, `Pesawat`) untuk memanggil konstruktor milik kelas induk (`Kendaraan`).
* **`@Override`:** Anotasi yang menandakan bahwa *method* pada kelas anak sedang menimpa (*override*) *method* yang bernama sama pada kelas induk.

---

## 6. File di Pertemuan Ini
Seluruh file berada di dalam direktori/package `kendaraan`:

| Nama File | Peran / Keterangan |
| :--- | :--- |
| `Kendaraan.java` | **Superclass (Kelas Induk)** yang mendefinisikan atribut `nama` dan Kerangka *method* dasar kendaraan. |
| `Mobil.java` | **Subclass** dari `Kendaraan` yang mengimplementasikan perilaku spesifik untuk mobil. |
| `Motor.java` | **Subclass** dari `Kendaraan` yang mengimplementasikan perilaku spesifik untuk motor. |
| `Pesawat.java` | **Subclass** dari `Kendaraan` yang mengimplementasikan perilaku spesifik untuk pesawat. |
| `Main.java` | **Driver Class** yang berisi *method* `main` untuk membuat objek dan menjalankan demonstrasi polimorfisme. |

---

## 7. Cara Menjalankan
Pastikan **Java Development Kit (JDK)** sudah terinstal di komputer Anda. Karena seluruh file menggunakan deklarasi `package kendaraan;`, ikuti langkah berikut melalui terminal atau *Command Prompt*:

1. Pastikan struktur folder Anda sesuai dengan nama *package*, yaitu semua file `.java` berada di dalam folder bernama `kendaraan`:
   ```text
   root-folder/
   └── kendaraan/
       ├── Kendaraan.java
       ├── Mobil.java
       ├── Motor.java
       ├── Pesawat.java
       └── Main.java
   ```

2. Buka terminal pada direktori induk (`root-folder/`), lalu lakukan kompilasi seluruh file Java:
   ```bash
   javac kendaraan/*.java
   ```

3. Jalankan program utama dengan menyertakan nama *package*-nya:
   ```bash
   java kendaraan.Main
   ```

### Contoh Output Program:
```text
=== MOBIL ===
Avanza sedang melaju di jalan raya.
Avanza membunyikan klakson: Tin-tin!
Avanza menggunakan bahan bakar bensin.

=== MOTOR ===
Vario sedang melaju menyelinap di lalu lintas.
Vario membunyikan klakson: Piip-piip!
Vario menggunakan bahan bakar bensin.

=== PESAWAT ===
Garuda sedang lepas landas dan terbang di udara.
Garuda membunyikan sirine peringatan kokpit.
Garuda menggunakan bahan bakar avtur.
```

---

## 8. Kesimpulan
Melalui kode program pada pertemuan ini, dapat disimpulkan bahwa penerapan **Inheritance** dan **Polymorphism** membuat struktur kode menjadi lebih rapi, terorganisir, dan mudah dikembangkan (*scalable*). Jika di kemudian hari ingin menambahkan jenis kendaraan baru (misalnya `Kapal` atau `Kereta`), kita cukup membuat kelas baru yang mewarisi kelas `Kendaraan` tanpa perlu mengubah struktur kode yang sudah ada pada kelas lainnya.