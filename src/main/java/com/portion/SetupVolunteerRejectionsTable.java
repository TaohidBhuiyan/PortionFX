package com.portion;

import com.portion.DBConnection;
import java.sql.Connection;
import java.sql.Statement;

public class SetupVolunteerRejectionsTable {
    public static void main(String[] args) {
        try {
            Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement();
            
            // Create volunteer_rejections table
            String createTableSQL = "CREATE TABLE IF NOT EXISTS volunteer_rejections (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY, " +
                    "donation_id INT NOT NULL, " +
                    "volunteer_email VARCHAR(255) NOT NULL, " +
                    "rejected_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, " +
                    "FOREIGN KEY (donation_id) REFERENCES donations(donation_id) ON DELETE CASCADE, " +
                    "UNIQUE KEY unique_rejection (donation_id, volunteer_email)" +
                    ")";
            
            stmt.execute(createTableSQL);
            System.out.println("Volunteer rejections table created successfully!");
            
            // Add indexes for better performance
            String indexSQL1 = "CREATE INDEX IF NOT EXISTS idx_volunteer_rejections_donation ON volunteer_rejections(donation_id)";
            String indexSQL2 = "CREATE INDEX IF NOT EXISTS idx_volunteer_rejections_volunteer ON volunteer_rejections(volunteer_email)";
            
            stmt.execute(indexSQL1);
            stmt.execute(indexSQL2);
            System.out.println("Indexes created successfully!");
            
            stmt.close();
            conn.close();
            
            System.out.println("Database setup completed successfully!");
            
        } catch (Exception e) {
            System.err.println("Error setting up volunteer rejections table: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
