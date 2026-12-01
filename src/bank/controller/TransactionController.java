package bank.controller;

import bank.dao.AccountDAO;
import bank.dao.TransactionDAO;
import bank.model.*;
import java.util.List;

public class TransactionController {
    private Customer customer;
    private AccountDAO accountDAO = new AccountDAO();
    private TransactionDAO transactionDAO = new TransactionDAO();

    public TransactionController(Customer customer) {
        this.customer = customer;
    }

    // finds one of THIS customer's accounts (so they can't touch anyone else's)
    private Account findAccount(String accountNumber) {
        for (Account a : accountDAO.findByCustomer(customer.getCustomerId())) {
            if (a.getAccountNumber().equals(accountNumber)) {
                return a;
            }
        }
        return null;
    }

    // saves/updates the new balance and transaction
    private void saveChanges(Account a) {
        accountDAO.updateBalance(a);
        List<Transaction> list = a.getTransactions();
        transactionDAO.save(a.getAccountNumber(), list.get(list.size() - 1));
    }
//for checking if the acc exists
    public boolean deposit(String accountNumber, double amount) {
        Account a = findAccount(accountNumber);
        if (a == null || amount <= 0) {
            return false;
        }
        a.deposit(amount);
        saveChanges(a);
        return true;
    }
//finds the acc
    public boolean withdraw(String accountNumber, double amount) {
        Account a = findAccount(accountNumber);
        if (a == null || !(a instanceof Withdrawable)) {
            return false; // missing account or a Savings account
        }
        boolean done = ((Withdrawable) a).withdraw(amount);
        if (done) {
            saveChanges(a);
        }
        return done;
    }

    // this pays interest into every interest bearing account this customer has
    public void payInterest() {
        for (Account a : accountDAO.findByCustomer(customer.getCustomerId())) {
            if (a instanceof InterestBearing) {
                ((InterestBearing) a).payInterest();
                saveChanges(a);
            }
        }
    }

    public double getBalance(String accountNumber) {
        Account a = findAccount(accountNumber);
        return (a == null) ? 0 : a.getBalance();
    }

    public List<Transaction> getHistory(String accountNumber) {
        Account a = findAccount(accountNumber);
        return (a == null) ? null : a.getTransactions();
    }
}