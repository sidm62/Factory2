package org.example.module61;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.FlowPane;
import javafx.stage.Stage;

public class DictionaryView {

    private final DictionaryController controller;

    public DictionaryView(DictionaryController controller) {
        this.controller = controller;
    }

    public void start(Stage stage) {

        TextField wordField = new TextField();
        wordField.setPromptText("Enter a word");

        Button searchButton = new Button("Search");

        TextArea resultArea = new TextArea();
        resultArea.setEditable(false);
        resultArea.setWrapText(true);
        resultArea.setPrefWidth(300);
        resultArea.setPrefHeight(100);

        FlowPane root = new FlowPane();
        root.setPadding(new Insets(15));
        root.setHgap(10);
        root.setVgap(10);

        root.getChildren().addAll(
                new Label("Word:"),
                wordField,
                searchButton,
                resultArea
        );

        // Button action
        searchButton.setOnAction(e -> {
            String inputWord = wordField.getText();
            String result = controller.search(inputWord);
            resultArea.setText(result != null ? result : "Word not found!");
        });

        Scene scene = new Scene(root, 400, 250);
        stage.setTitle("Virtual Dictionary");
        stage.setScene(scene);
        stage.show();
    }
}