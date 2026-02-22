package org.example.module61;

import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {

        Dictionary dictionary = new Dictionary();
        DictionaryController controller = new DictionaryController(dictionary);
        DictionaryView view = new DictionaryView(controller);

        view.start(primaryStage);
    }
    public static void main(String[] args) {
        launch(args);
    }


}
