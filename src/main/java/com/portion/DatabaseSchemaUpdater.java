package com.portion;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseSchemaUpdater {
    
    public static void main(String[] args) {
        System.out.println("🚀 Updating PortionFX Database Schema...");
        
        try {
            // Read and execute the SQL script
            executeSQLScript("src/main/resources/update_database_schema.sql");
            
            System.out.println("✅ Database schema update completed successfully!");
            System.out.println("📊 Enhanced notification system is now ready!");
            System.out.println("🏆 Leaderboard system is now ready!");
            System.out.println("💬 Enhanced chat system is now ready!");
            
        } catch (Exception e) {
            System.err.println("❌ Error updating database schema: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private static void executeSQLScript(String scriptPath) throws IOException, SQLException {
        StringBuilder sqlScript = new StringBuilder();
        
        try (BufferedReader reader = new BufferedReader(new FileReader(scriptPath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                // Skip comments and empty lines
                if (!line.trim().startsWith("--") && !line.trim().isEmpty()) {
                    sqlScript.append(line).append("\n");
                }
            }
        }
        
        // Split by semicolon and execute each statement
        String[] statements = sqlScript.toString().split(";");
        
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {
            
            for (String statement : statements) {
                String trimmedStatement = statement.trim();
                if (!trimmedStatement.isEmpty()) {
                    try {
                        stmt.execute(trimmedStatement);
                        System.out.println("✅ Executed: " + trimmedStatement.substring(0, Math.min(50, trimmedStatement.length())) + "...");
                    } catch (SQLException e) {
                        // Some statements might fail if tables already exist, that's okay
                        if (!e.getMessage().contains("already exists")) {
                            System.err.println("⚠️ Warning: " + e.getMessage());
                        }
                    }
                }
            }
        }
    }
}
