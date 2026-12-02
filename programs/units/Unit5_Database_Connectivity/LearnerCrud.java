import java.sql.*;

public class LearnerCrud {
    static final String URL = "jdbc:mysql://localhost:3306/cosmos";

    public static void main(String[] args) {
        try (Connection con = DriverManager.getConnection(URL, "student", "java123")) {
            createTable(con);
            create(con, "Anish", "Computer", 2023);                 // C
            create(con, "Barsha", "IT", 2024);
            read(con);                                              // R
            update(con, 1, "Software", 2023);                       // U
            delete(con, 2);                                         // D
            System.out.println("-- after update and delete --");
            read(con);
        } catch (SQLException e) {
            System.out.println("DB error: " + e.getMessage());
        }
    }

    static void createTable(Connection con) throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS learner ("
                   + " id INT PRIMARY KEY AUTO_INCREMENT,"
                   + " name VARCHAR(50) NOT NULL, faculty VARCHAR(30), batch INT)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.executeUpdate();
        }
    }

    static void create(Connection con, String name, String faculty, int batch)
            throws SQLException {
        String sql = "INSERT INTO learner(name, faculty, batch) VALUES (?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setString(2, faculty);
            ps.setInt(3, batch);
            System.out.println("Inserted " + ps.executeUpdate() + " row: " + name);
        }
    }

    static void read(Connection con) throws SQLException {
        String sql = "SELECT id, name, faculty, batch FROM learner ORDER BY id";
        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next())
                System.out.printf("%d %-8s %-10s %d%n", rs.getInt("id"),
                        rs.getString("name"), rs.getString("faculty"), rs.getInt("batch"));
        }
    }

    static void update(Connection con, int id, String faculty, int batch)
            throws SQLException {
        String sql = "UPDATE learner SET faculty = ?, batch = ? WHERE id = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, faculty);
            ps.setInt(2, batch);
            ps.setInt(3, id);
            System.out.println("Updated " + ps.executeUpdate() + " row");
        }
    }

    static void delete(Connection con, int id) throws SQLException {
        String sql = "DELETE FROM learner WHERE id = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            System.out.println("Deleted " + ps.executeUpdate() + " row");
        }
    }
}
