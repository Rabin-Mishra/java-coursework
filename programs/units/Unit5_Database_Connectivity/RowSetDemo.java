import javax.sql.rowset.*;

public class RowSetDemo {
    public static void main(String[] args) throws Exception {
        RowSetFactory f = RowSetProvider.newFactory();

        // 1. JdbcRowSet - connected, a scrollable "smart" ResultSet
        try (JdbcRowSet jrs = f.createJdbcRowSet()) {
            jrs.setUrl(DB.URL);
            jrs.setUsername(DB.USER);
            jrs.setPassword(DB.PASS);
            jrs.setCommand("SELECT name, marks FROM student"
                         + " WHERE marks > ?");
            jrs.setInt(1, 85);
            jrs.execute();                          // connects and runs
            while (jrs.next())
                System.out.println("Jdbc  : " + jrs.getString("name")
                                   + " " + jrs.getInt("marks"));
        }

        // 2. CachedRowSet - disconnected copy of the data
        try (CachedRowSet crs = f.createCachedRowSet()) {
            crs.setUrl(DB.URL);
            crs.setUsername(DB.USER);
            crs.setPassword(DB.PASS);
            crs.setCommand("SELECT name, marks FROM student");
            crs.execute();                          // fill, then disconnect
            System.out.println("Cached rows: " + crs.size());
            crs.last();
            System.out.println("Last  : " + crs.getString("name"));
        }
    }
}
