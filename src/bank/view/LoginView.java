package bank.view;

import bank.controller.LoginController;
import bank.model.Customer;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class LoginView {
    private LoginController controller = new LoginController();

    public void show(Stage stage) {
        TextField idField = new TextField();
        idField.setPromptText("Customer ID");
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");
        Label message = new Label();
        Button loginButton = new Button("Login");
        Button staffButton = new Button("Bank Staff");

        loginButton.setOnAction(e -> {
            Customer c = controller.login(idField.getText().trim(), passwordField.getText());
            if (c == null) {
                message.setText("Invalid ID or password");
            } else {
                new DashboardView(c).show(stage);
            }
        });
        staffButton.setOnAction(e -> new StaffView().show(stage));

        VBox box = new VBox(10, new Label("Banking System Login"),
                idField, passwordField, loginButton, staffButton, message);
        box.setPadding(new Insets(20));
        stage.setScene(new Scene(box, 350, 300));
        stage.setTitle("Banking System");
        stage.show();
    }
}