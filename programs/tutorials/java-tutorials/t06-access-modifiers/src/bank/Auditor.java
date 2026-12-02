package bank;                                // SAME package as Account

public class Auditor {
    public static void audit(Account a) {
        System.out.println("[Auditor] owner=" + a.owner   // public    -> OK
                + ", rate=" + a.rate                       // protected -> OK (same package)
                + ", branch=" + a.branch);                 // default   -> OK (same package)
        // System.out.println(a.balance);                  // private   -> COMPILE ERROR
    }
}
