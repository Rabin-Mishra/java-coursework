import java.sql.*;

// Different mistakes -> different SQLException subclasses, states and codes
public class ExceptionTypes {
    static void tryIt(Statement st, String sql) {
        try {
            st.execute(sql);
            SQLWarning w = st.getWarnings();              // non-fatal problems
            System.out.println("OK  " + sql);
            for (; w != null; w = w.getNextWarning())
                System.out.println("    SQLWarning " + w.getErrorCode() + ": " + w.getMessage());
        } catch (SQLException e) {
            System.out.println("ERR " + sql);
            System.out.println("    " + e.getClass().getSimpleName()
                + "  state=" + e.getSQLState() + "  code=" + e.getErrorCode());
        }
    }
    public static void main(String[] args) throws SQLException {
        try (Connection con = DB.connect(); Statement st = con.createStatement()) {
            tryIt(st, "SELEC * FROM student");                              // syntax
            tryIt(st, "INSERT INTO student(id, name) VALUES (1, 'Copy')");  // duplicate key
            tryIt(st, "INSERT INTO student(name) VALUES (NULL)");           // NOT NULL
            tryIt(st, "SELECT 10 / 0");                                     // warning only
        }
    }
}
