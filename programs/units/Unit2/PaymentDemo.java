interface Payment {
    double FEE = 0.01;              // public static final (constant)
    void pay(double amount);        // public abstract
}

class CardPayment implements Payment {
    public void pay(double amount) {
        double total = amount + amount * FEE;
        System.out.println("Card paid Rs." + total);
    }
}

class WalletPayment implements Payment {
    public void pay(double amount) {
        System.out.println("Wallet (eSewa) paid Rs." + amount);
    }
}

public class PaymentDemo {
    static void checkout(Payment p, double amt) {   // depends on the CONTRACT only
        p.pay(amt);
    }
    public static void main(String[] args) {
        Payment p = new CardPayment();   // interface reference
        p.pay(1000);
        p = new WalletPayment();
        p.pay(1000);
        checkout(new CardPayment(), 250);
        System.out.println("Payment.FEE = " + Payment.FEE);
    }
}
