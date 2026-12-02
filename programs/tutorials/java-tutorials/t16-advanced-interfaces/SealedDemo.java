// Java 17: a sealed interface lists exactly which types may implement it
sealed interface Payment permits Cash, Card, Wallet { }

record Cash(double amount) implements Payment { }                  // records are final
record Card(double amount, String last4) implements Payment { }
record Wallet(double amount, String provider) implements Payment { }

public class SealedDemo {
    static String describe(Payment p) {
        if (p instanceof Cash c) {
            return "Cash Rs " + c.amount();
        } else if (p instanceof Card c) {
            return "Card ****" + c.last4() + " Rs " + c.amount();
        } else if (p instanceof Wallet w) {
            return w.provider() + " wallet Rs " + w.amount();
        }
        throw new IllegalArgumentException("Unknown payment");
    }

    public static void main(String[] args) {
        Payment[] payments = { new Cash(500), new Card(2500, "4321"), new Wallet(1200, "eSewa") };
        for (Payment p : payments) {
            System.out.println(describe(p));
        }
        // class Cheque implements Payment { }   // COMPILE ERROR: not in the permits list
    }
}
