package org.example;

import javafx.application.Platform;

public class AirportController {
    private AirportView view;

    public AirportController(AirportView view) {
        this.view = view;
    }

    /**
     Käynnistää Simulaation
     */
    public void startSimulation(SimulationEngine engine) {
        Thread simThread = new Thread(() -> {
            try {
                // Pieni viive, jotta UI ehtii asettua
                Thread.sleep(500);
                System.out.println("Controller: Käynnistetään simulaatio...");

                // Suoritetaan simulaatiomoottorin ajo
                engine.run();

                // Kun laskenta on valmis, päivitetään tulokset UI-säikeessä
                Platform.runLater(() -> {
                    view.showFinalResults(
                            engine.getAverageSystemTime(),
                            engine.getTotalPassengersCompleted()
                    );
                });

            } catch (InterruptedException e) {
                System.err.println("Controller: Simulaatiosäie keskeytyi.");
            }
        });

        simThread.setDaemon(true);
        simThread.start();
    }
}