package org.example;

import javafx.animation.TranslateTransition;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.util.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;

public class AirportView extends Application {

    private static SimulationEngine sharedEngine;
    private static AirportView instance;

    private SimulationEngine engine;
    private Pane animationPane;
    private TextArea infoArea = new TextArea();

    private static Map<Integer, Runnable> waitingPassengers = new HashMap<>();

    private static final double START_X = 50;
    private static final double START_Y = 280;

    public static void setEngine(SimulationEngine engine) {
        sharedEngine = engine;
    }

    @Override
    public void start(Stage stage) {
        instance = this;
        if (sharedEngine == null) throw new IllegalStateException("Engine not set!");
        this.engine = sharedEngine;

        BorderPane root = new BorderPane();
        animationPane = new Pane();
        animationPane.setPrefSize(1000, 500);
        animationPane.setStyle("-fx-background-color: #f4f4f4; -fx-border-color: #ccc;");

        root.setCenter(animationPane);
        createServicePoints();
        createBottomPanel(root);

        Scene scene = new Scene(root, 1000, 800);
        stage.setTitle("Airport Simulation - Visualizer");
        stage.setScene(scene);
        stage.show();

        // Käynnistetään moottori ensimmäisen kerran omassa säikeessään
        startNewSimulationThread();
    }

