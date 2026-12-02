import java.sql.*;

// Reusable helper: every program calls DB.connect()
public class DB {
    static final String URL  = "jdbc:mysql://localhost:3306/cosmos";
    static final String USER = "student";
    // lab only - real apps read the password from an env variable / file
    static final String PASS = "java123";

    public static Connection connect() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
