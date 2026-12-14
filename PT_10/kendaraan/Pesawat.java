package kendaraan;

public class Pesawat extends Kendaraan {

    public Pesawat(String nama) {
        super(nama);
    }

    @Override
    protected void melaju() {
        System.out.println(getNama() + " sedang lepas landas dan terbang di udara.");
    }

    @Override
    protected void bunyiKlakson() {
        System.out.println(getNama() + " membunyikan sirine peringatan kokpit.");
    }

    @Override
    protected void sumberEnergi() {
        System.out.println(getNama() + " menggunakan bahan bakar avtur.");
    }
}