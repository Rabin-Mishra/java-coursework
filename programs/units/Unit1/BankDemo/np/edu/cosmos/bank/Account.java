package np.edu.cosmos.bank;

public class Account {
    private final String id;          // private: hidden; final: never changes
    private double balance;           // private: only Account can change it
    private String holder;

    public Account(String id, String holder) {
        this.id = id;
        setHolder(holder);            // reuse the validation
    }

    // ---- getters (read access) ----
    public String getId()      { return id; }
    public double getBalance() { return balance; }
    public String getHolder()  { return holder; }

    // ---- setter with validation (controlled write access) ----
    public void setHolder(String holder) {
        if (holder == null || holder.isBlank())
            throw new IllegalArgumentException("holder name required");
        this.holder = holder;
    }

    // ---- behaviour that checks every change ----
    public void deposit(double amt) {
        if (amt <= 0) throw new IllegalArgumentException("amount must be positive");
        balance += amt;
    }
    // no setBalance(): nobody can overwrite the balance directly
}
