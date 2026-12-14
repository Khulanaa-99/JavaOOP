package lekts3;

import java.util.Scanner;
import java.util.Arrays;


public class Dasgal2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Too: ");
        int n = sc.nextInt();

        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print((i + 1) + "-r onoo: ");
            a[i] = Integer.parseInt(sc.next());
        }
        
        Arrays.sort(a);

        System.out.println("Erembelsen onoо: " + Arrays.toString(a));

        double median;

        if (n % 2 == 1) {
            median = a[n / 2];
        } else {
            median = (a[n / 2 - 1] + a[n / 2]) / 2.0;
        }

        int zoruu= a[n - 1] - a[0];

        System.out.println("Median: " + median);
        System.out.println("Zoruu: " + zoruu);

        sc.close();
    }
}
