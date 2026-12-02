public class TryCatchDemo {
    public static void main(String[] args) {
        int[] marks = {80, 75, 90};
        try {
            System.out.println("Inside try");
            System.out.println("Average: " + (marks[0] + marks[1] + marks[2]) / 0);
            System.out.println(marks[5]);                       // never reached
        } catch (ArithmeticException e) {
            System.out.println("Arithmetic problem: " + e.getMessage());
        } catch (ArrayIndexOutOfBoundsException | NullPointerException e) { // multi-catch
            System.out.println("Array/null problem: " + e);
        } catch (Exception e) {                                 // most general LAST
            System.out.println("Something else: " + e);
        } finally {
            System.out.println("finally block always runs");
        }
        System.out.println("Program continues normally...");
    }
}
