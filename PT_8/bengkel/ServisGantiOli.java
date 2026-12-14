package bengkel;

public class ServisGantiOli extends SistemServis {

    public ServisGantiOli(String namaPelanggan, String alamat, String noPolisi) {
        super(namaPelanggan, alamat, noPolisi, "Ganti Oli Mesin");
    }

    @Override
    public void tampilkanData() {
        super.tampilkanData();
        System.out.println("Jenis Layanan  : " + getJenisLayanan());
        System.out.println("Status Servis  : " + getStatusServis());
    }
}