public class UrutanPeminjamanBuku {

    public static void main(String[] args) {
        System.out.println("1. Proses peminjaman buku dimulai");
        prosesPeminjaman();
        System.out.println("4. Proses peminjaman buku selesai");
    }

    static void prosesPeminjaman() {
        System.out.println("2. Buku sedang diproses");
        cetakKartuPinjam();
        System.out.println("3. Buku berhasil diproses");
    }

    static void cetakKartuPinjam() {
        System.out.println("Kartu pinjam sedang dicetak");
    }
}