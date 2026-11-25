package com.marcos.fintech_productservice.dto;

import com.marcos.fintech_productservice.domain.model.TransactionType;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TransactionResponseDTO(Long id, BigDecimal amount, TransactionType type,
                                     LocalDateTime transactionDate, String description,
                                     Long originAccountId, Long destinationAccountId) {}
