import java.util.Scanner;

public class NilaiPadaHuruf {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan skor (0-100): ");
        int skor = in.nextInt();

        String huruf;

        if (skor < 0 || skor > 100) {
            huruf = "Tidak valid";
        } else if (skor >= 85) {
            huruf = "A";
        } else if (skor >= 70) {
            huruf = "B";
        } else if (skor >= 55) {
            huruf = "C";
        } else if (skor >= 40) {
            huruf = "D";
        } else {
            huruf = "E";
        }

        System.out.println("Nilai huruf: " + huruf);

        in.close();
    }
}