import java.sql.*;

public class ConnectDemo {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/cosmos";
        try (Connection con = DriverManager.getConnection(
                 url, "student", "java123")) {               // 1. connect
            DatabaseMetaData md = con.getMetaData();         // 2. info
            System.out.println("Connected!");
            System.out.println("DB     : "
                + md.getDatabaseProductName() + " "
                + md.getDatabaseProductVersion());
            System.out.println("Driver : " + md.getDriverName()
                               + " " + md.getDriverVersion());
            System.out.println("JDBC   : " + md.getJDBCMajorVersion()
                               + "." + md.getJDBCMinorVersion());
            System.out.println("User   : " + md.getUserName());
        } catch (SQLException e) {                           // 3. errors
            System.out.println("Failed: " + e.getMessage());
        }
    }                                                        // auto-close
}
