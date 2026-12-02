import java.sql.*;

// JDBC escape syntax { ... } - the driver translates it
public class EscapeDemo {
    public static void main(String[] args) throws SQLException {
        try (Connection con = DB.connect();
             Statement st = con.createStatement()) {

            // 1. scalar function escape
            ResultSet rs = st.executeQuery(
                "SELECT {fn UCASE(name)}, {fn LENGTH(name)}"
              + " FROM student WHERE id = 1");
            if (rs.next())
                System.out.println(rs.getString(1) + " "
                                   + rs.getInt(2));

            // 2. date literal escape
            rs = st.executeQuery(
                "SELECT {fn DAYNAME({d '2026-11-23'})}");
            rs.next();
            System.out.println("23 Nov 2026 is a " + rs.getString(1));

            // 3. LIKE escape: find names containing a real '%'
            rs = st.executeQuery("SELECT COUNT(*) FROM student"
                + " WHERE name LIKE '%!%%' {escape '!'}");
            rs.next();
            System.out.println("Names with %: " + rs.getInt(1));

            // 4. outer join escape
            rs = st.executeQuery("SELECT COUNT(*) FROM {oj student s"
                + " LEFT OUTER JOIN account a ON s.id = a.id}");
            rs.next();
            System.out.println("Outer join rows: " + rs.getInt(1));
        }
    }
}
