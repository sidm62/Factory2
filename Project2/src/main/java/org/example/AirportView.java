package org.example;

import javafx.animation.SequentialTransition;
import javafx.animation.TranslateTransition;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.util.Duration;
import org.example.ServicePoint;

import java.util.List;

public class AirportView extends Application {

    private static SimulationEngine sharedEngine;
    private static AirportView instance;

    private SimulationEngine engine;

    private Pane animationPane;
    private TextArea infoArea = new TextArea();

    private static final double TIME_SCALE = 0.5; // animaation nopeus

    public static void setEngine(SimulationEngine engine) {
        sharedEngine = engine;
    }

    @Override
    public void start(Stage stage) {

        instance = this;

        if (sharedEngine == null) {
            throw new IllegalStateException("Engine not set!");
        }

        this.engine = sharedEngine;

        BorderPane root = new BorderPane();

        animationPane = new Pane();
        animationPane.setPrefSize(1000, 500);

        root.setCenter(animationPane);

        createServicePoints();
        createBottomPanel(root);

        Scene scene = new Scene(root, 1000, 700);
        stage.setTitle("Airport Simulation");
        stage.setScene(scene);
        stage.show();
    }

    // =====================================================
    // SERVICE POINT RECTANGLES
    // =====================================================

    private void createServicePoints() {

        animationPane.getChildren().addAll(

                createRect(150, 180, Color.LIGHTBLUE),     // Normal Check-in
                createRect(150, 320, Color.DEEPSKYBLUE),   // Self Check-in
                createRect(400, 180, Color.LIGHTGREEN),    // Regular Security
                createRect(400, 320, Color.GREEN),         // Fast Track
                createRect(600, 250, Color.PINK),          // Customs
                createRect(800, 250, Color.ORANGE)         // Boarding
        );
    }

    private Rectangle createRect(double x, double y, Color color) {
        Rectangle r = new Rectangle(x, y, 120, 60);
        r.setFill(color);
        return r;
    }

    // =====================================================
    // ANIMATION
    // =====================================================

    public static void startAnimation() {
        if (instance != null) {
            instance.animatePassengers();
        }
    }

    private void animatePassengers() {

        List<Passenger> passengers = engine.getAllPassengers();

        System.out.println("Passengers: " + passengers.size());

        for (Passenger p : passengers) {

            if (p.getDepartureTime() <= 0) continue;

            Circle node = new Circle(6, Color.RED);

            double startX = 50;
            double startY = 280;

            node.setLayoutX(startX);
            node.setLayoutY(startY);

            animationPane.getChildren().add(node);

            SequentialTransition sequence = new SequentialTransition();

            double currentX = startX;
            double currentY = startY;

            double[] pos;

            pos = addMove(sequence, node, currentX, currentY,
                    210, 210,
                    p.getServiceCompletionTimeFor(ServicePoint.NORMAL_CHECKIN));
            currentX = pos[0];
            currentY = pos[1];

            pos = addMove(sequence, node, currentX, currentY,
                    210, 350,
                    p.getServiceCompletionTimeFor(ServicePoint.SELF_CHECKIN));
            currentX = pos[0];
            currentY = pos[1];

            pos = addMove(sequence, node, currentX, currentY,
                    460, 210,
                    p.getServiceCompletionTimeFor(ServicePoint.REGULAR_SECURITY));
            currentX = pos[0];
            currentY = pos[1];

            pos = addMove(sequence, node, currentX, currentY,
                    460, 350,
                    p.getServiceCompletionTimeFor(ServicePoint.FASTTRACK_SECURITY));
            currentX = pos[0];
            currentY = pos[1];

            pos = addMove(sequence, node, currentX, currentY,
                    660, 280,
                    p.getServiceCompletionTimeFor(ServicePoint.CUSTOMS));
            currentX = pos[0];
            currentY = pos[1];

            pos = addMove(sequence, node, currentX, currentY,
                    860, 280,
                    p.getServiceCompletionTimeFor(ServicePoint.BOARDING));
            currentX = pos[0];
            currentY = pos[1];

            sequence.setOnFinished(e -> showPassengerInfo(p));

            sequence.play();
        }
    }

    private double[] addMove(SequentialTransition sequence,
                             Circle node,
                             double fromX,
                             double fromY,
                             double toX,
                             double toY,
                             double serviceTime) {

        if (serviceTime <= 0) {
            return new double[]{fromX, fromY};
        }

        TranslateTransition move =
                new TranslateTransition(Duration.seconds(1), node);

        move.setToX(toX - fromX);
        move.setToY(toY - fromY);

        sequence.getChildren().add(move);

        return new double[]{toX, toY};
    }

    // =====================================================
    // BOTTOM PANEL
    // =====================================================

    private void createBottomPanel(BorderPane root) {

        VBox bottom = new VBox(10);
        bottom.setPadding(new Insets(10));
        bottom.setPrefHeight(250);

        infoArea.setEditable(false);
        infoArea.setPrefHeight(200);

        VBox.setVgrow(infoArea, Priority.ALWAYS);

        Slider speedSlider = new Slider(0.5, 5, 1);
        speedSlider.setShowTickLabels(true);
        speedSlider.setShowTickMarks(true);

        speedSlider.valueProperty().addListener((obs, oldVal, newVal) -> {
            engine.setSpeedMultiplier(newVal.doubleValue());
        });

        bottom.getChildren().addAll(
                new Label("Animation Speed"),
                speedSlider,
                new Label("Completed Passengers"),
                infoArea
        );

        root.setBottom(bottom);
    }

    private void showPassengerInfo(Passenger p) {

        Platform.runLater(() -> {

            infoArea.appendText(
                    "Passenger " + p.getId() +
                            " | Ticket: " + p.getTicketType() +
                            " | Flight: " + p.getFlightType() +
                            " | Journey: " +
                            String.format("%.2f", p.getTotalJourneyTime()) +
                            "\n"
            );

        });
    }
}