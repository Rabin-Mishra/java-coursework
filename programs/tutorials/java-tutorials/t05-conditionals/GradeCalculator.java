import java.util.Scanner;

// if / else-if ladder with logical operators
public class GradeCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter marks (0-100): ");
        int marks = sc.nextInt();

        String result;
        if (marks < 0 || marks > 100) {          // || : either condition
            result = "Invalid marks";
        } else if (marks >= 80) {
            result = "Distinction";
        } else if (marks >= 60) {
            result = "First Division";
        } else if (marks >= 45) {
            result = "Second Division";
        } else {
            result = "Fail";
        }
        System.out.println("Result: " + result);

        // ternary operator: condition ? valueIfTrue : valueIfFalse
        String status = (marks >= 45 && marks <= 100) ? "PASSED" : "NOT PASSED";
        System.out.println("Status: " + status);
        sc.close();
    }
}
