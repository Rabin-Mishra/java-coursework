package np.edu.cosmos.app;

import np.edu.cosmos.bank.Account;

public class App {
    public static void main(String[] args) {
        Account a = new Account("NP-01", "Anita");
        a.deposit(5000);                                 // OK
        System.out.println(a.getHolder() + " (" + a.getId() + ") balance = " + a.getBalance());
        // a.balance = 1_000_000;    // compile error: balance has private access in Account
        try {
            a.deposit(-500);                             // rejected at run time
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
        System.out.println("Balance still = " + a.getBalance());
    }
}
