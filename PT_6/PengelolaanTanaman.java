import java.util.Scanner;

public class PengelolaanTanaman {
    private Tanaman[] daftarTanaman = new Tanaman[100];
    private int jumlahTanaman = 0;

    public PengelolaanTanaman() {
        daftarTanaman[jumlahTanaman++] = new Tanaman("Monstera", 45000, 15);
        daftarTanaman[jumlahTanaman++] = new Tanaman("Lidah Mertua", 25000, 30);
        daftarTanaman[jumlahTanaman++] = new Tanaman("Aglonema", 60000, 20);
        daftarTanaman[jumlahTanaman++] = new Tanaman("Sirih Gading", 15000, 40);
    }

    public int getJumlahTanaman() {
        return jumlahTanaman;
    }

    public Tanaman getTanaman(int index) {
        return daftarTanaman[index];
    }

    public void tampilDaftarTanaman() {
        System.out.println("\n=== DAFTAR TANAMAN HIAS ===");

        if (jumlahTanaman == 0) {
            System.out.println("Belum ada data tanaman.");
        }
        for (int i = 0; i < jumlahTanaman; i++) {
            System.out.println(
                (i + 1) + ". " + daftarTanaman[i].getNama()
                + " - Rp " + daftarTanaman[i].getHarga()
                + " - Stok: " + daftarTanaman[i].getStok()
            );
        }
        System.out.println("===========================");
    }

    public void tambahTanaman(Scanner input) {
        if (jumlahTanaman >= daftarTanaman.length) {
            System.out.println("Data tanaman sudah penuh.");
            return;
        }

        System.out.print("Nama tanaman: ");
        String nama = input.nextLine();

        System.out.print("Harga tanaman: ");
        int harga = input.nextInt();

        System.out.print("Stok tanaman: ");
        int stok = input.nextInt();
        input.nextLine();

        if (nama.isEmpty() || harga <= 0 || stok < 0) {
            System.out.println("Data tanaman tidak valid.");
        } else {
            daftarTanaman[jumlahTanaman] = new Tanaman(nama, harga, stok);
            jumlahTanaman++;

            System.out.println("Data tanaman berhasil ditambahkan.");
        }
    }

    public void hapusTanaman(Scanner input) {
        tampilDaftarTanaman();

        if (jumlahTanaman == 0) {
            return;
        }
        System.out.print("Nomor tanaman yang dihapus: ");
        int nomor = input.nextInt();
        input.nextLine();

        if (nomor < 1 || nomor > jumlahTanaman) {
            System.out.println("Nomor tanaman tidak valid.");
        } else {
            for (int i = nomor - 1; i < jumlahTanaman - 1; i++) {
                daftarTanaman[i] = daftarTanaman[i + 1];
            }

            jumlahTanaman--;
            daftarTanaman[jumlahTanaman] = null;

            System.out.println("Data tanaman berhasil dihapus.");
        }
    }

    public void editStok(Scanner input) {
        tampilDaftarTanaman();

        if (jumlahTanaman == 0) {
            return;
        }

        System.out.print("Nomor tanaman yang ingin diedit: ");
        int nomor = input.nextInt();

        if (nomor < 1 || nomor > jumlahTanaman) {
            System.out.println("Nomor tanaman tidak valid.");
        } else {
            System.out.print("Masukkan stok baru: ");
            int stokBaru = input.nextInt();

            if (stokBaru < 0) {
                System.out.println("Stok tidak boleh negatif.");
            } else {
                daftarTanaman[nomor - 1].setStok(stokBaru);
                System.out.println("Stok berhasil diperbarui.");
            }
        }

        input.nextLine();
    }
}