package bank.controller;

import bank.dao.CustomerDAO;
import bank.dao.LoginDAO;
import bank.model.Customer;

public class LoginController {
    private CustomerDAO customerDAO = new CustomerDAO();
    private LoginDAO loginDAO = new LoginDAO();
    private Customer currentCustomer;

    // returns the customer if the details are right, otherwise null
    public Customer login(String customerId, String password) {
        if (loginDAO.check(customerId, password)) {
            currentCustomer = customerDAO.find(customerId);
            return currentCustomer;
        }
        return null;
    }

    public void logout() {
        currentCustomer = null;
    }

    public Customer getCurrentCustomer() {
        return currentCustomer;
    }

    // used by bank staff to register a new customer
    public Customer registerCustomer(String firstName, String surname, String address, String password) {
        if (firstName.isEmpty() || surname.isEmpty() || address.isEmpty() || password.isEmpty()) {
            throw new IllegalArgumentException("All fields are required");
        }
        String id = "C" + System.currentTimeMillis();
        Customer c = new Customer(id, firstName, surname, address);
        customerDAO.save(c);
        loginDAO.save(id, password);
        return c;
    }
}