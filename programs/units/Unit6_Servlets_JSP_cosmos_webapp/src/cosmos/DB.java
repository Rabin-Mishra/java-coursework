package cosmos;

import java.sql.*;

// Same helper as Unit 5, adapted for a web application
public class DB {
    static final String URL  = "jdbc:mysql://localhost:3306/cosmos";
    static final String USER = "student";
    static final String PASS = "java123";              // lab only

    static {   // a driver inside WEB-INF/lib must be loaded explicitly
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new ExceptionInInitializerError(
                "Copy mysql-connector-j jar into WEB-INF/lib");
        }
    }

    public static Connection connect() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
