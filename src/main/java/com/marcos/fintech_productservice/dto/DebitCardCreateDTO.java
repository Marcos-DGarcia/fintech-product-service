
package com.marcos.fintech_productservice.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDate;

public record DebitCardCreateDTO(
        @NotNull @Positive Long userId,
        @NotNull @Positive Long accountId,
        @NotBlank String cardNumber,
        @NotNull @Future LocalDate expirationDate
) {
}
