package sportsync;
import java.sql.*;

public class DBConnection {
    public static Connection connect() throws SQLException {
        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/sportsync_db", "root", "");
    }
}
