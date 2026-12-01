package bank.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseConnection {
//Tells JDBC to connect to a local SQLite DB
    private static final String URL = "jdbc:sqlite:bank.db";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    public static void createTables() {
        String customers = "CREATE TABLE IF NOT EXISTS customers ("
                + "customer_id TEXT PRIMARY KEY, "
                + "first_name TEXT, surname TEXT, address TEXT)";

        String accounts = "CREATE TABLE IF NOT EXISTS accounts ("
                + "account_number TEXT PRIMARY KEY, "
                + "account_type TEXT, branch_code TEXT, balance REAL, "
                + "customer_id TEXT, employer_name TEXT, employer_address TEXT, "
                + "FOREIGN KEY (customer_id) REFERENCES customers(customer_id))";

        String transactions = "CREATE TABLE IF NOT EXISTS transactions ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "account_number TEXT, type TEXT, amount REAL, date TEXT, "
                + "FOREIGN KEY (account_number) REFERENCES accounts(account_number))";

        String logins = "CREATE TABLE IF NOT EXISTS logins ("
                + "customer_id TEXT PRIMARY KEY, password TEXT, "
                + "FOREIGN KEY (customer_id) REFERENCES customers(customer_id))";

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(customers);
            stmt.execute(accounts);
            stmt.execute(transactions);
            stmt.execute(logins);
            System.out.println("Tables ready");
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}