package kendaraan;

public class Main {

    public static void main(String[] args) {

        Kendaraan kendaraan1 = new Mobil("Avanza");
        Kendaraan kendaraan2 = new Motor("Vario");
        Kendaraan kendaraan3 = new Pesawat("Garuda");

        System.out.println("=== MOBIL ===");
        kendaraan1.melaju();
        kendaraan1.bunyiKlakson();
        kendaraan1.sumberEnergi();

        System.out.println("\n=== MOTOR ===");
        kendaraan2.melaju();
        kendaraan2.bunyiKlakson();
        kendaraan2.sumberEnergi();

        System.out.println("\n=== PESAWAT ===");
        kendaraan3.melaju();
        kendaraan3.bunyiKlakson();
        kendaraan3.sumberEnergi();
    }
}