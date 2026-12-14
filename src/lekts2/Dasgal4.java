package lekts2;

import java.util.Scanner;

public class Dasgal4 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("a: ");
        double a = Double.parseDouble(sc.nextLine());

        System.out.print("b: ");
        double b = Double.parseDouble(sc.nextLine());

        System.out.print("c: ");
        double c = Double.parseDouble(sc.nextLine());

        if (a > 0 && b > 0 && c > 0 &&
            a + b > c && a + c > b && b + c > a) {

            if (a == b && b == c) {
                System.out.println("Tegsh tald");
            } else if (a == b || a == c || b == c) {
                System.out.println("Adil hajuud");
            } else {
                System.out.println("Eldew tald");
            }

            double max = Math.max(a, Math.max(b, c));

            double x, y;

            if (max == a) {
                x = b;
                y = c;
            } else if (max == b) {
                x = a;
                y = c;
            } else {
                x = a;
                y = b;
            }

            if (Math.abs(x * x + y * y - max * max) < 0.000001) {
                System.out.println("Tegsh untsugt gurvaljin.");
            } else {
                System.out.println("Tegsh untsugt gurvaljin bish.");
            }

        } else {
            System.out.println("Gurvaljin bish.");
        }

        sc.close();
    }
}