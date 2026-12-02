import java.sql.*;

// Stored FUNCTION call escape: {? = call name(?)}
public class FunctionCall {
    public static void main(String[] args) throws SQLException {
        try (Connection con = DB.connect();
             CallableStatement cs = con.prepareCall("{? = call grade(?)}");
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT name, marks FROM student")) {
            while (rs.next()) {
                cs.registerOutParameter(1, Types.CHAR);     // return value = parameter 1
                cs.setInt(2, rs.getInt("marks"));           // IN
                cs.execute();
                System.out.printf("%-7s %3d  %s%n", rs.getString("name"),
                                  rs.getInt("marks"), cs.getString(1).trim());
            }
        }
    }
}
