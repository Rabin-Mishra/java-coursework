import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

// JDBC CRUD: Create, Read, Update, Delete with PreparedStatement
public class StudentCrud {
    static final String URL  = "jdbc:mysql://localhost:3306/college";
    static final String USER = "student";
    static final String PASS = "java123";   // lab only: never hard-code real passwords

    public static void main(String[] args) {
        try (Connection con = DriverManager.getConnection(URL, USER, PASS)) {
            System.out.println("Connected to " + con.getMetaData().getDatabaseProductName());
            insert(con, "Aarav", "BE IT", 78);
            insert(con, "Bina", "BE Computer", 91);
            updateMarks(con, "Aarav", 85);
            delete(con, "Bina");
            showAll(con);
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    static void insert(Connection con, String name, String program, int marks) throws SQLException {
        String sql = "INSERT INTO student (name, program, marks) VALUES (?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setString(2, program);
            ps.setInt(3, marks);
            System.out.println("Inserted " + ps.executeUpdate() + " row: " + name);
        }
    }

    static void updateMarks(Connection con, String name, int marks) throws SQLException {
        try (PreparedStatement ps = con.prepareStatement(
                "UPDATE student SET marks = ? WHERE name = ?")) {
            ps.setInt(1, marks);
            ps.setString(2, name);
            System.out.println("Updated " + ps.executeUpdate() + " row(s)");
        }
    }

    static void delete(Connection con, String name) throws SQLException {
        try (PreparedStatement ps = con.prepareStatement("DELETE FROM student WHERE name = ?")) {
            ps.setString(1, name);
            System.out.println("Deleted " + ps.executeUpdate() + " row(s)");
        }
    }

    static void showAll(Connection con) throws SQLException {
        String sql = "SELECT id, name, program, marks FROM student ORDER BY id";
        try (Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            System.out.println("ID  Name     Program      Marks");
            while (rs.next()) {                                   // move to the next row
                System.out.printf("%-3d %-8s %-12s %d%n", rs.getInt("id"),
                        rs.getString("name"), rs.getString("program"), rs.getInt("marks"));
            }
        }
    }
}
