import java.sql.*;

// Stored procedure call escape: {call name(?, ?)}
public class CallDemo {
    public static void main(String[] args) throws SQLException {
        try (Connection con = DB.connect();
             CallableStatement cs =
                 con.prepareCall("{call getTopper(?, ?)}")) {
            cs.setString(1, "BE IT");                   // IN
            cs.registerOutParameter(2, Types.VARCHAR);  // OUT
            cs.execute();
            System.out.println("BE IT topper: " + cs.getString(2));
        }
    }
}
