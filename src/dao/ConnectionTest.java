package dao;

import util.DBConnection;
import util.PropertyUtil;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class ConnectionTest {
    public static void main(String[] args) throws Exception {
        System.out.println("URL: " + PropertyUtil.getPropertyString().replaceAll("password=.*?&", "password=***&"));
        Connection c = DBConnection.getConnection();
        try (Statement s = c.createStatement();
             ResultSet rs = s.executeQuery("SELECT COUNT(*) FROM Employee")) {
            rs.next();
            System.out.println("Employee rows: " + rs.getInt(1));
        }
        DBConnection.closeConnection();
    }
}