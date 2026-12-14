import java.util.Scanner;

public class TransaksiTanaman {

    public int hitungTotal(int harga, int jumlah) {
        return harga * jumlah;
    }

    public int hitungDiskon(int total) {
        if (total >= 200000) {
            return total * 10 / 100;
        } else if (total >= 100000) {
            return total * 5 / 100;
        } else {
            return 0;
        }
    }

    public void penjualanTanaman(
        Scanner input, PengelolaanTanaman pengelolaan
    ) {
        if (pengelolaan.getJumlahTanaman() == 0) {
            System.out.println("Belum ada data tanaman.");
            return;
        }

        System.out.print("Nama pembeli: ");
        String pembeli = input.nextLine();

        if (pembeli.isEmpty()) {
            System.out.println("Nama pembeli harus diisi.");
            return;
        }

        pengelolaan.tampilDaftarTanaman();

        System.out.print("Pilih nomor tanaman: ");
        int nomor = input.nextInt();

        if (nomor < 1 || nomor > pengelolaan.getJumlahTanaman()) {
            input.nextLine();
            System.out.println("Nomor tanaman tidak valid.");
            return;
        }

        Tanaman tanaman = pengelolaan.getTanaman(nomor - 1);

        System.out.print("Jumlah pembelian: ");
        int jumlah = input.nextInt();

        if (jumlah <= 0) {
            input.nextLine();
            System.out.println("Jumlah harus lebih dari 0.");
            return;
        }

        if (jumlah > tanaman.getStok()) {
            input.nextLine();
            System.out.println("Stok tanaman tidak mencukupi.");
            return;
        }

        int total = hitungTotal(tanaman.getHarga(), jumlah);
        int diskon = hitungDiskon(total);
        int bayar = total - diskon;

        System.out.println("Total harga : Rp " + total);
        System.out.println("Diskon      : Rp " + diskon);
        System.out.println("Total bayar : Rp " + bayar);

        System.out.print("Uang pembayaran: Rp ");
        int uang = input.nextInt();
        input.nextLine();

        if (uang < bayar) {
            System.out.println("Uang pembayaran tidak cukup.");
            System.out.println("Transaksi dibatalkan.");
            return;
        }

        tanaman.setStok(tanaman.getStok() - jumlah);

        cetakStruk(
            pembeli, tanaman, jumlah, total,
            diskon, bayar, uang
        );
    }

    public void cetakStruk(
        String pembeli, Tanaman tanaman, int jumlah,
        int total, int diskon, int bayar, int uang
    ) {
        System.out.println("\n=== STRUK PEMBELIAN ===");
        System.out.println("Nama Pembeli  : " + pembeli);
        System.out.println("Jenis Tanaman : " + tanaman.getNama());
        System.out.println("Harga Satuan  : Rp " + tanaman.getHarga());
        System.out.println("Jumlah        : " + jumlah);
        System.out.println("Total Harga   : Rp " + total);
        System.out.println("Diskon        : Rp " + diskon);
        System.out.println("Total Bayar   : Rp " + bayar);
        System.out.println("Uang Bayar    : Rp " + uang);
        System.out.println("Kembalian     : Rp " + (uang - bayar));
        System.out.println("Stok Tersisa  : " + tanaman.getStok());
        System.out.println("=======================");
    }
}