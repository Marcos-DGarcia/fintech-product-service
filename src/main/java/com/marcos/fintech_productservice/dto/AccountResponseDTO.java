package com.marcos.fintech_productservice.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record AccountResponseDTO (Long id,
                                  Long userId,
                                  String accountNumber,
                                  BigDecimal balance,
                                  String currency,
                                  boolean active,
                                  LocalDateTime creationDate) {
}
