import java.io.FileInputStream;
import java.sql.*;
import java.util.Properties;

// Connection settings come from a file, not from the source code
public class DBConfig {
    public static Connection connect() throws Exception {
        Properties p = new Properties();
        try (FileInputStream in = new FileInputStream("db.properties")) {
            p.load(in);                                   // read key=value pairs
        }
        return DriverManager.getConnection(p.getProperty("db.url"),
                p.getProperty("db.user"), p.getProperty("db.password"));
    }
}
