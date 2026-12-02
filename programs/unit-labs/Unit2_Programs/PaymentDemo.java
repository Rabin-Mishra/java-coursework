interface Payment {
    double FEE = 0.01;              // public static final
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
        System.out.println("Wallet paid Rs." + amount);
    }
}

public class PaymentDemo {
    public static void main(String[] args) {
        Payment p = new CardPayment();   // interface reference
        p.pay(1000);
        p = new WalletPayment();
        p.pay(1000);
    }
}
