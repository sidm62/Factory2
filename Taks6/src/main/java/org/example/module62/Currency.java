package org.example.module62;

public class Currency {
    private final String code;
    private final String name;
    private final double RateToUSD;


    public Currency(String code, String name, double rateToUSD) {
        this.code = code;
        this.name = name;
        this.RateToUSD = rateToUSD;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getRateToUSD() {
        return RateToUSD;
    }

        @Override
    public String toString() {
        return code + " - " + name;

    }
}

