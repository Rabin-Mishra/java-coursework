import java.sql.*;

public class JdbcSteps {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/cosmos";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");          // 1. load driver (optional)
            try (Connection con = DriverManager.getConnection(   // 2. connect
                         url, "student", "java123");
                 Statement st = con.createStatement();           // 3. statement
                 ResultSet rs = st.executeQuery(                 // 4. execute
                         "SELECT name, marks FROM student")) {
                while (rs.next())                                // 5. process
                    System.out.println(rs.getString("name") + " " + rs.getInt("marks"));
            }                                                    // 6. close (automatic)
        } catch (ClassNotFoundException e) {
            System.out.println("Driver jar not on classpath");
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}
