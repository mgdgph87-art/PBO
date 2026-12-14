import java.util.Scanner;

public class GantiBanMobil {

    // Function dengan parameter
    static void tampilData(String plat, String merk,
                           String pemilik, String layanan, double biaya) {
        System.out.println("\n=== DATA GANTI BAN MOBIL ===");
        System.out.println("Plat Nomor   : " + plat);
        System.out.println("Merk Mobil   : " + merk);
        System.out.println("Pemilik      : " + pemilik);
        System.out.println("Jenis Layanan: " + layanan);
        System.out.println("Total Biaya  : Rp" + biaya);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Variabel dan tipe data
        String plat, merk, pemilik, layanan;
        int pilihan;
        double biaya, total;

        System.out.println("=== LAYANAN GANTI BAN MOBIL ===");

        System.out.print("Plat Nomor: ");
        plat = input.nextLine();

        System.out.print("Merk Mobil: ");
        merk = input.nextLine();

        System.out.print("Nama Pemilik: ");
        pemilik = input.nextLine();

        System.out.println("\nPilihan Layanan Ban:");
        System.out.println("1. Ganti 1 Ban Baru - Rp450000");
        System.out.println("2. Ganti 4 Ban Baru (1 Set) - Rp1750000");
        System.out.print("Pilih Layanan: ");
        pilihan = input.nextInt();

        // Control statement
        switch (pilihan) {
            case 1:
                layanan = "Ganti 1 Ban Baru";
                biaya = 450000;
                break;

            case 2:
                layanan = "Ganti 4 Ban Baru (1 Set)";
                biaya = 1750000;
                break;

            default:
                layanan = "Tidak tersedia";
                biaya = 0;
        }

        // Expression
        total = biaya + 0;

        // Memanggil function dengan parameter
        tampilData(plat, merk, pemilik, layanan, total);

        input.close();
    }
}