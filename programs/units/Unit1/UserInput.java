import java.util.Scanner;   // Scanner lives in java.util package

public class UserInput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);   // System.in = keyboard

        System.out.print("Enter your name : ");
        String name = sc.nextLine();           // reads a whole line

        System.out.print("Enter your age  : ");
        int age = sc.nextInt();                // reads an int

        System.out.print("Enter your CGPA : ");
        double cgpa = sc.nextDouble();         // reads a double

        System.out.println("Name: " + name + ", Age: " + age + ", CGPA: " + cgpa);
        sc.close();
    }
}
