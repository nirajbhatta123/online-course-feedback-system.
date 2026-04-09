package application;

import java.sql.Connection;
import java.sql.DriverManager;

public class Database {

    public static Connection getConnection() {
        try {
            // 🔹 CHANGE THESE VALUES
            String url = "jdbc:mysql://localhost:3306/online_course_db";
            String user = "root";
            String password = "niraj@123456"; // your mysql password

            // MySQL Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Create connection
            Connection conn = DriverManager.getConnection(url, user, password);

            return conn;

        } catch (Exception e) {
            System.out.println("❌ Database connection error:");
            e.printStackTrace();
            return null;
        }
    }
}