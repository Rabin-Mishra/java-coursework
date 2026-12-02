import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

// Reads db.properties once and hands out connections
public final class DBConnection {
    private static final Properties CONFIG = new Properties();

    static {
        try (Reader r = Files.newBufferedReader(Path.of("db.properties"))) {
            CONFIG.load(r);
        } catch (IOException e) {
            throw new IllegalStateException(
                    "db.properties not found in " + Path.of("").toAbsolutePath(), e);
        }
    }

    private DBConnection() { }

    public static Connection get() throws SQLException {
        return DriverManager.getConnection(CONFIG.getProperty("url"),
                CONFIG.getProperty("user"), CONFIG.getProperty("password"));
    }
}
