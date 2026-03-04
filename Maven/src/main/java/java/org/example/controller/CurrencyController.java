package java.org.example.controller;

import org.example.dao.CurrencyDao;
import java.sql.SQLException;

public class CurrencyController {

    private CurrencyDao currencyDao = new CurrencyDao();

    public double convert(String from, String to, double amount) throws SQLException {

        double fromRate = currencyDao.getExchangeRate(from);
        double toRate = currencyDao.getExchangeRate(to);

        return (amount / fromRate) * toRate;
    }
}