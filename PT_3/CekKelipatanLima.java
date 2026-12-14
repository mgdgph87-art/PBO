import java.util.Scanner;

public class CekKelipatanLima {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan sebuah bilangan bulat: ");
        int angka = in.nextInt();

        if (angka % 5 == 0) {
            System.out.println(angka + " adalah kelipatan 5");
        } else {
            System.out.println(angka + " bukan kelipatan 5, sisa baginya " + (angka % 5));
        }

        in.close();
    }
}