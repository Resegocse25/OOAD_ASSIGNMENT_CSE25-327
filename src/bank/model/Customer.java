package bank.model;

import java.util.ArrayList;
import java.util.List;

public class Customer {
    private String customerId, firstName, surname, address;
    private List<Account> accounts = new ArrayList<>();

    public Customer(String customerId, String firstName, String surname, String address) {
        this.customerId = customerId;
        this.firstName = firstName;
        this.surname = surname;
        this.address = address;
    }
    public void addAccount(Account a) { accounts.add(a); }
    public List<Account> getAccounts() { return accounts; }
    public String getCustomerId() { return customerId; }
    public String getFirstName() { return firstName; }
    public String getSurname() { return surname; }
    public String getAddress() { return address; }
}