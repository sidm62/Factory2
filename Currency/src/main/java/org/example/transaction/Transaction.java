package org.example.transaction;

import jakarta.persistence.*;
import org.example.entity.Currency;

@Entity
@Table(name = "transaction")
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private double amount;

    @ManyToOne
    @JoinColumn(name = "source_currency_id") // This creates the Foreign Key
    private Currency sourceCurrency;

    @ManyToOne
    @JoinColumn(name = "target_currency_id") // This creates the Foreign Key
    private Currency targetCurrency;


}