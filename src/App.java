import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukan Nilai A = ");
        int a = input.nextInt();
        System.out.print("Masukan Nilai B = ");
        int b = input.nextInt();
        System.out.print("Masukan Nilai C = ");
        int c = input.nextInt();

        System.out.println("\nProgram Ekspresi OR\n");

        int d, e, f;

        if (a + 5 > 10) {
            d = 1;
        } else {
            d = 0;
        }

        if (b > 5 + a) {
            e = 1;
        } else {
            e = 0;
        }

        if (c - 4 <= 7) {
            f = 1;
        } else {
            f = 0;
        }

        System.out.println(" d = a + 5 > 10 adalah " + d);
        System.out.println(" e = b > 5 + a adalah " + e);
        System.out.println(" f = c - 4 <= 7 adalah " + f);

        int g;

        if (d == 1 || e == 1 || f == 1) {
            g = 1;
        } else {
            g = 0;
        }

        System.out.println("\nHasil dari g = d || e || f adalah " + g);

        input.close();
    }
}