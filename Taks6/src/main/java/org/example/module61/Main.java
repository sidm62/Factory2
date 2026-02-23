package org.example.module61;

import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {

        Dictionary dictionary = new Dictionary();

        // Add sample words
        dictionary.addWord("Java", "A high-level, object-oriented programming language");
        dictionary.addWord("JavaFX", "A modern Java framework for building desktop applications");
        dictionary.addWord("Dictionary", "A collection of words with their definitions");
        dictionary.addWord("Search", "To look for something");
        dictionary.addWord("Application", "A software program designed for a specific purpose");

        DictionaryController controller = new DictionaryController(dictionary);
        DictionaryView view = new DictionaryView(controller);

        view.start(primaryStage);
    }
    public static void main(String[] args) {
        launch(args);
    }


}
