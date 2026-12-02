import java.sql.*;

public class ExceptionDemo {
    public static void main(String[] args) {
        try (Connection con = DB.connect();
             Statement st = con.createStatement()) {
            st.executeQuery("SELECT * FROM studnt");        // typo!
        } catch (SQLException e) {
            System.out.println("Message   : " + e.getMessage());
            System.out.println("SQLState  : " + e.getSQLState());
            System.out.println("ErrorCode : " + e.getErrorCode());
            for (SQLException n = e.getNextException(); n != null;
                 n = n.getNextException())
                System.out.println("Next      : " + n.getMessage());
        }
    }
}
