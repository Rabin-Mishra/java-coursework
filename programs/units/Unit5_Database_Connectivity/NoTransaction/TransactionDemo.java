import java.sql.*;

// Transfer money: both updates succeed, or neither does
public class TransactionDemo {
    public static void main(String[] args) throws SQLException {
        try (Connection con = DB.connect()) {
            con.setAutoCommit(false);                      // 1. begin
            try (PreparedStatement ps = con.prepareStatement(
                    "UPDATE account SET balance = balance + ?"
                  + " WHERE id = ?")) {
                // debit Ram
                ps.setDouble(1, -1000); ps.setInt(2, 1);
                ps.executeUpdate();

                if (args.length > 0)                       // simulate a crash
                    throw new SQLException("Power failure!");

                // credit Sita
                ps.setDouble(1, 1000);  ps.setInt(2, 2);
                ps.executeUpdate();

                con.commit();                              // 2. save
                System.out.println("Transfer committed");
            } catch (SQLException e) {
                con.rollback();                            // 3. undo
                System.out.println("Rolled back: "
                                   + e.getMessage());
            }
            printBalances(con);
        }
    }

    static void printBalances(Connection con)
            throws SQLException {
        try (Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(
                 "SELECT * FROM account")) {
            while (rs.next())
                System.out.println(rs.getString("holder") + " : "
                                   + rs.getDouble("balance"));
        }
    }
}
