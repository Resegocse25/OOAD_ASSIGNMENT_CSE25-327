package bank.dao;

import bank.model.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AccountDAO {

    //for create ops
    public void save(Account a, String customerId) {
        String type = "Cheque";
        String employerName = null;
        String employerAddress = null;

        if (a instanceof SavingsAccount) {
            type = "Savings";
        } else if (a instanceof InvestmentAccount) {
            type = "Investment";
        } else if (a instanceof ChequeAccount) {
            employerName = ((ChequeAccount) a).getEmployerName();
            employerAddress = ((ChequeAccount) a).getEmployerAddress();
        }

        String sql = "INSERT INTO accounts (account_number, account_type, branch_code, balance, "
                + "customer_id, employer_name, employer_address) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, a.getAccountNumber());
            ps.setString(2, type);
            ps.setString(3, a.getBranchCode());
            ps.setDouble(4, a.getBalance());
            ps.setString(5, customerId);
            ps.setString(6, employerName);
            ps.setString(7, employerAddress);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error saving account: " + e.getMessage());
        }
    }

    // READ (all accounts belonging to one customer)
    public List<Account> findByCustomer(String customerId) {
        List<Account> list = new ArrayList<>();
        TransactionDAO transactionDAO = new TransactionDAO();
        String sql = "SELECT * FROM accounts WHERE customer_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, customerId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                String accNo = rs.getString("account_number");
                String type = rs.getString("account_type");
                String branch = rs.getString("branch_code");

                Account a;
                if (type.equals("Savings")) {
                    a = new SavingsAccount(accNo, branch);
                } else if (type.equals("Investment")) {
                    a = new InvestmentAccount(accNo, branch);
                } else {
                    a = new ChequeAccount(accNo, branch,
                            rs.getString("employer_name"), rs.getString("employer_address"));
                }
                a.restore(rs.getDouble("balance"), transactionDAO.findByAccount(accNo));
                list.add(a);
            }
        } catch (SQLException e) {
            System.out.println("Error loading accounts: " + e.getMessage());
        }
        return list;
    }

    // update (after a deposit, withdrawal or interest payment)
    public void updateBalance(Account a) {
        String sql = "UPDATE accounts SET balance = ? WHERE account_number = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDouble(1, a.getBalance());
            ps.setString(2, a.getAccountNumber());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error updating balance: " + e.getMessage());
        }
    }

    //delete
    public void delete(String accountNumber) {
        String sql = "DELETE FROM accounts WHERE account_number = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, accountNumber);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error deleting account: " + e.getMessage());
        }
    }
}