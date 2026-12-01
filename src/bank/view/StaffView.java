package bank.view;

import bank.controller.LoginController;
import bank.model.Customer;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import bank.controller.TransactionController;

public class StaffView {
    private LoginController controller = new LoginController();

    public void show(Stage stage) {
        TextField firstName = new TextField();
        firstName.setPromptText("First name");
        TextField surname = new TextField();
        surname.setPromptText("Surname");
        TextField address = new TextField();
        address.setPromptText("Address");
        PasswordField password = new PasswordField();
        password.setPromptText("Password for the customer");
        TextField result = new TextField();
        result.setEditable(false);
        result.setPromptText("New customer ID appears here");
        Label message = new Label();
        Button registerButton = new Button("Register Customer");
        Button backButton = new Button("Back");

        registerButton.setOnAction(e -> {
            try {
                Customer c = controller.registerCustomer(firstName.getText().trim(),
                        surname.getText().trim(), address.getText().trim(), password.getText());
                result.setText(c.getCustomerId());
                message.setText("Customer registered");
            } catch (IllegalArgumentException ex) {
                message.setText(ex.getMessage());
            }
        });
        backButton.setOnAction(e -> new LoginView().show(stage));

        TextField interestId = new TextField();
        interestId.setPromptText("Customer ID to pay interest to");
        Button interestButton = new Button("Pay Monthly Interest");
        interestButton.setOnAction(e -> {
            Customer c = controller.findCustomer(interestId.getText().trim());
            if (c == null) {
                message.setText("Customer not found");
                return;
            }
            new TransactionController(c).payInterest();
            message.setText("Interest paid");
        });

        VBox box = new VBox(10, new Label("Staff: Register Customer"), firstName, surname,
                address, password, registerButton, result, interestId, interestButton, message, backButton);
        box.setPadding(new Insets(20));
        stage.setScene(new Scene(box, 350, 520));
        stage.setTitle("Staff");
    }
}