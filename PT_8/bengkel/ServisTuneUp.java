package bengkel;

public class ServisTuneUp extends SistemServis {

    public ServisTuneUp(String namaPelanggan, String alamat, String noPolisi) {
        super(namaPelanggan, alamat, noPolisi, "Tune Up & Pengecekan Mesin");
    }

    @Override
    public void tampilkanData() {
        super.tampilkanData();
        System.out.println("Jenis Layanan  : " + getJenisLayanan());
        System.out.println("Status Servis  : " + getStatusServis());
    }
}