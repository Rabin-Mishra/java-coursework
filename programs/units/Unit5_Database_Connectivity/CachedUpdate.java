import java.sql.*;
import javax.sql.rowset.*;

// Work offline on a CachedRowSet, then send the changes back with acceptChanges()
public class CachedUpdate {
    public static void main(String[] args) throws Exception {
        CachedRowSet crs = RowSetProvider.newFactory().createCachedRowSet();
        crs.setUrl(DB.URL);  crs.setUsername(DB.USER);  crs.setPassword(DB.PASS);
        crs.setCommand("SELECT id, name, marks FROM student WHERE program = 'BE IT'");
        crs.setKeyColumns(new int[]{1});              // id identifies each row
        crs.execute();                                // connection is closed again
        System.out.println("Fetched " + crs.size() + " BE IT rows - now working offline");

        while (crs.next()) {                          // +2 grace marks, in memory only
            crs.updateInt("marks", crs.getInt("marks") + 2);
            crs.updateRow();
        }
        try (Connection con = DB.connect()) {
            con.setAutoCommit(false);
            crs.acceptChanges(con);                   // reconnect + write all changes
        }
        System.out.println("Changes written back.");

        try (Connection con = DB.connect(); Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT name, marks FROM student WHERE program = 'BE IT'")) {
            while (rs.next()) System.out.println("  " + rs.getString(1) + " " + rs.getInt(2));
        }
    }
}
