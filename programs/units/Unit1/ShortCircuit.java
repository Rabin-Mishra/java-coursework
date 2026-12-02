public class ShortCircuit {
    static boolean check(String label, boolean value) {
        System.out.println("  evaluating " + label);
        return value;
    }
    public static void main(String[] args) {
        System.out.println("false && ... :");
        boolean r1 = check("A", false) && check("B", true);   // B never evaluated
        System.out.println("true || ... :");
        boolean r2 = check("C", true) || check("D", false);   // D never evaluated
        System.out.println("false & ... (non short-circuit):");
        boolean r3 = check("E", false) & check("F", true);    // both evaluated
        System.out.println(r1 + " " + r2 + " " + r3);

        String s = null;
        if (s != null && !s.isEmpty()) {          // safe: right side skipped
            System.out.println("non-empty");
        } else {
            System.out.println("s is null or empty - no crash");
        }
        Object o = "Cosmos";
        if (o instanceof String str && str.length() > 3) {   // pattern matching (Java 16)
            System.out.println("Upper: " + str.toUpperCase());
        }
    }
}
