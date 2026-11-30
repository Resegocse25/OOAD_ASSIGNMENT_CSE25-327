package bank.dao;

import java.sql.*;

public class LoginDAO {

    public void save(String customerId, String password) {
        String sql = "INSERT INTO logins (customer_id, password) VALUES (?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, customerId);
            ps.setString(2, password);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error saving login: " + e.getMessage());
        }
    }

    // true only if this ID and password match a saved login
    public boolean check(String customerId, String password) {
        String sql = "SELECT * FROM logins WHERE customer_id = ? AND password = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, customerId);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            System.out.println("Error checking login: " + e.getMessage());
            return false;
        }
    }
}