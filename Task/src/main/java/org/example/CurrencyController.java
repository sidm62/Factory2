package org.example;



public class CurrencyController {

    private final CurrencyModel model;

    public CurrencyController(CurrencyModel model) {
        this.model = model;
    }

    public double convert(double amount, Currency from, Currency to) {

        // Convert to USD first
        double amountInUSD = amount / from.getRateToUSD();

        // Convert from USD to target
        return amountInUSD * to.getRateToUSD();
    }

    public CurrencyModel getModel() {
        return model;
    }
}
