package com.marcos.fintech_productservice.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table (name = "credit_cards")

public class CreditCard extends Card {

    // Attributes
    @Column(name = "credit_limit", nullable = false)
    private BigDecimal creditLimit;

    @Column(name = "available_credit", nullable = false)
    private BigDecimal availableCredit;

    // Empty constructor
    public CreditCard() {}

    // Constructor
    public CreditCard(BigDecimal creditLimit, BigDecimal availableCredit,
            Long userId,
            boolean active,
            LocalDateTime creationDate,
            String cardNumber,
            LocalDate expirationDate
    ) {
        super(userId, active, creationDate, cardNumber, expirationDate);
        this.creditLimit = creditLimit;
        this.availableCredit = availableCredit;

    }

    // Getters
    public BigDecimal getCreditLimit() {return creditLimit;}
    public BigDecimal getAvailableCredit() {return availableCredit;}

    //Setters
    public void setCreditLimit(BigDecimal creditLimit) {this.creditLimit = creditLimit;}
    public void setAvailableCredit(BigDecimal availableCredit) {this.availableCredit = availableCredit;}
}
