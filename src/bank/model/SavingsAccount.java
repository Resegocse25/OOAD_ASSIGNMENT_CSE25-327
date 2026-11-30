package bank.model;

public class SavingsAccount extends Account implements InterestBearing {
    private double interestRate = 0.0005; // is for 0.05% monthly

    public SavingsAccount(String accNo, String branch) { super(accNo, branch); }

    public boolean withdraw(double amount) { return false; } // not allowed

    @Override
    public double calculateInterest() { return getBalance() * interestRate; }
    @Override
    public void payInterest() { deposit(calculateInterest(), "Interest"); }
}