import java.util.Scanner;

// Step 1: user-defined exception
class DivideByZeroCustomException extends Exception {
    public DivideByZeroCustomException(String message) {
        super(message);
    }
}

public class CustomArithmeticDemo {
    // Step 2: method that throws the custom exception
    static int divide(int a, int b) throws DivideByZeroCustomException {
        try {
            return a / b;                                // may raise ArithmeticException
        } catch (ArithmeticException e) {                // handle the built-in exception
            throw new DivideByZeroCustomException(
                "Custom handler: cannot divide " + a + " by zero (" + e.getMessage() + ")");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter dividend: ");
        int a = sc.nextInt();
        System.out.print("Enter divisor : ");
        int b = sc.nextInt();
        // Step 3: catch and handle
        try {
            System.out.println("Result = " + divide(a, b));
        } catch (DivideByZeroCustomException e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("Division operation finished.");
            sc.close();
        }
    }
}
