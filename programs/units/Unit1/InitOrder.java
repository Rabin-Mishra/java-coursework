public class InitOrder {
    static int s = log("1. static field initialiser");
    int i = log("3. instance field initialiser");

    static { log("2. static block (once, at class loading)"); }
    { log("4. instance initialiser block"); }

    InitOrder() { log("5. constructor body"); }

    static int log(String msg) { System.out.println(msg); return 0; }

    public static void main(String[] args) {
        System.out.println("--- creating first object ---");
        new InitOrder();
        System.out.println("--- creating second object ---");
        new InitOrder();
    }
}
