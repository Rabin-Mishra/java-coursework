import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

// Data Access Object: every SQL statement of the app lives in this class
public class StudentDao {

    public int add(Student s) throws SQLException {                                  // CREATE
        String sql = "INSERT INTO student (roll, name, program, semester, marks)"
                   + " VALUES (?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.get();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, s.roll());
            ps.setString(2, s.name());
            ps.setString(3, s.program());
            ps.setInt(4, s.semester());
            ps.setInt(5, s.marks());
            return ps.executeUpdate();
        }
    }

    public List<Student> findAll() throws SQLException {                             // READ
        return query("SELECT * FROM student ORDER BY id", null);
    }

    public List<Student> searchByName(String part) throws SQLException {            // READ (filter)
        return query("SELECT * FROM student WHERE name LIKE ? ORDER BY name", "%" + part + "%");
    }

    public Optional<Student> findByRoll(String roll) throws SQLException {
        return query("SELECT * FROM student WHERE roll = ?", roll).stream().findFirst();
    }

    public int updateMarks(String roll, int marks) throws SQLException {             // UPDATE
        try (Connection con = DBConnection.get();
             PreparedStatement ps = con.prepareStatement(
                     "UPDATE student SET marks = ? WHERE roll = ?")) {
            ps.setInt(1, marks);
            ps.setString(2, roll);
            return ps.executeUpdate();                       // 0 = no such roll
        }
    }

    public int delete(String roll) throws SQLException {                             // DELETE
        try (Connection con = DBConnection.get();
             PreparedStatement ps = con.prepareStatement("DELETE FROM student WHERE roll = ?")) {
            ps.setString(1, roll);
            return ps.executeUpdate();
        }
    }

    // TRANSACTION: promote every student of a semester - all rows change, or none do
    public int promote(int semester) throws SQLException {
        try (Connection con = DBConnection.get()) {
            con.setAutoCommit(false);
            try (PreparedStatement ps = con.prepareStatement(
                    "UPDATE student SET semester = semester + 1 WHERE semester = ?")) {
                ps.setInt(1, semester);
                int rows = ps.executeUpdate();
                con.commit();
                return rows;
            } catch (SQLException e) {
                con.rollback();                              // undo the partial work
                throw e;
            }
        }
    }

    private List<Student> query(String sql, String param) throws SQLException {
        List<Student> list = new ArrayList<>();
        try (Connection con = DBConnection.get();
             PreparedStatement ps = con.prepareStatement(sql)) {
            if (param != null) ps.setString(1, param);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Student(rs.getInt("id"), rs.getString("roll"),
                            rs.getString("name"),
                            rs.getString("program"), rs.getInt("semester"), rs.getInt("marks")));
                }
            }
        }
        return list;
    }
}
