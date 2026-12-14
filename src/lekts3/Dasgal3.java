package lekts3;

import java.util.Scanner;


public class Dasgal3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        boolean[][] seats = new boolean[5][8];

        while (true) {
            System.out.print("Suudal: ");
            String input = sc.nextLine();
            
            int space = input.indexOf(' ');
            
            int row = Integer.parseInt(input.substring(0, space));
            int col = Integer.parseInt(input.substring(space + 1));

            if (row == 0 && col == 0) {
                break;
            }

            if (row < 1 || row > 5 || col < 1 || col > 8) {
                System.out.println("Buruu suudliin dugaar baina!");
            } else if (seats[row - 1][col - 1]) {
                System.out.println("Ene suudal zahialagdsan baina!");
            } else {
                seats[row - 1][col - 1] = true;
                System.out.println("Zahialga amjilttai!");
            }
        }

        int sul = 0;

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 8; j++) {
                if (seats[i][j]) {
                    System.out.print("X ");
                } else {
                    System.out.print("O ");
                    sul++;
                }
            }
            System.out.println();
        }

        System.out.println("Sul suudliin too: " + sul);
    }
}
