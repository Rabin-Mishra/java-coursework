public class FinallyFlow {
    static int test(int d) {
        try {
            System.out.println("  try: 10 / " + d + " = " + (10 / d));
            return 1;
        } catch (ArithmeticException e) {
            System.out.println("  catch: " + e.getMessage());
            return 2;
        } finally {
            System.out.println("  finally runs even after return");
        }
    }
    public static void main(String[] args) {
        System.out.println("returned " + test(5));
        System.out.println("returned " + test(0));
    }
}
