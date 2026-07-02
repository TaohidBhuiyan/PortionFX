package com.portion;

import com.portion.DBConnection;
import java.io.BufferedReader;
import java.io.FileReader;
import java.sql.Connection;
import java.sql.Statement;

public class SetupSettingsTable {
    public static void main(String[] args) {
        try {
            // Read the SQL file
            BufferedReader reader = new BufferedReader(new FileReader("src/main/resources/create_settings_table.sql"));
            StringBuilder sql = new StringBuilder();
            String line;
            
            while ((line = reader.readLine()) != null) {
                sql.append(line).append("\n");
            }
            reader.close();
            
            // Execute the SQL
            Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement();
            
            // Split by semicolon and execute each statement
            String[] statements = sql.toString().split(";");
            for (String statement : statements) {
                statement = statement.trim();
                if (!statement.isEmpty() && !statement.startsWith("--")) {
                    stmt.execute(statement);
                    System.out.println("Executed: " + statement.substring(0, Math.min(50, statement.length())) + "...");
                }
            }
            
            stmt.close();
            conn.close();
            
            System.out.println("Settings table created successfully!");
            
        } catch (Exception e) {
            System.err.println("Error creating settings table: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
