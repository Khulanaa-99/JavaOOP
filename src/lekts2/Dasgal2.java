package lekts2;

import java.util.Scanner;

public class Dasgal2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Dun: ");
        double dun = sc.nextDouble();

        sc.nextLine();

        System.out.print("Gishiinchlel: ");
        String member = sc.nextLine().trim().toUpperCase();

        double card = 0;

        switch (member) {
            case "GOLD":
                card = 15;
                break;

            case "SILVER":
                card = 10;
                break;

            case "BRONZE":
                card = 5;
                break;

            default:
                card = 0;
        }

        if (dun >= 100000) {
            card += 2;
        }

        double hungulult = dun * card / 100;
        double tuluhDun = dun - hungulult;

        long niit = Math.round(tuluhDun);

        System.out.printf("Hungulult: %,.0f%%%n", card);
        System.out.printf("Hungulultiin dun: %,d₮%n",
                Math.round(hungulult));
        System.out.printf("Tuluh dun: %,d₮%n", niit);

        sc.close();
    }
}