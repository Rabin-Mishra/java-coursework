package app;

import bank.Auditor;

public class Main {
    public static void main(String[] args) {
        SavingsAccount acc = new SavingsAccount("Sita", 10_000);
        acc.deposit(5_000);

        System.out.println(acc.owner + " has balance " + acc.getBalance());   // public
        System.out.println("Yearly interest: " + acc.yearlyInterest());
        Auditor.audit(acc);

        // acc.balance = 1_000_000;   // private   -> COMPILE ERROR
        // acc.rate = 1.0;            // protected -> COMPILE ERROR (Main is not a subclass)
    }
}
