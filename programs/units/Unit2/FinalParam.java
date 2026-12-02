public class FinalParam {
    static int square(final int n) {
        // n = n * n;              // ERROR: final parameter n may not be assigned
        return n * n;
    }
    public static void main(String[] args) {
        final int LIMIT;           // blank final local
        LIMIT = 3;                 // assigned exactly once
        for (int i = 1; i <= LIMIT; i++)
            System.out.print(square(i) + " ");
        System.out.println();
        System.out.println("String is final? " + java.lang.reflect.Modifier.isFinal(String.class.getModifiers()));
        System.out.println("Math is final?   " + java.lang.reflect.Modifier.isFinal(Math.class.getModifiers()));
    }
}
