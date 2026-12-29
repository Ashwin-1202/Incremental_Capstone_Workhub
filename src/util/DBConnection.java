package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBConnection {

    private static Connection connection;

    public static Connection getConnection() {
        if (connection == null) {
            try {
                Properties props = PropertyUtil.getProperties();
                connection = DriverManager.getConnection(
                        PropertyUtil.getPropertyString(),           // URL (no credentials)
                        props.getProperty("username"),              // user  → separate param
                        props.getProperty("password")               // pass  → separate param
                );
                System.out.println("[DB] Connected to WorkHubDB");
            } catch (SQLException e) {
                throw new RuntimeException("Database connection failed: " + e.getMessage(), e);
            }
        }
        return connection;
    }

    public static void closeConnection() {
        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException e) {
                System.err.println("Error closing connection: " + e.getMessage());
            } finally {
                connection = null;
            }
        }
    }
}