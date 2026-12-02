import java.sql.*;

// Stored procedure call escape: {call name(?, ?)}
public class CallDemo {
    public static void main(String[] args) throws SQLException {
        try (Connection con = DB.connect();
             CallableStatement cs =
                 con.prepareCall("{call getTopper(?, ?)}")) {
            for (String prog : new String[]{"BE IT", "BE Computer", "BE Software"}) {
                cs.setString(1, prog);                       // IN
                cs.registerOutParameter(2, Types.VARCHAR);   // OUT
                cs.execute();
                System.out.println(prog + " topper: " + cs.getString(2));
            }
        }
    }
}
