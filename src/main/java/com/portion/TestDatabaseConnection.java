package com.portion;

import java.sql.Connection;
import java.sql.DriverManager;

public class TestDatabaseConnection {
    
    public static void main(String[] args) {
        System.out.println("🔍 Testing database connection...");
        
        try {
            String url = "jdbc:mysql://localhost:3306/portiondb";
            String user = "root";
            String pass = ""; // Add your password if needed
            
            Connection conn = DriverManager.getConnection(url, user, pass);
            System.out.println("✅ Database connection successful!");
            System.out.println("📊 Database: " + conn.getCatalog());
            System.out.println("🔗 URL: " + conn.getMetaData().getURL());
            conn.close();
            
        } catch (Exception e) {
            System.err.println("❌ Database connection failed: " + e.getMessage());
            System.err.println("💡 Make sure MySQL is running and the database 'portiondb' exists");
            e.printStackTrace();
        }
    }
}
