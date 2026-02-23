package org.example.module62;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class CurrencyView {

    private final CurrencyController controller;

    public CurrencyView(CurrencyController controller) {
        this.controller = controller;
    }

    public void start(Stage stage) {

        GridPane root = new GridPane();
        root.setPadding(new Insets(15));
        root.setHgap(10);
        root.setVgap(10);

        Label label = new Label("Currency Manager");

        root.add(label, 0, 0);

        Scene scene = new Scene(root, 400, 300);
        stage.setTitle("Currency Manager");
        stage.setScene(scene);
        stage.show();
    }
}