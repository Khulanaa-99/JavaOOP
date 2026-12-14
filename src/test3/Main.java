package test3;

public class Main {


    public static void main(String[] args) {


        // 1. Хэрэглэгч үүсгэх
        Customer customer1 = new Customer(
                "Бат",
                "99112233"
        );


        Customer customer2 = new Customer(
                "Саруул",
                "88112233"
        );


        // 2. Кофены захиалга үүсгэх
        CoffeeOrder order1 = new CoffeeOrder(
                customer1,
                "Latte",
                "Large",
                12000
        );


        CoffeeOrder order2 = new CoffeeOrder(
                customer2,
                "Americano",
                "Medium",
                8000
        );


        // 3. Захиалгын мэдээлэл харуулах
        order1.showOrder();


        order2.showOrder();


        // 4. Бат нэмэлт shot авах
        order1.addExtraShot();


        // 5. Шинэчилсэн мэдээлэл
        order1.showOrder();
    }
}