package lekts2;

import java.util.Scanner;

public class Dasgal1 {

	public static void main(String[] args) {
		String input;
		Scanner sc = new Scanner(System.in);
		input = sc.nextLine().trim();
		
		String values[]=input.split(";");
		String name = values[0].trim();
		int age = Integer.parseInt( values[1].trim());
		double gpa = Double.parseDouble(input.substring(9));
		
		
		System.out.println("Ner: " + name);
		System.out.println("Nas: " + age);
		System.out.println("Golch: " + gpa);
		if(gpa>=3.5)
			System.out.println("Tetgeleg: Hamragdan");
		else
			System.out.println("Tetgeleg: Hamragdahgui!");
	}

}
