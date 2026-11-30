package bank.model;

import java.util.ArrayList;
import java.util.List;

public abstract class Account {
    private String accountNumber;
    private double balance;
    private String branchCode;
    private List<Transaction> transactions = new ArrayList<>();

    public Account(String accountNumber, String branchCode) {
        this.accountNumber = accountNumber;
        this.branchCode = branchCode;
    }

    public void deposit(double amount) {
        deposit(amount, "Deposit");
    }

    // overloaded version, lets us label interest payments
    public void deposit(double amount, String type) {
        if (amount > 0) {
            balance += amount;
            transactions.add(new Transaction(type, amount));
        }
    }

    // subclasses use this so they can't touch balance directly
    protected boolean takeOut(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            transactions.add(new Transaction("Withdrawal", amount));
            return true;
        }
        return false;
    }

    // only used when loading an account back from the database
    public void restore(double balance, List<Transaction> history) {
        this.balance = balance;
        this.transactions = history;
    }

    public double getBalance() { return balance; }
    public String getAccountNumber() { return accountNumber; }
    public String getBranchCode() { return branchCode; }
    public List<Transaction> getTransactions() { return transactions; }
}

