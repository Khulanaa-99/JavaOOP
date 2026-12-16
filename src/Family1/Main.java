package Family1;

public class Main {

	public static void main(String[] args) {
		
		Family f = new Family("Боржигон");
		f.addMember("Ганбат", "Аав", 1980);
		f.addMember("Сараа", "Ээж", 1983);
		f.addMember(new Member("Тэмүүлэн", "Хүү", 2008));
		f.addMember("Номин", "Охин", 2012);
		f.printAll(2026);
		double avg = f.averageAge(2026);
		System.out.printf("Дундаж: %.1f%n", avg);
	}

}
