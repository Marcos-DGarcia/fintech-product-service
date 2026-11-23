package com.marcos.fintech_productservice.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table (name = "debit_card")
public class DebitCard extends Card {

    // Attributes
    @Column(name = "account_id" ,nullable = false)
    private Long accountId;

    // Empty constructor
    public DebitCard() {}

    // Constructor
    public DebitCard(Long accountId,
            Long userId,
            boolean active,
            LocalDateTime creationDate,
            String cardNumber,
            LocalDate expirationDate
    ) {
        super(userId, active, creationDate,cardNumber, expirationDate);
        this.accountId = accountId;
    }
    // Getters
    public Long getAccountId() {return accountId;}

    //Setters
    public void setAccountId(Long accountId) {this.accountId = accountId;}

}
