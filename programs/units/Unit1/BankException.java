class InsufficientBalanceException extends Exception {
    private final double shortBy;
    public InsufficientBalanceException(String msg, double shortBy) {
        super(msg);
        this.shortBy = shortBy;
    }
    public double getShortBy() { return shortBy; }
}

class Account {
    private double balance;
    Account(double opening) { balance = opening; }

    void withdraw(double amt) throws InsufficientBalanceException {
        if (amt <= 0)
            throw new IllegalArgumentException("Amount must be positive");   // unchecked
        if (amt > balance)
            throw new InsufficientBalanceException(
                "Need Rs." + amt + ", have Rs." + balance, amt - balance);      // checked
        balance -= amt;
        System.out.println("Withdrawn Rs." + amt + ", balance Rs." + balance);
    }
}

public class BankException {
    public static void main(String[] args) {
        Account acc = new Account(5000);
        double[] requests = {2000, 10000, -50};
        for (double r : requests) {
            try {
                acc.withdraw(r);
            } catch (InsufficientBalanceException e) {
                System.out.println("Failed: " + e.getMessage()
                                   + " (short by Rs." + e.getShortBy() + ")");
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid: " + e.getMessage());
            }
        }
    }
}
