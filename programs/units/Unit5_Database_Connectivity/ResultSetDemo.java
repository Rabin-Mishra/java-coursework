import java.sql.*;

public class ResultSetDemo {
    public static void main(String[] args) throws SQLException {
        String sql = "SELECT id, name, program, marks FROM student";
        try (Connection con = DB.connect();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            ResultSetMetaData md = rs.getMetaData();
            for (int i = 1; i <= md.getColumnCount(); i++)
                System.out.printf("%-12s", md.getColumnName(i));
            System.out.println();

            while (rs.next()) {                     // move cursor
                System.out.printf("%-12d%-12s%-12s%-12d%n",
                    rs.getInt("id"),                // by column name
                    rs.getString(2),                // by column index
                    rs.getString("program"),
                    rs.getInt("marks"));
            }
        }
    }
}
