import java.util.Scanner;

public class IntegerInputLoop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {                                   // keep asking until valid
            System.out.print("Enter an integer: ");
            String line = sc.nextLine();
            try {
                int num = Integer.parseInt(line.trim());
                System.out.println("You entered: " + num + ", its square is " + num * num);
                break;
            } catch (NumberFormatException e) {
                System.out.println("  '" + line + "' is not an integer, try again.");
            }
        }
        sc.close();
    }
}
