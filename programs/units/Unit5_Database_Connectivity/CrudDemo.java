import java.sql.*;

// DML: INSERT, UPDATE, DELETE, SELECT with PreparedStatement
public class CrudDemo {
    public static void main(String[] args) throws SQLException {
        try (Connection con = DB.connect()) {
            insert(con, "Dipesh", "BE IT", 72);
            update(con, "Dipesh", 88);
            delete(con, "Chiran");
            show(con);
        }
    }

    static void insert(Connection con, String n, String p, int m)
            throws SQLException {
        String sql = "INSERT INTO student(name, program, marks)"
                   + " VALUES (?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, n);
            ps.setString(2, p);
            ps.setInt(3, m);
            System.out.println("Inserted: " + ps.executeUpdate());
        }
    }

    static void update(Connection con, String n, int m)
            throws SQLException {
        String sql = "UPDATE student SET marks = ?"
                   + " WHERE name = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, m);  ps.setString(2, n);
            System.out.println("Updated : " + ps.executeUpdate());
        }
    }

    static void delete(Connection con, String n)
            throws SQLException {
        String sql = "DELETE FROM student WHERE name = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, n);
            System.out.println("Deleted : " + ps.executeUpdate());
        }
    }

    static void show(Connection con) throws SQLException {
        try (Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(
                 "SELECT name, marks FROM student"
               + " ORDER BY marks DESC")) {
            while (rs.next())
                System.out.println(rs.getString(1) + " - "
                                   + rs.getInt(2));
        }
    }
}
