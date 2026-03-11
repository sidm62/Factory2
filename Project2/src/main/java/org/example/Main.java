package org.example;

import javafx.application.Application;
import javafx.application.Platform;

public class Main {

    public static void main(String[] args) {
        Configuration config = new Configuration();
        double simulationEndTime = 400;

        SimulationEngine engine = new SimulationEngine(simulationEndTime, config);
        engine.setDebugMode(true);

        // Seed first arrival
        engine.scheduleEvent(new Event(
                0.0,
                EventType.ARRIVAL_SYSTEM,
                new Passenger(engine)
        ));

        engine.setSpeedMultiplier(1.0);
        AirportView.setEngine(engine);

        // 🔥 Aja simulaatio taustasäikeessä
        Thread simThread = new Thread(() -> {
            try {
                Thread.sleep(2000);
                System.out.println("Starting simulation engine...");

                // 1. Aja simulaatio loppuun asti
                engine.run();

                // 2. KUN simulaatio on valmis, päivitä tulokset käyttöliittymään
                Platform.runLater(() -> {
                    // Oletetaan, että lisäät tämän metodin AirportView-luokkaan
                    AirportView.getInstance().showFinalResults(
                            engine.getAverageSystemTime(),
                            engine.getTotalPassengersCompleted()
                    );
                    System.out.println("Simulaatio valmis ja tulokset päivitetty näkymään.");
                });

            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        simThread.setDaemon(true);
        simThread.start();

        // Käynnistä JavaFX
        Application.launch(AirportView.class, args);
    }
}