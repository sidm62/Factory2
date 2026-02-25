package org.example;



import java.util.Random;

public class Passenger {
    private double luggage;
    private double carryOnLuggage;
    private TicketType ticketType;
    private FlightType flightType;
    private LuggageType checkinLuggageType;

    private static final Random random = new Random();

    public Passenger() {
        this.luggage = 5 + random.nextInt(26);

        this.checkinLuggageType = (this.luggage > 25) ? LuggageType.Oversized : LuggageType.Standard;

        this.flightType = random.nextBoolean() ? FlightType.DOMESTIC : FlightType.INTERNATIONAL;

        TicketType[] ticketTypes = TicketType.values();
        this.ticketType = ticketTypes[random.nextInt(ticketTypes.length)];
        this.carryOnLuggage = generateCarryonWeight();


    }

    private double generateCarryonWeight() {
        switch (ticketType) {
            case ECONOMY:
                return 8 * random.nextDouble();
            case BUSINESS:
                return truncatedNormal(5, 1.5, 0, 8);
            case FIRST_CLASS:
                return truncatedNormal(6, 1.0, 0, 8);
            default:
                return 0;
        }
    }

    private double truncatedNormal(double mean, double std, double min, double max) {
        double value;
        do {
            value = mean + std * random.nextGaussian();
        } while (value < min || value > max);
     return value;
    }


    public double getLuggage() {
        return luggage;
    }

    public TicketType getType() {
        return ticketType;
    }

    public FlightType getFlightType() {
        return flightType;
    }

    public double getCarryonluggage() {
        return carryOnLuggage;
    }
    public LuggageType getLuggageType() {
        return checkinLuggageType;
    }
    public boolean isEligibleForCheckin() {
        if (checkinLuggageType == LuggageType.Oversized) {
            return false;
        }

            return switch (ticketType) {
                case ECONOMY -> random.nextDouble() < 0.3;
                case BUSINESS -> random.nextDouble() < 0.7;
                case FIRST_CLASS -> random.nextDouble() < 0.9;
                default -> false;
            };
        }



    @Override
    public String toString() {
    return ticketType + " passenger, " + luggage + " kg checked luggage, " +
            carryOnLuggage + " kg carry-on, " + checkinLuggageType;

    }
}


