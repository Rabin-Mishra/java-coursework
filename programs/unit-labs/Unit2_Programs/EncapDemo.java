class BankAccount {
    private double balance;            // hidden data

    public void deposit(double amt) {
        if (amt > 0) balance += amt;   // validation
    }
    public double getBalance() {       // read-only access
        return balance;
    }
}

public class EncapDemo {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount();
        acc.deposit(5000);
        acc.deposit(-200);             // rejected
        // acc.balance = 1000000;      // ERROR: private
        System.out.println("Balance: " + acc.getBalance());
    }
}
