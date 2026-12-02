import java.sql.*;

// Lab 5: time 2000 inserts - one by one, as a batch, and as a rewritten batch
public class BatchSpeed {
    static final String SQL = "INSERT INTO student(name, program, marks) VALUES (?, 'BE IT', ?)";

    static long run(Connection con, boolean batch) throws SQLException {
        con.setAutoCommit(false);                       // one transaction each time
        long t0 = System.nanoTime();
        try (PreparedStatement ps = con.prepareStatement(SQL)) {
            for (int i = 1; i <= 2000; i++) {
                ps.setString(1, "S" + i);
                ps.setInt(2, i % 100);
                if (batch) ps.addBatch(); else ps.executeUpdate();
            }
            if (batch) ps.executeBatch();
        }
        con.commit();
        return (System.nanoTime() - t0) / 1_000_000;
    }

    public static void main(String[] args) throws SQLException {
        try (Connection con = DB.connect()) {
            System.out.printf("One by one          : %4d ms%n", run(con, false));
            System.out.printf("Batch               : %4d ms%n", run(con, true));
        }
        try (Connection con = DriverManager.getConnection(
                DB.URL + "?rewriteBatchedStatements=true", DB.USER, DB.PASS)) {
            System.out.printf("Batch + rewrite=true: %4d ms%n", run(con, true));
        }
    }
}
