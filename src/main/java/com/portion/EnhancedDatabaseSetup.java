package com.portion;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class EnhancedDatabaseSetup {
    
    public static void main(String[] args) {
        System.out.println("🚀 Setting up Enhanced Notifications Database...");
        
        try {
            // Create enhanced notifications table
            createEnhancedNotificationsTable();
            
            // Create leaderboard stats table
            createLeaderboardStatsTable();
            
            // Insert sample data
            insertSampleData();
            
            System.out.println("✅ Enhanced database setup completed successfully!");
            
        } catch (Exception e) {
            System.err.println("❌ Error setting up enhanced database: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private static void createEnhancedNotificationsTable() throws SQLException {
        String sql = """
            CREATE TABLE IF NOT EXISTS enhanced_notifications (
                notification_id INT AUTO_INCREMENT PRIMARY KEY,
                title VARCHAR(255) NOT NULL,
                message TEXT NOT NULL,
                type VARCHAR(50) NOT NULL,
                recipient_role VARCHAR(20) NOT NULL,
                recipient_email VARCHAR(255),
                sender_name VARCHAR(100) NOT NULL,
                sender_role VARCHAR(20) NOT NULL,
                timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                is_read BOOLEAN DEFAULT FALSE,
                priority VARCHAR(10) DEFAULT 'MEDIUM',
                action_url VARCHAR(500),
                related_donation_id INT,
                INDEX idx_recipient (recipient_email, recipient_role),
                INDEX idx_timestamp (timestamp),
                INDEX idx_type (type),
                INDEX idx_read_status (is_read)
            )
        """;
        
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {
            
            stmt.execute(sql);
            System.out.println("✅ Enhanced notifications table created");
        }
    }
    
    private static void createLeaderboardStatsTable() throws SQLException {
        String sql = """
            CREATE TABLE IF NOT EXISTS leaderboard_stats (
                stat_id INT AUTO_INCREMENT PRIMARY KEY,
                user_email VARCHAR(255) NOT NULL,
                user_role VARCHAR(20) NOT NULL,
                stat_type VARCHAR(50) NOT NULL,
                stat_value DECIMAL(10,2) DEFAULT 0,
                period_type VARCHAR(20) NOT NULL,
                period_start DATE NOT NULL,
                period_end DATE NOT NULL,
                created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
                UNIQUE KEY unique_user_period (user_email, stat_type, period_type, period_start),
                INDEX idx_user_role (user_email, user_role),
                INDEX idx_period (period_type, period_start, period_end),
                INDEX idx_stat_type (stat_type)
            )
        """;
        
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {
            
            stmt.execute(sql);
            System.out.println("✅ Leaderboard stats table created");
        }
    }
    
    private static void insertSampleData() throws SQLException {
        String sql = """
            INSERT IGNORE INTO enhanced_notifications 
            (title, message, type, recipient_role, sender_name, sender_role, priority) VALUES
            ('Welcome to PortionFX!', 'Thank you for joining our community. Start by creating your first donation!', 'SYSTEM_ALERT', 'DONOR', 'System', 'SYSTEM', 'LOW'),
            ('Welcome Volunteer!', 'Welcome to PortionFX! You can now start accepting donation requests.', 'SYSTEM_ALERT', 'VOLUNTEER', 'System', 'SYSTEM', 'LOW'),
            ('System Maintenance', 'Scheduled maintenance will occur tonight from 2-4 AM. Some features may be temporarily unavailable.', 'SYSTEM_ALERT', 'ALL', 'System', 'SYSTEM', 'MEDIUM'),
            ('New Feature Available', 'Check out the enhanced leaderboard feature! See how you rank among other volunteers.', 'SYSTEM_ALERT', 'VOLUNTEER', 'System', 'SYSTEM', 'LOW'),
            ('Donation Impact', 'Your donations have helped feed 50+ families this month. Thank you for your contribution!', 'SYSTEM_ALERT', 'DONOR', 'System', 'SYSTEM', 'LOW')
        """;
        
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {
            
            int rowsAffected = stmt.executeUpdate(sql);
            System.out.println("✅ Sample notifications inserted: " + rowsAffected + " rows");
        }
    }
}
