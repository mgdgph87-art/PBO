import java.util.Scanner;

public class NamaBulanKalender {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan nomor bulan (1-12): ");
        int bulan = in.nextInt();

        switch (bulan) {
            case 1 -> System.out.println("Januari");
            case 2 -> System.out.println("Februari");
            case 3 -> System.out.println("Maret");
            case 4 -> System.out.println("April");
            case 5 -> System.out.println("Mei");
            case 6 -> System.out.println("Juni");
            case 7 -> System.out.println("Juli");
            case 8 -> System.out.println("Agustus");
            case 9 -> System.out.println("September");
            case 10 -> System.out.println("Oktober");
            case 11 -> System.out.println("November");
            case 12 -> System.out.println("Desember");
            default -> System.out.println("Nomor bulan tidak valid, masukkan 1-12.");
        }

        in.close();
    }
}