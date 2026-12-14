package studio;

import java.util.Scanner;

public class MainStudio {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Pelanggan pelanggan = new Pelanggan();
        TransaksiSewa transaksi = new TransaksiSewa();

        RuangStudio studio;

        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        System.out.println("Sistem Penyewaan Ruang Studio Musik");
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        System.out.print("Masukkan Nama Pelanggan: ");
        pelanggan.setNama(input.nextLine());

        System.out.println("\nTipe Ruang Studio Musik: ");
        System.out.println("1. Reguler (Rp 45.000/jam)");
        System.out.println("2. VIP Acoustic (Rp 80.000/jam)");
        System.out.println("3. VVIP Live Room (Rp 110.000/jam)");
        System.out.print("Masukkan Pilihan (1/2/3): ");
        int pilihanStudio = input.nextInt();

        if (pilihanStudio == 3) {
            studio = new StudioRekamanLive();
        } else if (pilihanStudio == 2) {
            studio = new StudioBandPro();
        } else {
            studio = new StudioLatihan();
        }

        System.out.print("Lama Sewa (jam): ");
        transaksi.setLamaSewa(input.nextInt());

        transaksi.hitungBiaya(studio.getHargaPerJam());

        System.out.println("\n~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        System.out.println("    Struk Penyewaan Ruang Studio Musik      ");
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        System.out.println("Nama Pelanggan\t\t: " + pelanggan.getNama());
        System.out.println("Tipe Studio\t\t: " + studio.getTipeRuangan());
        System.out.println("Fasilitas\t\t: " + studio.getFasilitas());
        System.out.println("Lama Sewa\t\t: " + transaksi.getLamaSewa() + " jam");

        if (transaksi.getDiskon() > 0) {
            System.out.println("SELAMAT ANDA MENDAPATKAN DISKON 20%!");
            System.out.println("Diskon anda sebesar\t: " + transaksi.getDiskon());
            System.out.println("Harga Awal\t\t: " + transaksi.getHargaAwal());
        }

        System.out.println("Total Bayar\t\t: " + transaksi.getTotalHarga());
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");

        input.close();
    }
}