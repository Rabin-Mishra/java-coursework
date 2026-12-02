import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.Scanner;

// Search with user input (safe from SQL injection) and read result-set metadata
public class StudentSearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Minimum marks: ");
        int min = sc.nextInt();

        String sql = "SELECT name, program, marks FROM student"
                   + " WHERE marks >= ? ORDER BY marks DESC";
        try (Connection con = DriverManager.getConnection(
                     "jdbc:mysql://localhost:3306/college", "student", "java123");
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, min);                                    // value bound safely
            try (ResultSet rs = ps.executeQuery()) {
                ResultSetMetaData meta = rs.getMetaData();
                System.out.println("Columns: " + meta.getColumnCount());
                int found = 0;
                while (rs.next()) {
                    System.out.println(rs.getString(1) + " - " + rs.getString(2)
                            + " - " + rs.getInt(3));
                    found++;
                }
                System.out.println(found + " student(s) found");
            }
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
        sc.close();
    }
}
