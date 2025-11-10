// DB.java
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DB {
    private static final String URL  = "jdbc:mysql://mariadb-83979-0.cloudclusters.net:16652/sakila";
    private static final String USER = "csc222";
    private static final String PASS = "csc222@3600";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
