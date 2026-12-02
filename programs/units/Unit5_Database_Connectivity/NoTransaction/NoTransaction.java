import java.sql.*;

// The same transfer WITHOUT a transaction (auto-commit stays true)
public class NoTransaction {
    public static void main(String[] args) throws SQLException {
        try (Connection con = DB.connect();
             PreparedStatement ps = con.prepareStatement(
                 "UPDATE account SET balance = balance + ? WHERE id = ?")) {
            try {
                ps.setDouble(1, -1000); ps.setInt(2, 1);
                ps.executeUpdate();                    // committed immediately!
                throw new SQLException("Power failure!");
            } catch (SQLException e) {
                System.out.println("Failed: " + e.getMessage());
            }
            TransactionDemo.printBalances(con);
        }
    }
}
