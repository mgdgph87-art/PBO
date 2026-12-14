package bengkel;

public class ServisGantiBan extends SistemServis {

    public ServisGantiBan(String namaPelanggan, String alamat, String noPolisi) {
        super(namaPelanggan, alamat, noPolisi, "Ganti & Balancing Ban");
    }

    @Override
    public void tampilkanData() {
        super.tampilkanData();
        System.out.println("Jenis Layanan  : " + getJenisLayanan());
        System.out.println("Status Servis  : " + getStatusServis());
    }
}