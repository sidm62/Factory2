package org.example;

class AirportService {
    public void processPassenger(Passenger passenger) {

        String checkinQueue;
        if (passenger.getLuggageType() == LuggageType.Oversized) {
            checkinQueue = "Normal Check-in";
        } else if (passenger.getLuggageType() == LuggageType.Standard) {
            if (passenger.isEligibleForCheckin()) {
                checkinQueue = "Self Check-in";
            }else {
                checkinQueue = "Normal Check-in";
            }
        } else {
                checkinQueue = "No Check-in";
        }

        String securityLane = switch (passenger.getType()) {
            case ECONOMY -> "Regular Security";
            case BUSINESS, FIRST_CLASS -> "Fast Track Security";
            default -> "Regular Security";
        };
        double baseSecurityTime = switch (passenger.getType()) {
            case ECONOMY -> 5;
            case BUSINESS -> 3;
            case FIRST_CLASS -> 2;
            default -> 0;
        };
        double securityTime = baseSecurityTime * (1 + passenger.getCarryonluggage() / 10);


        boolean goThroughCustoms = passenger.getFlightType() == FlightType.INTERNATIONAL;
        double customsMultiplier = switch (passenger.getType()) {
            case ECONOMY -> 1.0;
            case BUSINESS -> 0.85;
            case FIRST_CLASS -> 0.7;

        };
        double customsTime = goThroughCustoms ? 5 * customsMultiplier : 0;
        double totalLuggage = passenger.getLuggage() + passenger.getCarryonluggage();

        System.out.println("Passenger: " + passenger.getType() + ", Flight: " + passenger.getFlightType());
        System.out.println("Check-in queue: " + checkinQueue);
        System.out.println("Security lane: " + securityLane);
        System.out.println("Total luggage: " + totalLuggage + " kg (Carry-on: " + passenger.getCarryonluggage() + " kg)");
        System.out.println("Go through customs? " + (goThroughCustoms ? "Yes" : "No"));
        if (goThroughCustoms) {
            System.out.println("Estimated customs time: " + String.format("%.2f", customsTime) + " min");
        }
        System.out.println("Estimated security time: " + String.format("%.2f", securityTime) + " min");
        System.out.println("---------------------------");


    }
}