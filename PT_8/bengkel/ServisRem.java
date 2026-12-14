package bengkel;

public class ServisRem extends SistemServis {

    public ServisRem(String namaPelanggan, String alamat, String noPolisi) {
        super(namaPelanggan, alamat, noPolisi, "Perbaikan Sistem Rem");
    }

    @Override
    public void tampilkanData() {
        super.tampilkanData();
        System.out.println("Jenis Layanan  : " + getJenisLayanan());
        System.out.println("Status Servis  : " + getStatusServis());
    }
}