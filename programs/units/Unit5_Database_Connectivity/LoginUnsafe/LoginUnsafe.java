import java.sql.*;
import java.util.Scanner;

// DO NOT do this: string concatenation -> SQL injection
public class LoginUnsafe {
    public static void main(String[] args) throws SQLException {
        Scanner sc = new Scanner(System.in);
        System.out.print("Username: ");  String u = sc.nextLine();
        System.out.print("Password: ");  String p = sc.nextLine();

        String sql = "SELECT * FROM users WHERE username = '" + u
                   + "' AND password = '" + p + "'";
        System.out.println("SQL sent: " + sql);

        try (Connection con = DB.connect();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            System.out.println(rs.next() ? "Login OK as " + rs.getString("username")
                                         : "Login failed");
        }
    }
}
