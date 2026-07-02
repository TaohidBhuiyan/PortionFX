package com.portion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDAO {

    // Create user
    public boolean createUser(String name, String email, String phone, String password, String role) {
        String sql = "INSERT INTO users(name,email,phone,password,role) VALUES(?,?,?,?,?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, name);
            pst.setString(2, email);
            pst.setString(3, phone);
            pst.setString(4, password);
            pst.setString(5, role);

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Get user name by email/phone + password
    public String getUserName(String emailOrPhone, String password) {
        String sql = "SELECT name FROM users WHERE (email=? OR phone=?) AND password=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, emailOrPhone);
            pst.setString(2, emailOrPhone);
            pst.setString(3, password);

            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                return rs.getString("name");
            }
            return null;

        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    // Get user ID by email/phone + password
    public int getUserId(String emailOrPhone, String password) {
        String sql = "SELECT user_id FROM users WHERE (email=? OR phone=?) AND password=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, emailOrPhone);
            pst.setString(2, emailOrPhone);
            pst.setString(3, password);

            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                return rs.getInt("user_id");
            }
            return -1;

        } catch (SQLException e) {
            e.printStackTrace();
            return -1;
        }
    }

    // Get user role by email/phone + password
    public String getUserRole(String emailOrPhone, String password) {
        String sql = "SELECT role FROM users WHERE (email=? OR phone=?) AND password=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, emailOrPhone);
            pst.setString(2, emailOrPhone);
            pst.setString(3, password);

            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                return rs.getString("role");
            }
            return null;

        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    // Forgot Password check
    public boolean isUserExist(String emailOrPhone) {
        String sql = "SELECT * FROM users WHERE email=? OR phone=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, emailOrPhone);
            pst.setString(2, emailOrPhone);

            ResultSet rs = pst.executeQuery();
            return rs.next();

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Update password
    public boolean updatePassword(String emailOrPhone, String newPassword) {
        String sql = "UPDATE users SET password=? WHERE email=? OR phone=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, newPassword);
            pst.setString(2, emailOrPhone);
            pst.setString(3, emailOrPhone);

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}