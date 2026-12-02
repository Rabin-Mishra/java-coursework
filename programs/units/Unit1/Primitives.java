public class Primitives {
    public static void main(String[] args) {
        byte    age     = 21;
        short   year    = 2026;
        int     fee     = 125_000;            // _ as digit separator (Java 7+)
        long    views   = 9_000_000_000L;     // L suffix for long
        float   gpa     = 3.9f;               // f suffix for float
        double  pi      = 3.14159;            // decimals are double by default
        char    grade   = 'A';                // single quotes, 16-bit Unicode
        boolean passed  = true;               // only true / false

        System.out.println(age + " " + year + " " + fee + " " + views);
        System.out.println(gpa + " " + pi + " " + grade + " " + passed);

        System.out.println("byte  : " + Byte.MIN_VALUE + " to " + Byte.MAX_VALUE);
        System.out.println("short : " + Short.MIN_VALUE + " to " + Short.MAX_VALUE);
        System.out.println("int   : " + Integer.MIN_VALUE + " to " + Integer.MAX_VALUE);
        System.out.println("long  : " + Long.MIN_VALUE + " to " + Long.MAX_VALUE);
        System.out.println("char  : " + (int) Character.MIN_VALUE + " to "
                           + (int) Character.MAX_VALUE);
        System.out.println("float max  = " + Float.MAX_VALUE);
        System.out.println("double max = " + Double.MAX_VALUE);
    }
}
