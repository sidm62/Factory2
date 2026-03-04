package org.example;

import javafx.application.Application;

public class Main  {
    public static void main(String[] args) {

        Configuration config = new Configuration();
        double simulationEndTime = 120.0;
        SimulationEngine engine = new SimulationEngine(simulationEndTime, config);

        engine.setDebugMode(false);
        engine.scheduleEvent(new Event(0.0, EventType.ARRIVAL_SYSTEM, new Passenger(engine)));

        engine.run();


        AirportView.setEngine(engine);
        AirportView.launch(AirportView.class, args);
    }
}