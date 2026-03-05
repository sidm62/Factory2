package org.example.controller;

import org.example.dao.CurrencyDao;

public class CurrencyController {

    private CurrencyDao currencyDao = new CurrencyDao();

    public double convert(String from, String to, double amount) {

        try {
            double fromRate = currencyDao.getExchangeRate(from);
            double toRate = currencyDao.getExchangeRate(to);

            return (amount / fromRate) * toRate;

        } catch (Exception e) {
            throw new RuntimeException("Error retrieving exchange rates from database.", e);
        }
    }
}