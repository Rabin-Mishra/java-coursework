import java.sql.*;

// Try a connection with the URL, user and password given on the command line
public class ConnectTest {
    public static void main(String[] args) {
        try (Connection con = DriverManager.getConnection(args[0], args[1], args[2])) {
            System.out.println("Connected to " + con.getCatalog());
        } catch (SQLException e) {
            System.out.println(e.getClass().getSimpleName() + ": " + e.getMessage());
            System.out.println("SQLState = " + e.getSQLState());
        }
    }
}
