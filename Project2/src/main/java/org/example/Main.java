package org.example;

import javafx.application.Application;
import javafx.application.Platform;

public class Main {

    public static void main(String[] args) {

        Configuration config = new Configuration();
        double simulationEndTime = 400;

        SimulationEngine engine =
                new SimulationEngine(simulationEndTime, config);

        engine.setDebugMode(true);

        // Seed first arrival
        engine.scheduleEvent(new Event(
                0.0,
                EventType.ARRIVAL_SYSTEM,
                new Passenger(engine)
        ));

        AirportView.setEngine(engine);

        // 🔥 Aja simulaatio taustasäikeessä
        Thread simThread = new Thread(() -> {

            engine.run();   // suorittuu nopeasti (ei sleepiä!)

            Platform.runLater(AirportView::startAnimation);
        });

        simThread.start();

        // 🔥 Käynnistä JavaFX
        Application.launch(AirportView.class, args);
    }
}