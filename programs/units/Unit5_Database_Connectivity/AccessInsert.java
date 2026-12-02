import java.sql.*;

public class AccessInsert {
    public static void main(String[] args) {
        // path of the Access file; forward slashes work on Windows too
        String url = "jdbc:ucanaccess://C:/data/college.accdb";
        try (Connection con = DriverManager.getConnection(url);      // no user/password
             PreparedStatement ps = con.prepareStatement(
                     "INSERT INTO student(id, name, roll) VALUES (?, ?, ?)")) {
            ps.setInt(1, 101);
            ps.setString(2, "Prabin");
            ps.setInt(3, 15);
            System.out.println(ps.executeUpdate() + " row inserted into Access");
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
