import java.util.Scanner;

public class LuasTrapesium {
    static double hitungluas (int a, int b, int t){
        return 0.5 * (a+b) *t;
    }
     public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int a,b,t;

        System.out.print("Masukkan Sisi Atas = ");
        a = input.nextInt();
        System.out.print("Masukkan Sisi Bawah = ");
        b = input.nextInt();
        System.out.print("Masukkan Tinggi = ");
        t = input.nextInt();

        double luas = hitungluas(a,b,t);

        System.out.println("Sisi atas = " + a);
        System.out.println("sisi bawah = " + b);
        System.out.println("tinggi " + t);
        System.out.println("Luas Trapesium = " + Math.ceil(luas));

        input.close();
     }
}