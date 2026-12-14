package test3;

public class CoffeeOrder {


    Customer customer;


    String coffeeName;
    String size;
    int price;


    // Constructor
    CoffeeOrder(
            Customer customer,
            String coffeeName,
            String size,
            int price
    ) {


        this.customer = customer;
        this.coffeeName = coffeeName;
        this.size = size;
        this.price = price;
    }


    // Захиалгын мэдээлэл
    void showOrder() {


        System.out.println("===== COFFEE ORDER =====");


        customer.showCustomerInfo();


        System.out.println("Кофе: " + coffeeName);
        System.out.println("Хэмжээ: " + size);
        System.out.println("Үнэ: " + price + "₮");


        System.out.println("========================");
    }


    // Нэмэлт Espresso shot
    void addExtraShot() {


        price += 3000;


        System.out.println(
                customer.name + " нэмэлт shot авлаа!"
        );
    }
}
