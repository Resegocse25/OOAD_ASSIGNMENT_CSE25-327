package bank.controller;

import bank.dao.AccountDAO;
import bank.dao.TransactionDAO;
import bank.model.*;
import java.util.List;

public class AccountController {
    private static final String BRANCH = "001"; //a CONSISTENT Branch code when creating accounts
    private Customer customer;
    private AccountDAO accountDAO = new AccountDAO();
    private TransactionDAO transactionDAO = new TransactionDAO();

    public AccountController(Customer customer) {
        this.customer = customer;
    }
// gerates acc# using first letter pg the acc types
    public Account openAccount(String type, double initialDeposit,
                               String employerName, String employerAddress) {
        String accNo = type.substring(0, 1) + System.currentTimeMillis();
        Account a;

        if (type.equals("Savings")) {
            a = new SavingsAccount(accNo, BRANCH);
        } else if (type.equals("Investment")) {
            a = new InvestmentAccount(accNo, BRANCH, initialDeposit); // checks BWP500 itself
        } else if (type.equals("Cheque")) {
            if (employerName == null || employerName.isEmpty()
                    || employerAddress == null || employerAddress.isEmpty()) {
                throw new IllegalArgumentException("Cheque accounts need employer details");
            }
            a = new ChequeAccount(accNo, BRANCH, employerName, employerAddress);
        } else {
            throw new IllegalArgumentException("Unknown account type");
        }

        //
        if (!type.equals("Investment") && initialDeposit > 0) {
            a.deposit(initialDeposit);
        }

        accountDAO.save(a, customer.getCustomerId());
        for (Transaction t : a.getTransactions()) {
            transactionDAO.save(accNo, t);
        }
        customer.addAccount(a);
        return a;
    }

    public List<Account> getAccounts() {
        return accountDAO.findByCustomer(customer.getCustomerId());
    }
}