package com.portion;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.Statement;

public class DatabaseSetup {
    
    public static void createChatTables() {
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {
            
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
            stmt.execute(createNotificationsTable);
            
            System.out.println("✅ Chat and notification tables created successfully!");
            
        } catch (Exception e) {
            System.err.println("❌ Error creating chat tables: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    public static void main(String[] args) {
        createChatTables();
    }
}
