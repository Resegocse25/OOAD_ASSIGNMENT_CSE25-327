package bank.view;

import bank.dao.DatabaseConnection;
import javafx.application.Application;
import javafx.stage.Stage; //applc window

public class BankApp extends Application {
    @Override
    public void start(Stage stage) {
        DatabaseConnection.createTables();
        new LoginView().show(stage);
    }

    public static void main(String[] args) {
        launch(args);
    }
}