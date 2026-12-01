package bank.model;

import bank.dao.DatabaseConnection;
import java.sql.*;

public class ShowRecords {
    public static void main(String[] args) throws SQLException {
        try (Connection conn = DatabaseConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT customer_id, first_name, surname FROM customers")) {
            int n = 0;
            while (rs.next()) {
                n++;
                System.out.println(n + ". " + rs.getString(1) + " " + rs.getString(2) + " " + rs.getString(3));
            }
            System.out.println("Total customers: " + n);
        }
    }
}