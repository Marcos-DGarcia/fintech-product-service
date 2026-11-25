package com.marcos.fintech_productservice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record AccountCreateDTO (@NotNull @Positive Long userId,
                                @NotBlank String accountNumber,
                                @NotBlank String currency){
}

