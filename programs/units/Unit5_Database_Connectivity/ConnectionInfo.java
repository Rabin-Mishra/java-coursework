import java.sql.*;

// Useful Connection methods and their default values
public class ConnectionInfo {
    public static void main(String[] args) throws SQLException {
        try (Connection con = DB.connect()) {
            System.out.println("isValid(2)      : " + con.isValid(2));
            System.out.println("getCatalog()    : " + con.getCatalog());
            System.out.println("getAutoCommit() : " + con.getAutoCommit());
            System.out.println("isReadOnly()    : " + con.isReadOnly());
            int lvl = con.getTransactionIsolation();
            String name = switch (lvl) {
                case Connection.TRANSACTION_READ_UNCOMMITTED -> "READ_UNCOMMITTED";
                case Connection.TRANSACTION_READ_COMMITTED   -> "READ_COMMITTED";
                case Connection.TRANSACTION_REPEATABLE_READ  -> "REPEATABLE_READ";
                case Connection.TRANSACTION_SERIALIZABLE     -> "SERIALIZABLE";
                default -> "NONE";
            };
            System.out.println("isolation level : " + lvl + " (" + name + ")");
            con.close();
            System.out.println("after close()   : isClosed() = " + con.isClosed());
        }
    }
}
