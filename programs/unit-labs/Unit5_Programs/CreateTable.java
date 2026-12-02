import java.sql.*;

// DDL: CREATE / ALTER / DROP
public class CreateTable {
    public static void main(String[] args) throws SQLException {
        try (Connection con = DB.connect();
             Statement st = con.createStatement()) {
            st.executeUpdate("DROP TABLE IF EXISTS student");
            st.executeUpdate(
                "CREATE TABLE student ("
              + " id INT PRIMARY KEY AUTO_INCREMENT,"
              + " name VARCHAR(50) NOT NULL,"
              + " program VARCHAR(20),"
              + " marks INT)");
            st.executeUpdate(
                "ALTER TABLE student ADD email VARCHAR(60)");
            System.out.println("Table student created.");
        }
    }
}
