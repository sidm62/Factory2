package org.example;

import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {

        CurrencyModel model = new CurrencyModel();

        // Connect to database
        String url = "jdbc:mariadb://localhost:3306/currencydb";
        String user = "root";
        String password = "Jalkapallo";

        model.loadFromDatabase(url, user, password);

        CurrencyController controller = new CurrencyController(model);
        CurrencyView view = new CurrencyView(controller);

        view.start(stage);
    }

    public static void main(String[] args) {
        launch(args);
    }
}