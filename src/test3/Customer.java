package test3;

public class Customer {


    String name;
    String phone;


    // Constructor
    Customer(String name, String phone) {


        this.name = name;
        this.phone = phone;
    }


    // Хэрэглэгчийн мэдээлэл харуулах
    void showCustomerInfo() {


        System.out.println("Нэр: " + name);
        System.out.println("Утас: " + phone);
    }
}
