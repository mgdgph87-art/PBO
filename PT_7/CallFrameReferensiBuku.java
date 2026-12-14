public class CallFrameReferensiBuku {
    public static void main(String[] args) {
        int dendaAwal = 15000;
        int dendaBaru = dendaAwal;

        System.out.println("Denda baru sebelum perubahan: " + dendaBaru);
        dendaBaru = 20000;

        System.out.println("Denda awal: " + dendaAwal);
        System.out.println("Denda baru: " + dendaBaru);
        System.out.println();

        BukuData buku1 = new BukuData("Fiksi");
        BukuData buku2 = buku1;

        buku2.kategori = "Non-Fiksi";

        System.out.println("Kategori buku melalui buku1: " + buku1.kategori);
        System.out.println("Kategori buku melalui buku2: " + buku2.kategori);
    }
}

class BukuData {
    String kategori;

    BukuData(String kategori) {
        this.kategori = kategori;
    }
}