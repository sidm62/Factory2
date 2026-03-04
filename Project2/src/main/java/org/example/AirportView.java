package org.example;

import javafx.application.Application;
import javafx.beans.property.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class AirportView extends Application {

    private static SimulationEngine sharedEngine;
    private SimulationEngine engine;

    public AirportView() {}

    public static void setEngine(SimulationEngine engine) {
        sharedEngine = engine;
    }


    @Override
    public void start(Stage primaryStage) {

        this.engine = sharedEngine;

        TextArea area = new TextArea();
        area.setEditable(false);
        area.setPrefSize(1200, 700);
        area.setStyle("-fx-font-family: monospace;");

        area.setText(generateFullPassengerReport());

        Scene scene = new Scene(area);
        primaryStage.setTitle("All Passenger Data");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private String generateFullPassengerReport() {

        StringBuilder sb = new StringBuilder();

        sb.append("=========== ALL PASSENGERS ===========\n\n");

        for (Passenger p : engine.getAllPassengers()) {

            sb.append("--------------------------------------------------\n");
            sb.append("Passenger ID: ").append(p.getId()).append("\n");
            sb.append("Flight Type: ").append(p.getFlightType()).append("\n");
            sb.append("Ticket Type: ").append(p.getTicketType()).append("\n");
            sb.append("Check-in Luggage: ").append(p.getCheckinLuggageType()).append("\n");
            sb.append("Carry-on Weight: ")
                    .append(String.format("%.2f", p.getCarryOnWeight())).append("\n");
            sb.append("Self Check-in Eligible: ")
                    .append(p.isEligibleForSelfCheckin() ? "Yes" : "No").append("\n");

            sb.append("Arrival Time: ")
                    .append(String.format("%.2f", p.getSystemArrivalTime())).append("\n");

            sb.append("Departure Time: ")
                    .append(String.format("%.2f", p.getDepartureTime())).append("\n");

            sb.append("Total Journey Time: ")
                    .append(String.format("%.2f", p.getTotalJourneyTime())).append("\n");

            sb.append("\nSERVICE HISTORY:\n");

            for (String service : p.getQueueEntryHistory().keySet()) {

                sb.append("  ").append(service).append("\n");

                sb.append("    Queue Entry: ")
                        .append(String.format("%.2f",
                                p.getQueueEntryTimeFor(service))).append("\n");

                sb.append("    Service Start: ")
                        .append(String.format("%.2f",
                                p.getServiceStartTimeFor(service))).append("\n");

                sb.append("    Service Completion: ")
                        .append(String.format("%.2f",
                                p.getServiceCompletionTimeFor(service))).append("\n");
            }

            sb.append("\n\n");
        }

        return sb.toString();
    }
}