import java.util.Scanner;

public class BilanganTerkecil {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan bilangan pertama: ");
        double a = in.nextDouble();
        System.out.print("Masukkan bilangan kedua  : ");
        double b = in.nextDouble();

        if (a < b) {
            System.out.println("Bilangan terkecil: " + a);
        } else if (b < a) {
            System.out.println("Bilangan terkecil: " + b);
        } else {
            System.out.println("Kedua bilangan sama besar.");
        }

        in.close();
    }
}