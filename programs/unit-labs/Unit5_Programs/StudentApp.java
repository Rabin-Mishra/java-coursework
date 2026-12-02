import java.sql.*;
import java.util.Scanner;

// Menu-driven student record system (all of Unit 5 together)
public class StudentApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try (Connection con = DB.connect()) {
            while (true) {
                System.out.print("\n1.Add 2.List 3.Find 4.Exit > ");
                int ch = Integer.parseInt(sc.nextLine());
                if (ch == 1) add(con, sc);
                else if (ch == 2) list(con, "%");
                else if (ch == 3) {
                    System.out.print("Name contains: ");
                    list(con, "%" + sc.nextLine() + "%");
                } else break;
            }
        } catch (SQLException e) {
            System.out.println("DB error: " + e.getMessage());
        }
    }

    static void add(Connection con, Scanner sc)
            throws SQLException {
        System.out.print("Name: ");    String n = sc.nextLine();
        System.out.print("Program: "); String p = sc.nextLine();
        System.out.print("Marks: ");
        int m = Integer.parseInt(sc.nextLine());
        try (PreparedStatement ps = con.prepareStatement(
                "INSERT INTO student(name, program, marks)"
              + " VALUES (?,?,?)")) {
            ps.setString(1, n); ps.setString(2, p);
            ps.setInt(3, m);
            ps.executeUpdate();
            System.out.println("Saved.");
        }
    }

    static void list(Connection con, String pattern)
            throws SQLException {
        try (PreparedStatement ps = con.prepareStatement(
                "SELECT id, name, program, marks FROM student"
              + " WHERE name LIKE ? ORDER BY id")) {
            ps.setString(1, pattern);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next())
                    System.out.printf("%3d  %-10s %-12s %3d%n",
                        rs.getInt(1), rs.getString(2),
                        rs.getString(3), rs.getInt(4));
            }
        }
    }
}
