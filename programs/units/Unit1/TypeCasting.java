public class TypeCasting {
    public static void main(String[] args) {
        // ---- Widening (implicit, automatic, safe) ----
        int marks = 85;
        long big = marks;          // int -> long
        double avg = marks;        // int -> double
        int code = 'A';            // char -> int (Unicode value)
        System.out.println("Widening : " + big + ", " + avg + ", " + code);

        // ---- Narrowing (explicit cast, may lose data) ----
        double cgpa = 3.87;
        int whole = (int) cgpa;    // decimal part truncated
        int x = 130;
        byte b = (byte) x;         // 130 does not fit in a byte -> wraps around
        long l = 5_000_000_000L;
        int i = (int) l;           // high bits lost
        char ch = (char) 66;
        System.out.println("Narrowing: " + whole + ", " + b + ", " + i + ", " + ch);

        // ---- Promotion in expressions ----
        byte p = 10, q = 20;
        // byte r = p + q;         // ERROR: p + q is an int
        byte r = (byte) (p + q);
        p += 5;                    // compound assignment casts automatically
        System.out.println("Promotion: " + r + ", " + p);

        // ---- Integer division and overflow ----
        System.out.println("7 / 2 = " + (7 / 2) + ", 7 / 2.0 = " + (7 / 2.0)
                           + ", (double) 7 / 2 = " + ((double) 7 / 2));
        System.out.println("MAX + 1 = " + (Integer.MAX_VALUE + 1));   // silent overflow
    }
}
