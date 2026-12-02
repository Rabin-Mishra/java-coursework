package app;                                 // DIFFERENT package

import bank.Account;

public class SavingsAccount extends Account { // a subclass in another package
    public SavingsAccount(String owner, double balance) {
        super(owner, balance);
    }

    public double yearlyInterest() {
        return getBalance() * rate;           // protected -> OK in a subclass
        // return balance * rate;             // private   -> COMPILE ERROR
        // String b = branch;                 // default   -> COMPILE ERROR (other package)
    }
}
