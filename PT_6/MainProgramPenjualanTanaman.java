import java.util.Scanner;

public class MainProgramPenjualanTanaman {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        PengelolaanTanaman pengelolaan = new PengelolaanTanaman();
        TransaksiTanaman transaksi = new TransaksiTanaman();

        int pilihan;

        do {
            System.out.println("\n=== SISTEM PENJUALAN TANAMAN HIAS ===");
            System.out.println("1. Tampilkan Daftar Tanaman");
            System.out.println("2. Tambah Data Tanaman");
            System.out.println("3. Hapus Data Tanaman");
            System.out.println("4. Edit Stok Tanaman");
            System.out.println("5. Penjualan Tanaman");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");

            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1:
                    pengelolaan.tampilDaftarTanaman();
                    break;

                case 2:
                    pengelolaan.tambahTanaman(input);
                    break;

                case 3:
                    pengelolaan.hapusTanaman(input);
                    break;

                case 4:
                    pengelolaan.editStok(input);
                    break;

                case 5:
                    transaksi.penjualanTanaman(input, pengelolaan);
                    break;

                case 0:
                    System.out.println("Program selesai.");
                    break;

                default:
                    System.out.println("Pilihan tidak valid.");
            }

        } while (pilihan != 0);

        input.close();
    }
}