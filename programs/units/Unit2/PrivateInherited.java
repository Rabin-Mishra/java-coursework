class Account {
    private double balance = 1000;           // private: not accessible in subclass
    protected String owner = "Gita";

    public double getBalance() { return balance; }
    protected void add(double amt) { balance += amt; }
}

class SavingsAccount extends Account {
    void addInterest() {
        // balance += 50;                    // ERROR: balance has private access in Account
        add(getBalance() * 0.05);            // allowed: through inherited methods
        System.out.println(owner + "'s balance after interest = " + getBalance());
    }
}

public class PrivateInherited {
    public static void main(String[] args) {
        new SavingsAccount().addInterest();
    }
}
