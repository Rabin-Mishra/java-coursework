import java.util.InputMismatchException;
import java.util.Scanner;

public class IntegerInput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        try {
            int num = sc.nextInt();          // throws InputMismatchException for "hello", "4.5"
            System.out.println("You entered: " + num);
        } catch (InputMismatchException e) {
            System.out.println("Exception: input is not an integer!");
        } finally {
            sc.close();
        }
    }
}
