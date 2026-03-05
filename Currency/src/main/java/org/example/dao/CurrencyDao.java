package org.example.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import org.example.connection.MariaDBconnection;
import org.example.entity.Currency;

public class CurrencyDao {

    public double getExchangeRate(String abbreviation) {

        EntityManager em = MariaDBconnection.getEntityManager();

        try {
            return em.createQuery(
                            "SELECT c.exchangeRate FROM Currency c WHERE c.abbreviation = :abbr",
                            Double.class)
                    .setParameter("abbr", abbreviation)
                    .getSingleResult();

        } catch (NoResultException e) {
            throw new RuntimeException("Currency not found: " + abbreviation);
        } finally {
            em.close();
        }
    }
}