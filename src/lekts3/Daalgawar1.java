package lekts3;

import java.util.Scanner;

public class Daalgawar1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("n: ");
        int n = sc.nextInt();

        boolean isPrime = true;
        int divisor = 0;

        if (n < 2) {
            isPrime = false;
        } else {
            for (int i = 2; i * i <= n; i++) {
                if (n % i == 0) {
                    isPrime = false;
                    divisor = i;
                    break;
                }
            }
        }

        if (isPrime) {
            System.out.println(n + " bol anhni too.");
        } else {
            System.out.println(n + " bol anhni too bish.");
            if (divisor != 0) {
                System.out.println(divisor + "-d huwaagdana.");
            }
        }

        System.out.print("Anhnii toonuud: ");

        for (int num = 2; num <= n; num++) {
            boolean prime = true;

            for (int i = 2; i * i <= num; i++) {
                if (num % i == 0) {
                    prime = false;
                    break;
                }
            }

            if (prime) {
                System.out.print(num + " ");
            }
        }

        sc.close();
    }
}
