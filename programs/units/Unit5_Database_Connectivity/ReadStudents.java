import java.sql.*;

public class ReadStudents {
    public static void main(String[] args) {
        String sql = "SELECT id, name, program, marks FROM student"
                   + " WHERE marks >= ? ORDER BY marks DESC";
        try (Connection con = DriverManager.getConnection(
                     "jdbc:mysql://localhost:3306/cosmos", "student", "java123");
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, 60);                                  // condition value
            try (ResultSet rs = ps.executeQuery()) {
                System.out.printf("%-4s %-10s %-12s %s%n",
                                  "ID", "Name", "Program", "Marks");
                int count = 0;
                while (rs.next()) {                            // one row per loop
                    System.out.printf("%-4d %-10s %-12s %d%n", rs.getInt("id"),
                            rs.getString("name"), rs.getString("program"),
                            rs.getInt("marks"));
                    count++;
                }
                System.out.println(count + " student(s) found");
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
