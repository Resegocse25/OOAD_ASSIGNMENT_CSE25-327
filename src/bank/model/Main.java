package bank.model;

import bank.controller.AccountController;
import bank.controller.LoginController;
import bank.controller.TransactionController;
import bank.dao.*;
import java.util.List;
import bank.dao.DatabaseConnection;
// always delete bank.db after running(dont forget)
public class Main {
    public static void main(String[] args) {
        DatabaseConnection.createTables();

        LoginController lc = new LoginController();
        Customer c = lc.registerCustomer("Ron", "Test", "Gaborone", "1234");
        System.out.println("ID: " + c.getCustomerId());

        Customer in = lc.login(c.getCustomerId(), "1234");
        System.out.println(in != null ? "Login OK" : "Login failed");

        AccountController ac = new AccountController(in);
        Account s = ac.openAccount("Savings", 1000, null, null);

        TransactionController tc = new TransactionController(in);
        tc.deposit(s.getAccountNumber(), 500);
        System.out.println("Withdraw allowed? " + tc.withdraw(s.getAccountNumber(), 100));
        tc.payInterest();

        for (Transaction t : tc.getHistory(s.getAccountNumber())) {
            System.out.println(t.getDetails());
        }
        System.out.println("Balance: " + tc.getBalance(s.getAccountNumber()));
    }
}