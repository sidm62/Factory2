package org.example;

import javafx.application.Platform;

public class AirportController {
    private AirportView view;

    public AirportController(AirportView view){
        this.view = view;
    }

    public void runSimulation(Double endTime) {
        Configuration config = new Configuration();
        SimulationEngine engine = new SimulationEngine(endTime, config);

        // 1. Luodaan uusi säie (Thread), jotta UI ei jäädy
        Thread simulationThread = new Thread(() -> {
            try {
                // Alustetaan ensimmäinen tapahtuma
                engine.scheduleEvent(new Event(0.0, EventType.ARRIVAL_SYSTEM, new Passenger(engine)));

                // 2. Ajetaan simulaatio
                engine.run();

                // 3. Kun simulaatio on valmis, päivitetään UI (huom! Platform.runLater)
                Platform.runLater(() -> {
                    view.showFinalResults(engine.getAverageSystemTime(), engine.totalPassengersCompleted);
                    System.out.println("Simulaatio valmis ja tulokset viety CSV-tiedostoihin.");
                });

            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        // Käynnistetään taustasäie
        simulationThread.setDaemon(true); // Sulkeutuu automaattisesti, jos ohjelma suljetaan
        simulationThread.start();
    }
}