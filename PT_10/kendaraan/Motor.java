package kendaraan;

public class Motor extends Kendaraan {

    public Motor(String nama) {
        super(nama);
    }

    @Override
    protected void melaju() {
        System.out.println(getNama() + " sedang melaju menyelinap di lalu lintas.");
    }

    @Override
    protected void bunyiKlakson() {
        System.out.println(getNama() + " membunyikan klakson: Piip-piip!");
    }

    @Override
    protected void sumberEnergi() {
        System.out.println(getNama() + " menggunakan bahan bakar bensin.");
    }
}