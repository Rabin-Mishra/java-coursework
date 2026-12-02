import java.util.Scanner;

// Reads input from the keyboard with Scanner
public class Welcome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter your age : ");
        int age = sc.nextInt();

        System.out.println("Welcome " + name + "! Next year you will be " + (age + 1) + ".");
        sc.close();
    }
}
