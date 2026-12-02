// throw, throws, custom exceptions, checked vs unchecked
public class BankDemo {
    private static double balance = 5000;

    // 'throws' warns callers that this method may throw a checked exception
    static void withdraw(double amount) throws InsufficientBalanceException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");   // unchecked
        }
        if (amount > balance) {
            throw new InsufficientBalanceException(
                    "Need " + amount + " but balance is only " + balance);  // checked
        }
        balance -= amount;
        System.out.println("Withdrew " + amount + ", balance now " + balance);
    }

    public static void main(String[] args) {
        double[] requests = {2000, 4000, -50};
        for (double amount : requests) {
            try {
                withdraw(amount);
            } catch (InsufficientBalanceException e) {
                System.out.println("Denied : " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid: " + e.getMessage());
            }
        }
    }
}
