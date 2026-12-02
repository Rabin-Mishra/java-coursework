import java.sql.*;

public class ScrollDemo {
    public static void main(String[] args) throws SQLException {
        try (Connection con = DB.connect();
             Statement st = con.createStatement(
                 ResultSet.TYPE_SCROLL_INSENSITIVE,    // can move freely
                 ResultSet.CONCUR_UPDATABLE);          // can edit rows
             ResultSet rs = st.executeQuery(
                 "SELECT id, name, marks FROM student")) {

            rs.last();
            System.out.println("Last : " + rs.getString("name")
                               + " (row " + rs.getRow() + ")");
            rs.first();
            System.out.println("First: " + rs.getString("name"));
            rs.absolute(2);
            System.out.println("Row 2: " + rs.getString("name")
                               + ", marks " + rs.getInt("marks"));
            rs.relative(-1);
            System.out.println("relative(-1): " + rs.getString("name"));
            rs.afterLast();
            System.out.print("Backwards:");
            while (rs.previous())
                System.out.print(" " + rs.getString("name"));
            System.out.println();

            rs.absolute(2);
            rs.updateInt("marks", 95);                 // edit through ResultSet
            rs.updateRow();
            System.out.println("Updated row 2 marks to 95");
        }
    }
}
