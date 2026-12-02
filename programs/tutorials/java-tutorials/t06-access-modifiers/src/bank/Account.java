package bank;

public class Account {
    public    String owner;                 // public   : everywhere
    protected double rate = 0.05;           // protected: same package + subclasses
              String branch = "Pokhara";    // default  : same package only
    private   double balance;               // private  : this class only

    public Account(String owner, double balance) {
        this.owner = owner;
        this.balance = balance;
    }

    public double getBalance() {            // controlled READ of a private field
        return balance;
    }

    public void deposit(double amount) {    // controlled WRITE with validation
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit must be positive");
        }
        balance += amount;
    }
}
