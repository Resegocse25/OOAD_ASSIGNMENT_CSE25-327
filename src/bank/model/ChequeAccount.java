package bank.model;

public class ChequeAccount extends Account implements Withdrawable {
    private String employerName;
    private String employerAddress;

    public ChequeAccount(String accNo, String branch, String employerName, String employerAddress) {
        super(accNo, branch);
        this.employerName = employerName;
        this.employerAddress = employerAddress;
    }

    public String getEmployerName() { return employerName; }
    public String getEmployerAddress() { return employerAddress; }

    @Override
    public boolean withdraw(double amount) { return takeOut(amount); }
}