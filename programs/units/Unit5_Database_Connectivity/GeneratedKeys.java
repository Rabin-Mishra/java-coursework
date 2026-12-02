import java.sql.*;

// Get the AUTO_INCREMENT id that the database gave to a new row
public class GeneratedKeys {
    public static void main(String[] args) throws SQLException {
        String sql = "INSERT INTO student(name, program, marks) VALUES (?, ?, ?)";
        try (Connection con = DB.connect();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, "Laxmi");
            ps.setString(2, "BE Software");
            ps.setInt(3, 84);
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                keys.next();
                System.out.println("Laxmi saved with id " + keys.getInt(1));
            }
        }
    }
}
