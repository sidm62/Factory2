package org.example;

public class AirportController {
    private AirportView view;

    public AirportController(AirportView view){
        this.view = view;
    }

    public void runSimulation(Double endTime) {
        Configuration config = new Configuration();
        SimulationEngine engine = new SimulationEngine(endTime, config);

        engine.scheduleEvent(new Event(0.0, EventType.ARRIVAL_SYSTEM,new Passenger(engine)));

        engine.run();

    }

}
