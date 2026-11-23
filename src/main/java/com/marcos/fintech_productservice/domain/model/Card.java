package com.marcos.fintech_productservice.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table (name = "cards")
public abstract class Card extends Product {

    // Attributes
    @Column(name = "card_number", nullable = false, unique = true)
    private String cardNumber;

    @Column(name = "expiration_date", nullable = false)
    private LocalDate expirationDate;

    // Empty constructor
    public Card() {}

    // Constructor
    public Card(
            Long userId,
            boolean active,
            LocalDateTime creationDate,
            String cardNumber,
            LocalDate expirationDate
    ) {
        super(userId, active, creationDate);
        this.cardNumber = cardNumber;
        this.expirationDate = expirationDate;
    }
    // Getters
    public String getCardNumber() {return cardNumber;}
    public LocalDate getExpirationDate() {return expirationDate;}

    //Setters
    public void setCardNumber(String cardNumber) {this.cardNumber = cardNumber;}
    public void setExpirationDate(LocalDate expirationDate) {this.expirationDate = expirationDate;}
}
