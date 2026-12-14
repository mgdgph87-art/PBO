package kendaraan;

public class Kendaraan {

    private String nama;

    public Kendaraan(String nama) {
        this.nama = nama;
    }

    public String getNama() {
        return nama;
    }

    protected void melaju() {
        System.out.println(nama + " sedang melaju.");
    }

    protected void bunyiKlakson() {
        System.out.println(nama + " mengeluarkan bunyi tanda.");
    }

    protected void sumberEnergi() {
        System.out.println(nama + " menggunakan sumber energi.");
    }
}