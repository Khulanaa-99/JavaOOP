package Lekts6_1;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Product p = new Product ("Svv" , 3500 ,30);
		
		System.out.println("Ner: "+ p.getName());
		System.out.println("Vne: "+ p.setPrice());
		System.out.println("Vldegdel: "+ p.getQuantity());
		
		System.out.print("Awah:");
		int n = sc.nextInt();
		
		p.sell(n);
		
		System.out.println("" + n);
		
		
	}

}
