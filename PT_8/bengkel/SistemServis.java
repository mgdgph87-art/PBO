package bengkel;

public class SistemServis {

    private String namaPelanggan;
    private String alamat;
    private String noPolisi;
    private String jenisLayanan;
    private String statusServis;

    public SistemServis(String namaPelanggan, String alamat, String noPolisi, String jenisLayanan) {
        setNamaPelanggan(namaPelanggan);
        setAlamat(alamat);
        setNoPolisi(noPolisi);
        this.jenisLayanan = jenisLayanan;
        this.statusServis = "Sedang Diproses";
    }

    public void setNamaPelanggan(String namaPelanggan) {
        if (!namaPelanggan.isEmpty()) {
            this.namaPelanggan = namaPelanggan;
        }
    }

    public void setAlamat(String alamat) {
        if (!alamat.isEmpty()) {
            this.alamat = alamat;
        }
    }

    public void setNoPolisi(String noPolisi) {
        String bersihkan = noPolisi.trim().toUpperCase();
        if (bersihkan.matches("[A-Z]{1,2}\\s?[0-9]{1,4}\\s?[A-Z]{1,3}")) {
            this.noPolisi = bersihkan;
        } else {
            System.out.println("Format Nomor Polisi tidak valid! Contoh: B 1234 ABC");
        }
    }

    public String getJenisLayanan() {
        return jenisLayanan;
    }

    public String getStatusServis() {
        return statusServis;
    }

    public void tampilkanData() {
        System.out.println("\n=== DATA PENGAJUAN SERVIS ===");
        System.out.println("Nama Pelanggan : " + namaPelanggan);
        System.out.println("Alamat         : " + alamat);
        System.out.println("No. Polisi     : " + noPolisi);
    }
}