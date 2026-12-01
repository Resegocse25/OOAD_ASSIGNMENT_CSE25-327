package bank.view;

import bank.controller.AccountController;
import bank.controller.TransactionController;
import bank.model.*;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class DashboardView {
    private Customer customer;
    private AccountController accountController;
    private TransactionController transactionController;

    private ComboBox<String> accountBox = new ComboBox<>();
    private Label balanceLabel = new Label("Balance: -");
    private ListView<String> historyList = new ListView<>();
    private Label message = new Label();

    public DashboardView(Customer customer) {
        this.customer = customer;
        this.accountController = new AccountController(customer);
        this.transactionController = new TransactionController(customer);
    }

    // fills the drop drown tab with the customers accounts
    private void refreshAccounts() {
        accountBox.getItems().clear();
        for (Account a : accountController.getAccounts()) {
            accountBox.getItems().add(a.getAccountNumber() + " (" + a.getClass().getSimpleName() + ")");
        }
    }

    // the acc# is the text before the first space
    private String selectedAccount() {
        String chosen = accountBox.getValue();
        if (chosen == null) {
            return null;
        }
        return chosen.split(" ")[0];
    }

    // shows the balance and trans history of the selected account
    private void refreshDetails() {
        historyList.getItems().clear();
        String acc = selectedAccount();
        if (acc == null) {
            balanceLabel.setText("Balance: -");
            return;
        }
        balanceLabel.setText("Balance: BWP" + transactionController.getBalance(acc));
        for (Transaction t : transactionController.getHistory(acc)) {
            historyList.getItems().add(t.getDetails());
        }
    }

    //tgis reads a number from a text box and returns -1 if it isn't a number
    private double readAmount(TextField field) {
        try {
            return Double.parseDouble(field.getText().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public void show(Stage stage) {
        Label welcome = new Label("Welcome, " + customer.getFirstName() + " " + customer.getSurname());

        // deposit / withdraw
        TextField amountField = new TextField();
        amountField.setPromptText("Amount (BWP)");
        Button depositButton = new Button("Deposit");
        Button withdrawButton = new Button("Withdraw");

        // open a new account
        ComboBox<String> typeBox = new ComboBox<>();
        typeBox.getItems().addAll("Savings", "Investment", "Cheque");
        typeBox.setPromptText("Account type");
        TextField initialField = new TextField();
        initialField.setPromptText("Initial deposit (Investment needs 500)");
        TextField employerName = new TextField();
        employerName.setPromptText("Employer name (Cheque only)");
        TextField employerAddress = new TextField();
        employerAddress.setPromptText("Employer address (Cheque only)");
        Button openButton = new Button("Open Account");

        Button logoutButton = new Button("Logout");

        accountBox.setOnAction(e -> refreshDetails());

        depositButton.setOnAction(e -> {
            String acc = selectedAccount();
            double amount = readAmount(amountField);
            if (acc == null || amount <= 0) {
                message.setText("Choose an account and enter a valid amount");
                return;
            }
            transactionController.deposit(acc, amount);
            message.setText("Deposit successful");
            refreshDetails();
        });

        withdrawButton.setOnAction(e -> {
            String acc = selectedAccount();
            double amount = readAmount(amountField);
            if (acc == null || amount <= 0) {
                message.setText("Choose an account and enter a valid amount");
                return;
            }
            if (transactionController.withdraw(acc, amount)) {
                message.setText("Withdrawal successful");
            } else {
                message.setText("Withdrawal refused (savings account or not enough funds)");
            }
            refreshDetails();
        });

        openButton.setOnAction(e -> {
            String type = typeBox.getValue();
            if (type == null) {
                message.setText("Choose an account type");
                return;
            }
            double initial = initialField.getText().trim().isEmpty() ? 0 : readAmount(initialField);
            if (initial < 0) {
                message.setText("Initial deposit must be a number");
                return;
            }
            try {
                accountController.openAccount(type, initial,
                        employerName.getText().trim(), employerAddress.getText().trim());
                message.setText(type + " account opened");
                refreshAccounts();
            } catch (IllegalArgumentException ex) {
                message.setText(ex.getMessage());
            }
        });

        logoutButton.setOnAction(e -> new LoginView().show(stage));

        refreshAccounts();

        VBox box = new VBox(8, welcome, new Label("Your accounts:"), accountBox, balanceLabel,
                amountField, depositButton, withdrawButton,
                new Label("Transaction history:"), historyList,
                new Label("Open a new account:"), typeBox, initialField,
                employerName, employerAddress, openButton, message, logoutButton);
        box.setPadding(new Insets(15));
        ScrollPane scroll = new ScrollPane(box);
        scroll.setFitToWidth(true);
        stage.setScene(new Scene(scroll, 420, 650));
        stage.setTitle("My Accounts");
    }
}