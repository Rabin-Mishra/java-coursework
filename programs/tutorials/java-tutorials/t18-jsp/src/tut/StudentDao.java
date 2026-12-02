package tut;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

// Data Access Object: ALL SQL lives here, not in the JSP
public class StudentDao {
    private static final String URL = "jdbc:mysql://localhost:3306/college";

    static {   // in a web app the driver jar is in WEB-INF/lib: load it explicitly
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new IllegalStateException("Copy mysql-connector-j jar into WEB-INF/lib", e);
        }
    }

    private Connection connect() throws SQLException {
        return DriverManager.getConnection(URL, "student", "java123");
    }

    public List<Student> findAll() throws SQLException {
        List<Student> list = new ArrayList<>();
        try (Connection con = connect();
             PreparedStatement ps = con.prepareStatement(
                     "SELECT id, name, program, marks FROM student ORDER BY id");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Student(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getInt(4)));
            }
        }
        return list;
    }

    public void add(String name, String program, int marks) throws SQLException {
        try (Connection con = connect();
             PreparedStatement ps = con.prepareStatement(
                     "INSERT INTO student (name, program, marks) VALUES (?, ?, ?)")) {
            ps.setString(1, name);
            ps.setString(2, program);
            ps.setInt(3, marks);
            ps.executeUpdate();
        }
    }
}
