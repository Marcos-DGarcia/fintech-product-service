package com.marcos.fintech_productservice.domain.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table (name = "products")
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Product {

    // Attributes
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private Long userId;
    @Column(name = "is_active", nullable = false)
    private boolean active;
    @Column(name = "creation_date", nullable = false)
    private LocalDateTime creationDate;

    // Empty constructor
    public Product() { }

    // Constructor
    public Product(Long userId, boolean active, LocalDateTime creationDate) {
        this.userId = userId;
        this.active = active;
        this.creationDate = creationDate;
    }

    // Getters
    public Long getId() { return id; }
    public Long getUserId() { return userId; }
    public boolean isActive() { return active; }
    public LocalDateTime getCreationDate() { return creationDate; }

    // Setters
    public void setUserId(Long userId) { this.userId = userId; }
    public void setActive(boolean active) { this.active = active; }
    public void setCreationDate(LocalDateTime creationDate) { this.creationDate = creationDate; }

    // Methods
    public void activate() { this.active = true; }
    public void deactivate() { this.active = false; }
}
