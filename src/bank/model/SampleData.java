package bank.model;

import bank.controller.*;
import bank.dao.DatabaseConnection;

public class SampleData {
    public static void main(String[] args) throws InterruptedException {
        DatabaseConnection.createTables();
        LoginController lc = new LoginController();
        String[] names = {"Thabo", "Neo", "Kabo", "Lesedi", "Tumelo",
                "Mpho", "Boitumelo", "Kagiso", "Naledi", "Oratile"};

        for (String name : names) {
            Customer c = lc.registerCustomer(name, "Sample", "Gaborone", "1234");
            Thread.sleep(5); // keeps the generated IDs unique
            AccountController ac = new AccountController(c);
            ac.openAccount("Savings", 1000, null, null);
            Thread.sleep(5);
            System.out.println(name + " -> " + c.getCustomerId());
        }
    }
}