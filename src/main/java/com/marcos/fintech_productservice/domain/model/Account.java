
package com.marcos.fintech_productservice.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "accounts")
public class Account extends Product {

    // Attributes
    @Column(name = "account_number", nullable = false, unique = true)
    private String accountNumber;

    @Column(nullable = false)
    private BigDecimal balance;

    @Column(nullable = false)
    private String currency;


    // Empty constructor
    public Account() {
    }


    // Constructor
    public Account(
            Long userId,
            boolean active,
            LocalDateTime creationDate,
            String accountNumber,
            BigDecimal balance,
            String currency
    ) {
        super(userId, active, creationDate);
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.currency = currency;
    }


    // Getters
    public String getAccountNumber() {
        return accountNumber;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public String getCurrency() {
        return currency;
    }


    // Setters
    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

}
