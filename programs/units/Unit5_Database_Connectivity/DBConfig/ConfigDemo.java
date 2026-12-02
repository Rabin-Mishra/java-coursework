import java.sql.*;

public class ConfigDemo {
    public static void main(String[] args) throws Exception {
        try (Connection con = DBConfig.connect()) {
            System.out.println("Connected using db.properties");
            System.out.println("Database: " + con.getCatalog());
        }
    }
}
