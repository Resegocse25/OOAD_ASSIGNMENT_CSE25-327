package bank.model;

import bank.dao.*;
import java.util.List;

public class DaoTest {
    public static void main(String[] args) {
        DatabaseConnection.createTables();
        CustomerDAO cd = new CustomerDAO();
        AccountDAO ad = new AccountDAO();
        TransactionDAO td = new TransactionDAO();
        LoginDAO ld = new LoginDAO();

        String id = "TEST" + System.currentTimeMillis();
        String accNo = "TESTACC" + System.currentTimeMillis();

        System.out.println("=== CustomerDAO ===");
        cd.save(new Customer(id, "Test", "User", "Gaborone"));
        Customer found = cd.find(id);
        System.out.println("Create + Read: " + found.getFirstName() + " " + found.getSurname());
        cd.update(new Customer(id, "Updated", "User", "Francistown"));
        System.out.println("Update: " + cd.find(id).getFirstName() + ", " + cd.find(id).getAddress());

        System.out.println("=== LoginDAO ===");
        ld.save(id, "1234");
        System.out.println("Correct password accepted: " + ld.check(id, "1234"));
        System.out.println("Wrong password accepted: " + ld.check(id, "9999"));

        System.out.println("=== AccountDAO ===");
        SavingsAccount s = new SavingsAccount(accNo, "001");
        s.deposit(1000);
        ad.save(s, id);
        List<Account> list = ad.findByCustomer(id);
        System.out.println("Create + Read: " + list.size() + " account, balance " + list.get(0).getBalance());
        s.deposit(500);
        ad.updateBalance(s);
        System.out.println("Update: balance is now " + ad.findByCustomer(id).get(0).getBalance());

        System.out.println("=== TransactionDAO ===");
        td.save(accNo, s.getTransactions().get(0));
        td.save(accNo, s.getTransactions().get(1));
        System.out.println("Saved and read back: " + td.findByAccount(accNo).size() + " transactions");

        System.out.println("=== Delete ===");
        ad.delete(accNo);
        System.out.println("Accounts left after delete: " + ad.findByCustomer(id).size());
        cd.delete(id);
        System.out.println("Customer after delete: " + (cd.find(id) == null ? "gone" : "still there"));
    }
}