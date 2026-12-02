import java.util.Scanner;

// Practical 1: Student Result Processing System
// Shows: variables, constants, arrays, loops, if/else, switch, methods, input validation
public class ResultProcessor {
    static final int MAX_STUDENTS = 50;
    static final String[] SUBJECTS = {"Java", "DBMS", "Networks", "Maths", "English"};
    static final int PASS_MARK = 45;

    // parallel arrays: index i = one student
    static String[] names = new String[MAX_STUDENTS];
    static int[][] marks = new int[MAX_STUDENTS][SUBJECTS.length];
    static int count = 0;

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {                                                   // menu repeats until 0
            System.out.println("\n===== RESULT PROCESSING SYSTEM =====");
            System.out.println("1. Add student   2. Show results   3. Topper");
            System.out.println("4. Subject statistics              0. Exit");
            choice = readInt("Choice: ", 0, 4);
            switch (choice) {
                case 1 -> addStudent();
                case 2 -> showResults();
                case 3 -> showTopper();
                case 4 -> subjectStatistics();
                default -> System.out.println("Goodbye!");
            }
        } while (choice != 0);
    }

    static void addStudent() {
        if (count == MAX_STUDENTS) {
            System.out.println("Class is full.");
            return;
        }
        System.out.print("Name: ");
        names[count] = sc.nextLine().trim();
        for (int s = 0; s < SUBJECTS.length; s++) {
            marks[count][s] = readInt("  " + SUBJECTS[s] + " marks (0-100): ", 0, 100);
        }
        count++;
        System.out.println("Saved. Students so far: " + count);
    }

    static void showResults() {
        if (count == 0) {
            System.out.println("No students yet.");
            return;
        }
        System.out.printf("%-12s %6s %8s  %-15s%n", "Name", "Total", "Percent", "Result");
        for (int i = 0; i < count; i++) {
            int total = total(i);
            double percent = total * 100.0 / (SUBJECTS.length * 100);
            System.out.printf("%-12s %6d %7.2f%%  %-15s%n",
                    names[i], total, percent, result(i, percent));
        }
    }

    static void showTopper() {
        if (count == 0) {
            System.out.println("No students yet.");
            return;
        }
        int best = 0;
        for (int i = 1; i < count; i++) {
            if (total(i) > total(best)) {
                best = i;
            }
        }
        System.out.println("Topper: " + names[best] + " with " + total(best) + " marks");
    }

    static void subjectStatistics() {
        if (count == 0) {
            System.out.println("No students yet.");
            return;
        }
        System.out.printf("%-9s %5s %5s %7s %6s%n", "Subject", "High", "Low", "Average", "Failed");
        for (int s = 0; s < SUBJECTS.length; s++) {
            int high = marks[0][s], low = marks[0][s], sum = 0, failed = 0;
            for (int i = 0; i < count; i++) {
                int m = marks[i][s];
                high = Math.max(high, m);
                low = Math.min(low, m);
                sum += m;
                if (m < PASS_MARK) failed++;
            }
            System.out.printf("%-9s %5d %5d %7.2f %6d%n", SUBJECTS[s], high, low,
                    (double) sum / count, failed);
        }
    }

    // ---- helper methods ----
    static int total(int i) {
        int sum = 0;
        for (int m : marks[i]) sum += m;                       // enhanced for loop
        return sum;
    }

    static String result(int i, double percent) {
        for (int m : marks[i]) {
            if (m < PASS_MARK) return "Fail";                  // fail in any subject = fail
        }
        if (percent >= 80) return "Distinction";
        else if (percent >= 65) return "First Division";
        else if (percent >= 50) return "Second Division";
        else return "Pass";
    }

    // keeps asking until the user types a whole number in [min, max]
    static int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            try {
                int value = Integer.parseInt(line);
                if (value >= min && value <= max) return value;
            } catch (NumberFormatException e) {
                // fall through to the message below
            }
            System.out.println("  Please enter a number from " + min + " to " + max + ".");
        }
    }
}
