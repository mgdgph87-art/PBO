import java.util.Scanner;

class Penyewa {
    public String nama;
    public String noHP;

    public Penyewa(String nama, String noHP) {
        this.nama = nama;
        this.noHP = noHP;
    }
}

class Kamera {
    public int hargaSewa;
    public String jenis;
    public int stok;

    public Kamera(String jenis, int hargaSewa, int stok) {
        this.jenis = jenis;
        this.hargaSewa = hargaSewa;
        this.stok = stok;
    }

    public void kurangiStok() {
        if (stok > 0) stok--;
    }
}

public class PenyewaanKamera {
    static Scanner input = new Scanner(System.in);

    static int hitungDiskon(int durasi) {
        if (durasi > 5) return 10;
        else if (durasi > 3) return 5;
        return 0;
    }

    static long hitungTotal(int harga, int durasi) {
        int subtotal = harga * durasi;
        subtotal = subtotal - (subtotal * hitungDiskon(durasi) / 100);
        return subtotal + Math.round(subtotal * 0.10);
    }

    public static void main(String[] args) {
        System.out.print("Stok DSLR: ");
        int stokDslr = input.nextInt();
        System.out.print("Stok Mirrorless: ");
        int stokMirrorless = input.nextInt();
        input.nextLine();

        Kamera dslr = new Kamera("DSLR", 75000, stokDslr);
        Kamera mirrorless = new Kamera("Mirrorless", 110000, stokMirrorless);

        System.out.print("Nama Penyewa: ");
        String nama = input.nextLine();
        System.out.print("No. HP: ");
        String noHP = input.nextLine();
        Penyewa penyewa = new Penyewa(nama, noHP);

        System.out.println("1. DSLR 75000/hari (Stok: " + dslr.stok + ")");
        System.out.println("2. Mirrorless 110000/hari (Stok: " + mirrorless.stok + ")");
        System.out.print("Pilih Kamera: ");
        int pilihan = input.nextInt();

        Kamera kamera;
        switch (pilihan) {
            case 1 -> kamera = dslr;
            case 2 -> kamera = mirrorless;
            default -> {
                System.out.println("Pilihan Salah");
                input.close();
                return;
            }
        }

        System.out.print("Durasi (hari): ");
        int durasi = input.nextInt();
        if (durasi <= 0 || kamera.stok <= 0) {
            System.out.println("Durasi tidak valid atau stok habis");
            input.close();
            return;
        }

        long total = hitungTotal(kamera.hargaSewa, durasi);
        kamera.kurangiStok();

        System.out.println("\nNama: " + penyewa.nama);
        System.out.println("No. HP: " + penyewa.noHP);
        System.out.println("Kamera: " + kamera.jenis);
        System.out.println("Durasi: " + durasi + " hari");
        System.out.println("Total: Rp" + total);

        System.out.print("Uang bayar: ");
        int bayar = input.nextInt();

        if (bayar >= total)
            System.out.println("Lunas, kembalian Rp" + (bayar - total));
        else
            System.out.println("Belum Lunas, Kurang Rp" + (total - bayar));
        System.out.println("Sisa Stok: " + kamera.stok);
        input.close();
    }
}