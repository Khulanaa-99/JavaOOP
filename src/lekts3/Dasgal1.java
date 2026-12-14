package lekts3;

import java.util.Scanner;

public class Dasgal1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n;

        do {
            System.out.print("Too: ");
            n = sc.nextInt();

            if (n == 0) {
                System.out.println("Bayrtai.");
                break;
            }

            int anhniih = n;
            int temp = n;
            int urwuu = 0;
            int count = 0;

            while (temp > 0) {
                int digit = temp % 10;

                urwuu = urwuu * 10 + digit;
                count++;

                temp = temp / 10;
            }

            System.out.print(count + " orontoi; urwuu: " + urwuu);

            if (anhniih == urwuu) {
                System.out.println("- palindrome mun.");
            } else {
                System.out.println("- palindrome bish.");
            }
            
        } while (n != 0);
    }
}

