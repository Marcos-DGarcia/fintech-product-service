package com.marcos.fintech_productservice.dto;
import com.marcos.fintech_productservice.domain.model.TransactionType;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;

public record TransactionCreateDTO(@NotNull @DecimalMin("0.01") BigDecimal amount,
                                   @NotNull TransactionType type,
                                   @Positive Long originAccountId,
                                   @Positive Long destinationAccountId,
                                   String description) {

}
