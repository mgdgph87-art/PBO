package studio;

public class RuangStudio {
    private String tipeRuangan;
    private double hargaPerJam;
    private String fasilitas;

    public RuangStudio(String tipeRuangan, double hargaPerJam, String fasilitas) {
        this.tipeRuangan = tipeRuangan;
        this.hargaPerJam = hargaPerJam;
        this.fasilitas = fasilitas;
    }

    public void setTipeRuangan(String tipeRuangan) {
        this.tipeRuangan = tipeRuangan;
    }

    public String getTipeRuangan() {
        return this.tipeRuangan;
    }

    public void setHargaPerJam(double hargaPerJam) {
        this.hargaPerJam = hargaPerJam;
    }

    public double getHargaPerJam() {
        return this.hargaPerJam;
    }

    public void setFasilitas(String fasilitas) {
        this.fasilitas = fasilitas;
    }

    public String getFasilitas() {
        return this.fasilitas;
    }
}

class StudioLatihan extends RuangStudio {
    public StudioLatihan() {
        super("Reguler", 45000, "Drum Set, 2 Gitar Amp, Bass Amp & Mic");
    }
}

class StudioBandPro extends RuangStudio {
    public StudioBandPro() {
        super("VIP Acoustic", 80000, "Peredam Akustik, Gear Pro, AC & Lounge");
    }
}

class StudioRekamanLive extends RuangStudio {
    public StudioRekamanLive() {
        super("VVIP Live Room", 110000, "Peredam Akustik, Gear Pro, AC, Lounge & Mixing Desk");
    }
}