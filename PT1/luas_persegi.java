import java.util.Scanner;
    public class luas_persegi {
        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);

            double panjang;
            double lebar;

            System.out.print("Masukkan panjang : ");
            panjang = input.nextDouble();
            System.out.print("Masukkan lebar = ");
            lebar = input.nextDouble();

            double luas = panjang * lebar;

            System.out.println("Hasil luas : " + luas);

            input.close();
        }
    }
    