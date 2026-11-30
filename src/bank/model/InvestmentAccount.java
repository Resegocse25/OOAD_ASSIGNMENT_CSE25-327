package bank.model;

public class InvestmentAccount extends Account implements Withdrawable, InterestBearing {
    private double interestRate = 0.05; // 5% monthly
    private double minOpeningDeposit = 500;

    public InvestmentAccount(String accNo, String branch, double initialDeposit) {
        super(accNo, branch);
        if (initialDeposit < minOpeningDeposit) {
            throw new IllegalArgumentException("Minimum opening deposit is BWP500");
        }
        deposit(initialDeposit);
    }
    // used when loading from the database (the BWP500 rule applied when it was opened)
    public InvestmentAccount(String accNo, String branch) {
        super(accNo, branch);
    }

    @Override
    public boolean withdraw(double amount) { return takeOut(amount); }
    @Override
    public double calculateInterest() { return getBalance() * interestRate; }
    @Override
    public void payInterest() { deposit(calculateInterest(), "Interest"); }
}