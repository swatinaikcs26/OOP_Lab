package transaction;

public class Account {
    int accountNumber;
    double balance;

    public Account(int number, double amount) {
        accountNumber = number;
        balance = amount;
    }

    public void deposit(double amount) {
        balance = balance + amount;
        System.out.println("Deposited: Rs." + amount);
    }

    public void withdraw(double amount) {
        if (amount <= balance) {
            balance = balance - amount;
            System.out.println("Withdrawn: Rs." + amount);
        } else {
            System.out.println("Insufficient balance");
        }
    }

    public double getBalance() {
        return balance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }
}