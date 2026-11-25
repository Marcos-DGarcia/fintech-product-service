
package com.marcos.fintech_productservice.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDate;

public record CreditCardCreateDTO(
        @NotNull @Positive Long userId,
        @NotBlank String cardNumber,
        @NotNull @Future LocalDate expirationDate,
        @NotNull @DecimalMin("0.01") BigDecimal creditLimit
) {
}
