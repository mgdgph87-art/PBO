package bengkel;

import java.util.Scanner;

public class AplikasiBengkel {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== SISTEM MANAJEMEN PELAYANAN SERVIS BENGKEL ===");

        System.out.print("Masukkan Nama Pelanggan: ");
        String nama = sc.nextLine();

        System.out.print("Masukkan Alamat: ");
        String alamat = sc.nextLine();

        System.out.print("Masukkan Nomor Polisi (contoh: B 1234 CD): ");
        String noPolisi = sc.nextLine();

        System.out.println("\nPilih Jenis Layanan Servis:");
        System.out.println("1. Ganti Oli Mesin");
        System.out.println("2. Tune Up & Pengecekan Mesin");
        System.out.println("3. Ganti & Balancing Ban");
        System.out.println("4. Perbaikan Sistem Rem");

        System.out.print("Pilihan: ");
        int pilih = sc.nextInt();

        switch (pilih) {

            case 1: {
                ServisGantiOli oli = new ServisGantiOli(nama, alamat, noPolisi);
                oli.tampilkanData();
                break;
            }

            case 2: {
                ServisTuneUp tuneUp = new ServisTuneUp(nama, alamat, noPolisi);
                tuneUp.tampilkanData();
                break;
            }

            case 3: {
                ServisGantiBan ban = new ServisGantiBan(nama, alamat, noPolisi);
                ban.tampilkanData();
                break;
            }

            case 4: {
                ServisRem rem = new ServisRem(nama, alamat, noPolisi);
                rem.tampilkanData();
                break;
            }

            default:
                System.out.println("Pilihan tidak tersedia!");
        }

        sc.close();
    }
}