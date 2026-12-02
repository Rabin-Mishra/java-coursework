// try / catch / finally and multi-catch
public class ExceptionDemo {
    public static void main(String[] args) {
        int[] marks = {80, 75, 90};
        String[] inputs = {"2", "5", "abc", "0"};

        for (String input : inputs) {
            try {
                int index = Integer.parseInt(input);   // NumberFormatException?
                int value = marks[index];              // ArrayIndexOutOfBoundsException?
                int share = 100 / index;               // ArithmeticException?
                System.out.println("marks[" + index + "] = " + value
                        + ", 100/" + index + " = " + share);
            } catch (NumberFormatException e) {
                System.out.println("'" + input + "' is not a number");
            } catch (ArrayIndexOutOfBoundsException | ArithmeticException e) { // multi-catch
                System.out.println("Problem with " + input + ": " + e.getMessage());
            } finally {
                System.out.println("  finally runs for input " + input);    // ALWAYS runs
            }
        }
        System.out.println("Program continues normally.");
    }
}
