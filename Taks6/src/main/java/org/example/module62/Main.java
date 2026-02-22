package org.example.module62;

import javafx.application.Application;
import javafx.stage.Stage;


public class Main extends Application {

    @Override
    public void start(Stage stage) {

        CurrencyModel model = new CurrencyModel();
        CurrencyController controller = new CurrencyController(model);
        CurrencyView view = new CurrencyView(controller);

        view.start(stage);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
