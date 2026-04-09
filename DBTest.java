package application;

import java.sql.Connection;

public class DBTest {

    public static void main(String[] args) {

        Connection conn = Database.getConnection();

        if (conn != null) {
            System.out.println("✅ Connection successful!");
        } else {
            System.out.println("❌ Connection failed!");
        }
    }
}