public class CallFrameVariabelBuku {

    public static void main(String[] args) {
        int jumlahBuku = 20;
        System.out.println("Jumlah buku yang tersedia: " + jumlahBuku);
        cekRakBuku();
        System.out.println("Jumlah buku setelah pengecekan: " + jumlahBuku);
    }

    static void cekRakBuku() {
        int stokRak = 30;
        System.out.println("Jumlah stok rak yang diperiksa: " + stokRak);
    }
}