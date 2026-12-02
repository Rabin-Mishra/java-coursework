import java.sql.*;
import java.util.Scanner;

// Correct: PreparedStatement with ? placeholders
public class LoginSafe {
    public static void main(String[] args) throws SQLException {
        Scanner sc = new Scanner(System.in);
        System.out.print("Username: ");  String u = sc.nextLine();
        System.out.print("Password: ");  String p = sc.nextLine();

        String sql = "SELECT * FROM users"
                   + " WHERE username = ? AND password = ?";
        try (Connection con = DB.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, u);                // sent as DATA, never as SQL
            ps.setString(2, p);
            try (ResultSet rs = ps.executeQuery()) {
                System.out.println(rs.next() ? "Login OK as " + rs.getString("username")
                                             : "Login failed");
            }
        }
    }
}
