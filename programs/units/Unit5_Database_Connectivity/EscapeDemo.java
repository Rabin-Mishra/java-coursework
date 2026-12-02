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

            // 3. timestamp literal escape
            rs = st.executeQuery(
                "SELECT {fn TIMESTAMPADD(SQL_TSI_HOUR, 3, {ts '2026-11-23 09:30:00'})}");
            rs.next();
            System.out.println("3 hours after class: " + rs.getString(1));

            // 4. LIKE escape: find names containing a real '%'
            st.executeUpdate("INSERT INTO student(name, marks) VALUES ('100%Ram', 50)");
            rs = st.executeQuery("SELECT name FROM student"
                + " WHERE name LIKE '%!%%' {escape '!'}");
            while (rs.next())
                System.out.println("Name with %: " + rs.getString(1));

            // 5. outer join escape
            rs = st.executeQuery("SELECT COUNT(*) FROM {oj student s"
                + " LEFT OUTER JOIN account a ON s.id = a.id}");
            rs.next();
            System.out.println("Outer join rows: " + rs.getInt(1));

            // what the driver really sends to MySQL
            System.out.println("nativeSQL: " + con.nativeSQL(
                "SELECT {fn UCASE(name)} FROM t WHERE d = {d '2026-11-23'}"));
        }
    }
}
