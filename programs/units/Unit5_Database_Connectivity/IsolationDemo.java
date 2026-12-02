import java.sql.*;

// Dirty read: can one connection see another's UNCOMMITTED change?
public class IsolationDemo {
    static double read(Connection c) throws SQLException {
        try (Statement st = c.createStatement();
             ResultSet rs = st.executeQuery("SELECT balance FROM account WHERE id = 1")) {
            rs.next();
            return rs.getDouble(1);
        }
    }
    public static void main(String[] args) throws SQLException {
        try (Connection writer = DB.connect();
             Connection r1 = DB.connect();
             Connection r2 = DB.connect()) {
            r1.setTransactionIsolation(Connection.TRANSACTION_READ_UNCOMMITTED);
            r2.setTransactionIsolation(Connection.TRANSACTION_READ_COMMITTED);

            writer.setAutoCommit(false);
            try (Statement st = writer.createStatement()) {
                st.executeUpdate("UPDATE account SET balance = 0 WHERE id = 1"); // not committed
            }
            System.out.println("Writer set Ram's balance to 0 but has NOT committed");
            System.out.println("READ_UNCOMMITTED reader sees: " + read(r1) + "   <- dirty read");
            System.out.println("READ_COMMITTED   reader sees: " + read(r2));

            writer.rollback();
            System.out.println("Writer rolled back");
            System.out.println("READ_UNCOMMITTED reader sees: " + read(r1));
        }
    }
}
