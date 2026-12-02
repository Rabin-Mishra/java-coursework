import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.List;
import java.util.Scanner;

// Practical 6: menu-driven JDBC application with CRUD and exception handling
public class StudentManager {
    private static final StudentDao dao = new StudentDao();
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- STUDENT MANAGEMENT (JDBC) ---");
            System.out.println("1 Add  2 List  3 Search  4 Update marks  5 Delete  6 Promote"
                    + "  0 Exit");
            int choice = readInt("Choice: ");
            if (choice == 0) break;
            try {
                switch (choice) {
                    case 1 -> add();
                    case 2 -> print(dao.findAll());
                    case 3 -> print(dao.searchByName(read("Name contains: ")));
                    case 4 -> update();
                    case 5 -> delete();
                    case 6 -> System.out.println(dao.promote(readInt("Promote semester: "))
                            + " student(s) promoted");
                    default -> System.out.println("Unknown choice");
                }
            } catch (SQLIntegrityConstraintViolationException e) {   // most specific first
                System.out.println("Not saved: that roll number already exists.");
            } catch (SQLException e) {
                System.out.println("Database error: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid data: " + e.getMessage());
            }
        }
        System.out.println("Bye!");
    }

    private static void add() throws SQLException {
        String roll = read("Roll: ");
        String name = read("Name: ");
        String program = read("Program: ");
        int sem = readInt("Semester: ");
        int marks = readInt("Marks: ");
        dao.add(new Student(0, roll, name, program, sem, marks));     // id 0: database assigns it
        System.out.println("Student added.");
    }

    private static void update() throws SQLException {
        String roll = read("Roll: ");
        int marks = readInt("New marks: ");
        if (marks < 0 || marks > 100) throw new IllegalArgumentException("marks must be 0-100");
        int rows = dao.updateMarks(roll, marks);
        System.out.println(rows == 1 ? "Updated." : "No student with roll " + roll);
    }

    private static void delete() throws SQLException {
        String roll = read("Roll: ");
        var found = dao.findByRoll(roll);
        if (found.isEmpty()) {
            System.out.println("No student with roll " + roll);
            return;
        }
        if (read("Delete " + found.get().name() + "? (y/n): ").equalsIgnoreCase("y")) {
            dao.delete(roll);
            System.out.println("Deleted.");
        }
    }

    private static void print(List<Student> list) {
        if (list.isEmpty()) {
            System.out.println("(no rows)");
            return;
        }
        System.out.println("ID  Roll   Name       Program      Sem Marks");
        list.forEach(System.out::println);
    }

    private static String read(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }

    private static int readInt(String prompt) {
        while (true) {
            try {
                return Integer.parseInt(read(prompt));
            } catch (NumberFormatException e) {
                System.out.println("Please type a whole number.");
            }
        }
    }
}
