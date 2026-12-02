public class Propagation {
    static void c() {
        System.out.println("in c()");
        int x = Integer.parseInt("abc");         // thrown here
    }
    static void b() {
        System.out.println("in b()");
        c();
        System.out.println("after c()");   // skipped
    }
    static void a() { System.out.println("in a()"); b(); }

    public static void main(String[] args) {
        try {
            a();
        } catch (NumberFormatException e) {      // handled in main
            System.out.println("main caught: " + e.getMessage());
            StackTraceElement[] st = e.getStackTrace();
            for (StackTraceElement s : st)
                if (s.getClassName().equals("Propagation"))
                    System.out.println("   at " + s.getMethodName() + "() line "
                                       + s.getLineNumber());
        }
    }
}
