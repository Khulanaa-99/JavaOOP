package test;

public class Main {

    public static void main(String[] args) {
        Account bold = new Account("50060011","Bold");
        bold.deposit(-10000);
        System.out.println(bold.showBalance());
        bold.deposit(500000);
        System.out.println(bold.showBalance());
        bold.withdraw(491000);
        System.out.println(bold.showBalance());
    }

}