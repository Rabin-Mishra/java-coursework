import java.util.Scanner;

public class GradeCalculator {
    static String grade(int marks) {
        if (marks < 0 || marks > 100) {
            throw new IllegalArgumentException("marks must be 0-100");
        }
        if (marks >= 90)      return "A";
        else if (marks >= 80) return "A-";
        else if (marks >= 70) return "B+";
        else if (marks >= 60) return "B";
        else if (marks >= 50) return "C+";
        else if (marks >= 45) return "C";
        else                  return "F";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter marks (0-100): ");
        int marks = sc.nextInt();
        String g = grade(marks);
        String result = g.equals("F") ? "FAIL" : "PASS";       // ternary
        System.out.println("Grade: " + g + ", Result: " + result);

        // test a few more values without typing
        for (int m : new int[]{95, 72, 45, 30}) {
            System.out.println(m + " -> " + grade(m));
        }
        sc.close();
    }
}
