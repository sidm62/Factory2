package org.example.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "currency")
public class Currency {

    @Id
    @Column(name = "abbreviation")
    private String abbreviation;

    @Column(name = "exchange_rate")
    private double exchangeRate;

    // REQUIRED by JPA
    public Currency() {
    }

    public Currency(String abbreviation, double exchangeRate) {
        this.abbreviation = abbreviation;
        this.exchangeRate = exchangeRate;
    }

    public String getAbbreviation() {
        return abbreviation;
    }

    public void setAbbreviation(String abbreviation) {
        this.abbreviation = abbreviation;
    }

    public double getExchangeRate() {
        return exchangeRate;
    }

    public void setExchangeRate(double exchangeRate) {
        this.exchangeRate = exchangeRate;
    }
}