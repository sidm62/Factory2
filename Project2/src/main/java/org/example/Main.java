package org.example;

import javafx.application.Application;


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
        engine.setSpeedMultiplier(1.0);
        AirportView.setEngine(engine);

        // 🔥 Aja simulaatio taustasäikeessä
        Thread simThread = new Thread(() -> {
            try {
                // Annetaan JavaFX:lle 2 sekuntia aikaa käynnistyä ja avata ikkuna
                Thread.sleep(2000);

                System.out.println("Starting simulation engine...");
                engine.run();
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