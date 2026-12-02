import java.sql.*;

// Insert and delete rows through an updatable ResultSet
public class InsertRowDemo {
    public static void main(String[] args) throws SQLException {
        try (Connection con = DB.connect();
             Statement st = con.createStatement(
                 ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
             ResultSet rs = st.executeQuery(
                 "SELECT id, name, program, marks FROM student")) {

            rs.moveToInsertRow();                 // special "insert row" buffer
            rs.updateString("name", "Dipesh");
            rs.updateString("program", "BE IT");
            rs.updateInt("marks", 72);
            rs.insertRow();                       // sent to the database
            rs.moveToCurrentRow();
            System.out.println("Inserted Dipesh");

            rs.absolute(3);                       // Chiran
            System.out.println("Deleting " + rs.getString("name"));
            rs.deleteRow();
        }
        try (Connection con = DB.connect();       // check with a fresh query
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT id, name, marks FROM student")) {
            while (rs.next())
                System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getInt(3));
        }
    }
}
