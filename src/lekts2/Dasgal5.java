package lekts2;

import java.util.Scanner;

public class Dasgal5{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ilerhiilel: ");
        String str = sc.nextLine();

        int firstSpace = str.indexOf(' ');
        int lastSpace = str.lastIndexOf(' ');

        double a = Double.parseDouble(str.substring(0, firstSpace));
        String operator = str.substring(firstSpace + 1, lastSpace);
        double b = Double.parseDouble(str.substring(lastSpace + 1));

        double result = 0;

        switch (operator) {
            case "+":
                result = a + b;
                break;
            case "-":
                result = a - b;
                break;
            case "*":
                result = a * b;
                break;
            case "/":
                if (b == 0) {
                    System.out.println("0-d huwaah bolomjgui!");
                    sc.close();
                    return;
                }
                result = a / b;
                break;
            case "%":
                if (b == 0) {
                    System.out.println("0-d huwaah bolomjgui!");
                    sc.close();
                    return;
                }
                result = a % b;
                break;
            default:
                System.out.println("Tanisangui!");
                sc.close();
                return;
        }

        System.out.println("= " + result);

        sc.close();
    }
}