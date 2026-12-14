
package test;

public class Account{
    public String accountNumber;
    private String owner;
    private double balance;


    Account(String account, String owner) {
        this.accountNumber = account;
        this.balance = 0;
    }


    public void deposit(double amount) {
        if (amount > 0)
            this.balance += amount;
    }


    public void withdraw(double amount) {
        if (checkAmountOfWithdraw(amount))
            this.balance -= amount;
    }


    public double showBalance() {
        return this.balance;
    }


    private boolean checkAmountOfWithdraw(double amount) {
        return amount > this.balance;
    }


}