    private void startNewSimulationThread() {
        Thread simThread = new Thread(() -> {
            try {
                // Annetaan JavaFX:lle 1 sekunti aikaa päivittää UI ennen simulaation alkua
                Thread.sleep(1000);
                System.out.println("Starting simulation engine...");
                engine.run();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });
        simThread.setDaemon(true); // Sulkeutuu kun ohjelma suljetaan
        simThread.start();
    }

    private void createServicePoints() {
        animationPane.getChildren().addAll(
                createServiceNode(150, 180, "Normal Check-in", Color.LIGHTBLUE),
                createServiceNode(150, 320, "Self Check-in", Color.DEEPSKYBLUE),
                createServiceNode(400, 180, "Regular Security", Color.LIGHTGREEN),
                createServiceNode(400, 320, "Fast Track", Color.GREEN),
                createServiceNode(600, 250, "Customs", Color.PINK),
                createServiceNode(800, 250, "Boarding", Color.ORANGE)
        );
    }

    private StackPane createServiceNode(double x, double y, String label, Color color) {
        Rectangle r = new Rectangle(120, 60, color);
        r.setArcWidth(10); r.setArcHeight(10); r.setStroke(Color.BLACK);
        Label l = new Label(label);
        l.setStyle("-fx-font-weight: bold; -fx-font-size: 10px;");
        StackPane sp = new StackPane(r, l);
        sp.setLayoutX(x); sp.setLayoutY(y);
        return sp;
    }

    public static void animateSinglePassenger(Passenger p) {
        if (instance != null) {
            Platform.runLater(() -> instance.createPassengerAnimation(p));
        }
    }

    private void createPassengerAnimation(Passenger p) {
        Color passengerColor = (p.getTicketType() == TicketType.ECONOMY) ? Color.RED : Color.BLUE;
        Circle node = new Circle(7, passengerColor);
        node.setStroke(Color.BLACK);
        node.setLayoutX(START_X);
        node.setLayoutY(START_Y);

        animationPane.getChildren().add(node);
        animateStep(p, node, 0);
    }

    private void animateStep(Passenger p, Circle node, int stage) {
        double targetX, targetY;
        int nextStage = stage + 1;

        switch (stage) {
            case 0:
                if (p.getCheckinLuggageType() == LuggageType.OVERSIZED || !p.isEligibleForSelfCheckin()) {
                    targetX = 150 + 60; targetY = 180 + 30;
                } else {
                    targetX = 150 + 60; targetY = 320 + 30;
                }
                break;
            case 1:
                if (p.usesFastTrackSecurity()) {
                    targetX = 400 + 60; targetY = 320 + 30;
                } else {
                    targetX = 400 + 60; targetY = 180 + 30;
                }
                break;
            case 2:
                if (p.isInternationalFlight()) {
                    targetX = 600 + 60; targetY = 250 + 30;
                } else {
                    animateStep(p, node, 3);
                    return;
                }
                break;
            case 3:
                targetX = 800 + 60; targetY = 250 + 30;
                break;
            default:
                animationPane.getChildren().remove(node);
                showPassengerInfo(p);
                return;
        }

        double duration = 1.0 / (engine != null ? engine.getSpeedMultiplier() : 1.0);
        TranslateTransition move = new TranslateTransition(Duration.seconds(duration), node);
        move.setToX(targetX - START_X);
        move.setToY(targetY - START_Y);

        move.setOnFinished(e -> {
            if (engine.isStepMode()) {
                waitingPassengers.put(p.getId(), () -> animateStep(p, node, nextStage));
            } else {
                animateStep(p, node, nextStage);
            }
        });
        move.play();
    }

    private void createBottomPanel(BorderPane root) {
        VBox bottom = new VBox(10);
        bottom.setPadding(new Insets(15));
        bottom.setStyle("-fx-background-color: #eee; -fx-border-color: #bbb; -fx-border-width: 1 0 0 0;");

        HBox speedBox = new HBox(10);
        speedBox.setAlignment(Pos.CENTER_LEFT);
        Slider speedSlider = new Slider(1, 20, engine.getSpeedMultiplier());
        speedSlider.setPrefWidth(200);
        speedSlider.valueProperty().addListener((obs, old, val) -> engine.setSpeedMultiplier(val.doubleValue()));
        speedBox.getChildren().addAll(new Label("Animaation nopeus:"), speedSlider);

        HBox controls = new HBox(15);
        controls.setAlignment(Pos.CENTER_LEFT);

        ComboBox<Scenario> scenarioChooser = new ComboBox<>();
        scenarioChooser.getItems().addAll(Scenario.values());
        scenarioChooser.setValue(Scenario.NORMAL);
        scenarioChooser.setOnAction(e -> engine.applyScenario(scenarioChooser.getValue()));

        ToggleButton stepToggle = new ToggleButton("Step Mode");
        Button nextBtn = new Button("Next Event >>");
        nextBtn.setDisable(true);

        // --- REPLAY NAPPI ---
        Button replayBtn = new Button("Replay ↺");
        replayBtn.setStyle("-fx-background-color: #f39c12; -fx-text-fill: white; -fx-font-weight: bold;");

        stepToggle.setOnAction(e -> {
            boolean active = stepToggle.isSelected();
            engine.setStepMode(active);
            nextBtn.setDisable(!active);
            if (!active) releaseWaitingPassengers();
        });

        nextBtn.setOnAction(e -> {
            engine.requestNextStep();
            releaseWaitingPassengers();
        });

        replayBtn.setOnAction(e -> {
            // 1. Pysäytetään moottori ja nollataan se
            engine.resetSimulation();

            // 2. Tyhjennetään käyttöliittymä
            animationPane.getChildren().removeIf(n -> n instanceof Circle);
            infoArea.clear();
            waitingPassengers.clear();
            stepToggle.setSelected(false);
            nextBtn.setDisable(true);

            infoArea.appendText(">>> Simulaatio nollattu. Aloitetaan alusta...\n");

            // 3. Käynnistetään uusi säie
            startNewSimulationThread();
        });

        controls.getChildren().addAll(new Label("Skenaario:"), scenarioChooser, stepToggle, nextBtn, replayBtn);

        infoArea.setEditable(false);
        infoArea.setPrefHeight(120);
        infoArea.setStyle("-fx-font-family: 'Courier New';");

        bottom.getChildren().addAll(speedBox, controls, new Label("Tapahtumaloki:"), infoArea);
        root.setBottom(bottom);
    }

    private void releaseWaitingPassengers() {
        new ArrayList<>(waitingPassengers.values()).forEach(Runnable::run);
        waitingPassengers.clear();
    }

    private void showPassengerInfo(Passenger p) {
        Platform.runLater(() -> {
            infoArea.appendText(String.format("[%03d] %s | Valmis ajassa: %.1f\n",
                    p.getId(), p.getTicketType(), Clock.getInstance().getTime()));
            infoArea.setScrollTop(Double.MAX_VALUE);
        });
    }
}