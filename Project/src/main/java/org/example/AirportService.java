package org.example;

class AirportService {
    public void processPassenger (Passenger passenger) {
        double totalLuggage = passenger.getLuggage() + passenger.getCarryonluggage();
        System.out.println("Processing passenger with " + totalLuggage + " kg of luggage, " +
                "ticket type: " + passenger.getType() + ", flight type: " + passenger.getFlightType());


    String securityLane = switch (passenger.getType()) {
        case ECONOMY -> "Regular Security";
        case BUSINESS, FIRST_CLASS -> "Fast Track Security";
        default -> "Regular Security";
    };

    boolean goTroughCustoms = passenger.getFlightType() == FlightType.INTERNATIONAL;
    double baseSecurityTime = switch (passenger.getType()) {
        case ECONOMY -> 5;
        case BUSINESS -> 3;
        case FIRST_CLASS -> 2;
        default -> 5;


    }


}
