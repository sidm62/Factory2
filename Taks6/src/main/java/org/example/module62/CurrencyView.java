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

        stage.setTitle("Currency Converter");

        Label instructions = new Label("Enter amount, choose currencies, and press Convert.");

        Label amountLabel = new Label("Amount:");
        TextField amountField = new TextField();

        Label fromLabel = new Label("From Currency:");
        ComboBox<Currency> fromBox = new ComboBox<>();

        Label toLabel = new Label("To Currency:");
        ComboBox<Currency> toBox = new ComboBox<>();

        Label resultLabel = new Label("Converted Amount:");
        TextField resultField = new TextField();
        resultField.setEditable(false);

        Button convertButton = new Button("Convert");

        fromBox.getItems().addAll(controller.getModel().getCurrencies());
        toBox.getItems().addAll(controller.getModel().getCurrencies());

        // Prevent letters in amount field
        amountField.textProperty().addListener((obs, oldVal, newVal) -> {
            if (!newVal.matches("\\d*(\\.\\d*)?")) {
                amountField.setText(oldVal);
            }
        });

        convertButton.setOnAction(e -> {
            try {
                if (amountField.getText().isEmpty()) {
                    throw new IllegalArgumentException("Please enter an amount.");
                }

                double amount = Double.parseDouble(amountField.getText());

                Currency from = fromBox.getValue();
                Currency to = toBox.getValue();

                if (from == null || to == null) {
                    throw new IllegalArgumentException("Please select both currencies.");
                }

                double result = controller.convert(amount, from, to);

                resultField.setText(String.format("%.2f", result));

            } catch (Exception ex) {
                showError(ex.getMessage());
            }
        });

        GridPane grid = new GridPane();
        grid.setPadding(new Insets(20));
        grid.setHgap(10);
        grid.setVgap(10);

        grid.add(instructions, 0, 0, 2, 1);
        grid.add(amountLabel, 0, 1);
        grid.add(amountField, 1, 1);
        grid.add(fromLabel, 0, 2);
        grid.add(fromBox, 1, 2);
        grid.add(toLabel, 0, 3);
        grid.add(toBox, 1, 3);
        grid.add(convertButton, 0, 4);
        grid.add(resultLabel, 0, 5);
        grid.add(resultField, 1, 5);

        Scene scene = new Scene(grid, 400, 350);

        // CSS styling
        scene.getStylesheets().add(getClass().getResource("/style.css").toExternalForm());

        stage.setScene(scene);
        stage.show();
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
