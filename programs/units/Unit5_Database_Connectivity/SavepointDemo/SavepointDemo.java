import java.sql.*;

public class SavepointDemo {
    public static void main(String[] args) throws SQLException {
        try (Connection con = DB.connect();
             Statement st = con.createStatement()) {
            con.setAutoCommit(false);
            st.executeUpdate("INSERT INTO student(name, marks)"
                           + " VALUES ('Isha', 70)");
            Savepoint sp = con.setSavepoint("afterIsha");    // mark
            st.executeUpdate("INSERT INTO student(name, marks)"
                           + " VALUES ('Jiban', 40)");
            con.rollback(sp);                                // undo only Jiban
            con.commit();                                    // Isha is saved
            System.out.println("Isha kept, Jiban rolled back");
        }
    }
}
