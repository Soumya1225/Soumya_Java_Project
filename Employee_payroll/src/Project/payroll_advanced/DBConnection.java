package Project.payroll_advanced;
import java.sql.*;
public class DBConnection {
    public static Connection getConnection() {
        try {
            return DriverManager.getConnection("jdbc:sqlite:payroll.db");
        } catch (Exception e) { e.printStackTrace(); }
        return null;
    }
}