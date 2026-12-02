import java.sql.*;

// Many inserts in one round trip
public class BatchDemo {
    public static void main(String[] args) throws SQLException {
        String[][] data = { {"Eka", "BE IT", "81"},
                            {"Ganesh", "BE Computer", "69"},
                            {"Hima", "BE Software", "90"} };
        String sql = "INSERT INTO student(name, program, marks)"
                   + " VALUES (?, ?, ?)";
        try (Connection con = DB.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {
            for (String[] r : data) {
                ps.setString(1, r[0]);
                ps.setString(2, r[1]);
                ps.setInt(3, Integer.parseInt(r[2]));
                ps.addBatch();                       // queue it
            }
            int[] counts = ps.executeBatch();        // send all at once
            System.out.println(counts.length + " rows in one batch");
            System.out.println("update counts = " + java.util.Arrays.toString(counts));
        }
    }
}
