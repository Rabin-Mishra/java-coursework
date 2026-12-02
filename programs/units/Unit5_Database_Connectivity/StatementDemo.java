import java.sql.*;

public class StatementDemo {
    public static void main(String[] args) throws SQLException {
        try (Connection con = DB.connect();
             Statement st = con.createStatement()) {

            // executeUpdate: INSERT/UPDATE/DELETE/DDL -> row count
            int n = st.executeUpdate("INSERT INTO student"
                + "(name, program, marks) VALUES"
                + "('Aarav','BE IT',78), ('Bina','BE Computer',91),"
                + "('Chiran','BE Software',64)");
            System.out.println(n + " rows inserted");

            // executeQuery: SELECT -> ResultSet
            ResultSet rs = st.executeQuery(
                "SELECT COUNT(*) FROM student");
            rs.next();
            System.out.println("Total students: " + rs.getInt(1));

            // execute: any SQL -> true if it returned a ResultSet
            boolean isQuery = st.execute("SELECT * FROM student");
            System.out.println("Returned a ResultSet? " + isQuery);
            boolean isQuery2 = st.execute("UPDATE student SET marks = marks + 1 WHERE id = 0");
            System.out.println("UPDATE returned a ResultSet? " + isQuery2
                               + ", rows changed = " + st.getUpdateCount());
        }
    }
}
