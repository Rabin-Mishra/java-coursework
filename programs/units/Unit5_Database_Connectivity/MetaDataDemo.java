import java.sql.*;

// DatabaseMetaData (about the database) and ResultSetMetaData (about a result)
public class MetaDataDemo {
    public static void main(String[] args) throws SQLException {
        try (Connection con = DB.connect()) {
            DatabaseMetaData db = con.getMetaData();
            System.out.println("Tables in " + con.getCatalog() + ":");
            try (ResultSet t = db.getTables(con.getCatalog(), null, "%", new String[]{"TABLE"})) {
                while (t.next()) System.out.println("  " + t.getString("TABLE_NAME"));
            }
            System.out.println("Supports transactions? " + db.supportsTransactions());
            System.out.println("Supports batch updates? " + db.supportsBatchUpdates());

            try (Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery("SELECT * FROM student")) {
                ResultSetMetaData md = rs.getMetaData();
                System.out.println("Columns of student: " + md.getColumnCount());
                for (int i = 1; i <= md.getColumnCount(); i++)
                    System.out.printf("  %-8s %-8s size=%-3d nullable=%s%n",
                        md.getColumnName(i), md.getColumnTypeName(i), md.getPrecision(i),
                        md.isNullable(i) == ResultSetMetaData.columnNullable ? "yes" : "no");
            }
        }
    }
}
