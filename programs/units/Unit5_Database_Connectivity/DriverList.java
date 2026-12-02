import java.sql.*;
import java.util.Collections;

// How DriverManager chooses a driver for a URL
public class DriverList {
    public static void main(String[] args) throws SQLException {
        System.out.println("Registered drivers (found automatically on the classpath):");
        for (Driver d : Collections.list(DriverManager.getDrivers()))
            System.out.println("  " + d.getClass().getName()
                               + "  v" + d.getMajorVersion() + "." + d.getMinorVersion());

        String[] urls = { "jdbc:mysql://localhost:3306/cosmos",
                          "jdbc:oracle:thin:@localhost:1521:XE",
                          "jdbc:postgresql://localhost:5432/cosmos" };
        for (String url : urls) {
            try {
                Driver d = DriverManager.getDriver(url);   // asks every driver: acceptsURL?
                System.out.println(url + "  ->  accepted");
            } catch (SQLException e) {
                System.out.println(url + "  ->  " + e.getMessage());
            }
        }
    }
}
