class Bunga {
    String nama = "Bunga Umum";
    String warna = "Beragam";

    public void tampilkanInfo() {
        System.out.println("Nama bunga: " + nama);
        System.out.println("Warna: " + warna);
    }

    public void mekar() {
        System.out.println("Bunga sedang mekar...");
    }
}

class Mawar extends Bunga {
    String nama = "Mawar";
    String warna = "Merah";

    @Override
    public void tampilkanInfo() {
        System.out.println("Nama bunga: " + nama);
        System.out.println("Warna: " + warna);
    }

    @Override
    public void mekar() {
        System.out.println(nama + " (" + warna + ") mekar dengan kelopak berlapis.");
    }
}

class Matahari extends Bunga {
    String nama = "Bunga Matahari";
    String warna = "Kuning";

    @Override
    public void tampilkanInfo() {
        System.out.println("Nama bunga: " + nama);
        System.out.println("Warna: " + warna);
    }

    @Override
    public void mekar() {
        System.out.println(nama + " (" + warna + ") mekar menghadap arah cahaya.");
    }
}

class Melati extends Bunga {
    String nama = "Melati";
    String warna = "Putih";

    @Override
    public void tampilkanInfo() {
        System.out.println("Nama bunga: " + nama);
        System.out.println("Warna: " + warna);
    }

    @Override
    public void mekar() {
        System.out.println(nama + " (" + warna + ") mekar dengan aroma harum.");
    }
}

public class tes2 {
    public static void main(String[] args) {
        Bunga[] daftarBunga = {
            new Mawar(),
            new Matahari(),
            new Melati()
        };

        for (Bunga b : daftarBunga) {
            b.tampilkanInfo();
            b.mekar();
            System.out.println("---");
        }
    }
}