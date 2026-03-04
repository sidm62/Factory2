package java.org.example.entity;

public class Currency {
    private String abbreviation;
    private double exchangeRate;

    public Currency(String abbreviation, double exchangeRate) {
        this.abbreviation = abbreviation;
        this.exchangeRate = exchangeRate;
    }

    public String getAbbreviation() {
        return abbreviation;
    }

    public double getExchangeRate() {
        return exchangeRate;
    }
}
