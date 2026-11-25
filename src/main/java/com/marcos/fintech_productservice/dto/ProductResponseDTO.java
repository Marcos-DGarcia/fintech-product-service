package com.marcos.fintech_productservice.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record ProductResponseDTO (Long id, Long userId, String productType,
                                  boolean active, LocalDateTime creationDate,
                                  String accountNumber, BigDecimal balance,
                                  String currency, String cardNumber,
                                  LocalDate expirationDate, Long accountId,
                                  BigDecimal creditLimit,
                                  BigDecimal availableCredit){
}









