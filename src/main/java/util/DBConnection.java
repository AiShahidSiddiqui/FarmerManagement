package util;
import java.sql.*;

public class DBConnection {
    public static Connection getConn() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/farmerdb?useSSL=false&serverTimezone=UTC",
                    "root",
                    "shahid10"
            );
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
