package com.marcos.fintech_productservice.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record CardResponseDTO(Long id, Long userId, String cardType, String cardNumber,
                              LocalDate expirationDate, Long accountId, BigDecimal creditLimit,
                              BigDecimal availableCredit, boolean active, LocalDateTime creationDate) {}
