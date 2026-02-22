package org.example.module62;



public class CurrencyController {

    private final CurrencyModel model;

    public CurrencyController(CurrencyModel model) {
        this.model = model;

        // Hardcoded currencies (temporary solution as required)
        model.addCurrency(new Currency("USD", "US Dollar", 1.0));
        model.addCurrency(new Currency("EUR", "Euro", 0.92));
        model.addCurrency(new Currency("GBP", "British Pound", 0.79));
        model.addCurrency(new Currency("JPY", "Japanese Yen", 149.5));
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
