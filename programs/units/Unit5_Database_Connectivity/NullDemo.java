import java.sql.*;

// getInt() returns 0 for SQL NULL - use wasNull() to tell the difference
public class NullDemo {
    public static void main(String[] args) throws SQLException {
        try (Connection con = DB.connect();
             Statement st = con.createStatement()) {
            st.executeUpdate("INSERT INTO student(name, program) VALUES ('Nabin', 'BE IT')");
            ResultSet rs = st.executeQuery("SELECT name, marks, email FROM student");
            while (rs.next()) {
                int m = rs.getInt("marks");
                String marks = rs.wasNull() ? "NULL (not entered)" : String.valueOf(m);
                String email = rs.getString("email");        // null for SQL NULL
                System.out.printf("%-7s marks=%-19s email=%s%n", rs.getString("name"), marks, email);
            }
        }
    }
}
