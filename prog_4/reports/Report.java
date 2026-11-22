package reports;

import transaction.Account;

public class Report {
    public void generateReport(Account a) {
        System.out.println("\nTransaction Report");
        System.out.println("Account Number: " + a.getAccountNumber());
        System.out.println("Balance: Rs." + a.getBalance());
    }
}