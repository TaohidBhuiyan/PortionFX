package com.portion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class SimpleDatabaseSetup {
    
    public static void main(String[] args) {
        System.out.println("🔧 Setting up chat database tables...");
        
        try {
            // Database connection
            String url = "jdbc:mysql://localhost:3306/portiondb";
            String user = "root";
            String pass = ""; // Add your password if needed
            
            Connection conn = DriverManager.getConnection(url, user, pass);
            System.out.println("✅ Connected to database");
            
            Statement stmt = conn.createStatement();
            
            // Create chats table
            String createChatsTable = """
                CREATE TABLE IF NOT EXISTS chats (
                    message_id INT AUTO_INCREMENT PRIMARY KEY,
                    donation_id INT NOT NULL,
                    sender_name VARCHAR(100) NOT NULL,
                    role VARCHAR(20) NOT NULL,
                    message TEXT NOT NULL,
                    timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                    is_read BOOLEAN DEFAULT FALSE,
                    INDEX idx_donation_id (donation_id),
                    INDEX idx_timestamp (timestamp)
                )
            """;
            
            // Create notifications table
            String createNotificationsTable = """
                CREATE TABLE IF NOT EXISTS notifications (
                    notification_id INT AUTO_INCREMENT PRIMARY KEY,
                    target VARCHAR(50) NOT NULL,
                    sender_name VARCHAR(100) NOT NULL,
                    message TEXT NOT NULL,
                    timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                    is_read BOOLEAN DEFAULT FALSE,
                    INDEX idx_target (target),
                    INDEX idx_timestamp (timestamp)
                )
            """;
            
            stmt.execute(createChatsTable);
            System.out.println("✅ Created chats table");
            
            stmt.execute(createNotificationsTable);
            System.out.println("✅ Created notifications table");
            
            // Verify tables exist
            var result = stmt.executeQuery("SHOW TABLES LIKE 'chats'");
            if (result.next()) {
                System.out.println("✅ Verified chats table exists");
            }
            
            result = stmt.executeQuery("SHOW TABLES LIKE 'notifications'");
            if (result.next()) {
                System.out.println("✅ Verified notifications table exists");
            }
            
            stmt.close();
            conn.close();
            
            System.out.println("🎉 Database setup completed successfully!");
            System.out.println("You can now use the chat system!");
            
        } catch (Exception e) {
            System.err.println("❌ Error setting up database: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
