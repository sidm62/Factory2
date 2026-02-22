package org.example;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CurrencyModel {

    private final List<Currency> currencies = new ArrayList<>();

    public void addCurrency(Currency currency) {
        currencies.add(currency);
    }

    public List<Currency> getCurrencies() {
        return currencies;
    }

    // Load currencies from MariaDB
    public void loadFromDatabase(String url, String user, String password) {
        currencies.clear(); // clear old data

        try (Connection conn = DriverManager.getConnection(url, user, password);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT abbreviation, name, rate_to_usd FROM currency")) {

            while (rs.next()) {
                String code = rs.getString("abbreviation");
                String name = rs.getString("name");
                double rate = rs.getDouble("rate_to_usd");
                currencies.add(new Currency(code, name, rate));
            }

        } catch (SQLException e) {
            e.printStackTrace();
            System.err.println("Failed to load currencies from database!");
        }
    }
}