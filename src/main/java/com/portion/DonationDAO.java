package com.portion;

// import com.portion.models.DonationHistory; // Using local DonationHistory instead
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DonationDAO {

    // =========================
    // Add Food Donation
    // =========================
    public boolean addFoodDonation(int userId, String description, String address, String foodType, String condition,
                                   String servings, String prepDate, String expiryDate, String pickupTime) {

        String sql = """
            INSERT INTO donations 
                (user_id, category, food_type, condition_status, servings, quantity, description, address, prep_date, expiry_date, pickup_time, status)
            VALUES (?, 'food', ?, ?, ?, ?, ?, ?, ?, ?, ?, 'Pending')
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            if (!userExists(userId, conn)) return false;

            pst.setInt(1, userId);
            pst.setString(2, foodType);
            pst.setString(3, condition);
            pst.setString(4, servings);
            pst.setString(5, servings); // quantity হিসেবে servings
            pst.setString(6, description);
            pst.setString(7, address);
            pst.setDate(8, (prepDate == null || prepDate.isEmpty()) ? null : Date.valueOf(prepDate));
            pst.setDate(9, (expiryDate == null || expiryDate.isEmpty()) ? null : Date.valueOf(expiryDate));
            pst.setString(10, pickupTime);

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("❌ Error inserting food donation: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // =========================
    // Add Clothes Donation
    // =========================
    public boolean addClothesDonation(int userId, String type, String quantity, String condition,
                                      String description, String address, String pickupTime) {

        String sql = """
            INSERT INTO donations 
                (user_id, category, item_name, quantity, condition_status, description, address, pickup_time, status)
            VALUES (?, 'cloth', ?, ?, ?, ?, ?, ?, 'Pending')
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            if (!userExists(userId, conn)) return false;

            pst.setInt(1, userId);
            pst.setString(2, type);       // item_name
            pst.setString(3, quantity);   // quantity
            pst.setString(4, condition);  // condition_status
            pst.setString(5, description);
            pst.setString(6, address);
            pst.setString(7, pickupTime);

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("❌ Error inserting cloth donation: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // =========================
    // Fetch Donation History
    // =========================
    public ObservableList<DonationHistory> getDonationHistory(int userId, String category) {
        ObservableList<DonationHistory> historyList = FXCollections.observableArrayList();

        String sql = """
                SELECT 
                    category,
                    COALESCE(item_name, food_type) AS item_name,
                    COALESCE(quantity, servings) AS quantity,
                    description,
                    address,
                    pickup_time,
                    COALESCE(prep_date, NOW()) AS prep_date,
                    status
                FROM donations
                WHERE user_id = ? AND category = ?
                ORDER BY prep_date DESC
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setInt(1, userId);
            pst.setString(2, category);

            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                DonationHistory history = new DonationHistory(
                        rs.getString("category"),
                        rs.getString("item_name"),
                        rs.getString("quantity"),
                        rs.getString("description"),
                        rs.getString("address"),
                        rs.getString("pickup_time"),
                        rs.getDate("prep_date") != null ? rs.getDate("prep_date").toString() : "",
                        rs.getString("status")
                );
                historyList.add(history);
            }

        } catch (SQLException e) {
            System.err.println("❌ Error fetching donation history: " + e.getMessage());
            e.printStackTrace();
        }

        return historyList;
    }

    // =========================
    // Get Last Inserted Donation ID for a user
    // =========================
    public int getLastInsertedDonationId(int userId) {
        String sql = """
            SELECT donation_id
            FROM donations
            WHERE user_id = ?
            ORDER BY donation_id DESC
            LIMIT 1
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setInt(1, userId);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                return rs.getInt("donation_id");
            }

        } catch (SQLException e) {
            System.err.println("❌ Error fetching last inserted donation ID: " + e.getMessage());
            e.printStackTrace();
        }

        return -1; // Not found
    }

    // =========================
    // Inner class for Assigned Donation
    // =========================
    public static class AssignedDonation {
        private int donationId;
        private String itemName;
        private String quantity;
        private String donorName;
        private String status;

        public AssignedDonation(int donationId, String itemName, String quantity, String donorName, String status) {
            this.donationId = donationId;
            this.itemName = itemName;
            this.quantity = quantity;
            this.donorName = donorName;
            this.status = status;
        }

        public int getDonationId() { return donationId; }
        public String getItemName() { return itemName; }
        public String getQuantity() { return quantity; }
        public String getDonorName() { return donorName; }
        public String getStatus() { return status; }
    }

    // =========================
    // Fetch Assigned Donations for Volunteer
    // =========================
    public List<AssignedDonation> getAssignedDonationsForVolunteer(String volunteerEmail) {
        List<AssignedDonation> list = new ArrayList<>();
        String sql = """
            SELECT 
                d.donation_id,
                COALESCE(d.item_name, d.food_type) AS item_name,
                COALESCE(d.quantity, d.servings) AS quantity,
                u.name AS donor_name,
                d.status
            FROM donations d
            JOIN users u ON d.user_id = u.user_id
            WHERE d.assigned_volunteer_email = ?
            ORDER BY d.updated_at DESC
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, volunteerEmail);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                list.add(new AssignedDonation(
                        rs.getInt("donation_id"),
                        rs.getString("item_name"),
                        rs.getString("quantity"),
                        rs.getString("donor_name"),
                        rs.getString("status")
                ));
            }

        } catch (SQLException e) {
            System.err.println("❌ Error fetching assigned donations: " + e.getMessage());
            e.printStackTrace();
        }

        return list;
    }

    // =========================
    // Fetch Donation Stats for Volunteer Dashboard
    // =========================
    public int[] getVolunteerDonationStats(String volunteerEmail) {
        // Returns {pending, collected, distributed}
        int pending = 0, collected = 0, distributed = 0;
        String sql = """
            SELECT status, COUNT(*) AS cnt
            FROM donations
            WHERE assigned_volunteer_email = ?
            GROUP BY status
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, volunteerEmail);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                String status = rs.getString("status");
                int cnt = rs.getInt("cnt");
                switch (status) {
                    case "Pending" -> pending = cnt;
                    case "Collected" -> collected = cnt;
                    case "Distributed" -> distributed = cnt;
                }
            }

        } catch (SQLException e) {
            System.err.println("❌ Error fetching volunteer donation stats: " + e.getMessage());
            e.printStackTrace();
        }

        return new int[]{pending, collected, distributed};
    }

    // =========================
    // Helper: Check if user exists
    // =========================
    private boolean userExists(int userId, Connection conn) {
        String sql = "SELECT COUNT(*) FROM users WHERE user_id = ?";
        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setInt(1, userId);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) return rs.getInt(1) > 0;
        } catch (SQLException e) {
            System.err.println("❌ Error checking user existence: " + e.getMessage());
        }
        return false;
    }
    public boolean updateDonationStatus(int donationId, String status) {
        String sql = "UPDATE donations SET status=? WHERE donation_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, status);
            pst.setInt(2, donationId);
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // =========================
    // Get User Email by ID
    // =========================
    public String getUserEmailById(int userId) {
        String sql = "SELECT email FROM users WHERE user_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            
            pst.setInt(1, userId);
            ResultSet rs = pst.executeQuery();
            
            if (rs.next()) {
                return rs.getString("email");
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Error getting user email: " + e.getMessage());
            e.printStackTrace();
        }
        
        return null;
    }

}
