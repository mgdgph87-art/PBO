package kendaraan;

public class Mobil extends Kendaraan {

    public Mobil(String nama) {
        super(nama);
    }

    @Override
    protected void melaju() {
        System.out.println(getNama() + " sedang melaju di jalan raya.");
    }

    @Override
    protected void bunyiKlakson() {
        System.out.println(getNama() + " membunyikan klakson: Tin-tin!");
    }

    @Override
    protected void sumberEnergi() {
        System.out.println(getNama() + " menggunakan bahan bakar bensin.");
    }
}