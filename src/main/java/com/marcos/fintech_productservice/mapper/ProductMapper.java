package com.marcos.fintech_productservice.mapper;

import com.marcos.fintech_productservice.domain.model.*;
import com.marcos.fintech_productservice.dto.ProductResponseDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    default ProductResponseDTO toResponseDTO(Product product) {
        String type = product.getClass().getSimpleName();
        String accountNumber = null, currency = null, cardNumber = null;
        java.math.BigDecimal balance = null, creditLimit = null, availableCredit = null;
        java.time.LocalDate expiration = null; Long accountId = null;
        if (product instanceof Account account) { accountNumber = account.getAccountNumber(); balance = account.getBalance(); currency = account.getCurrency(); }
        if (product instanceof Card card) { cardNumber = card.getCardNumber(); expiration = card.getExpirationDate(); }
        if (product instanceof DebitCard card) { accountId = card.getAccountId(); }
        if (product instanceof CreditCard card) { creditLimit = card.getCreditLimit(); availableCredit = card.getAvailableCredit(); }
        return new ProductResponseDTO(product.getId(), product.getUserId(), type, product.isActive(), product.getCreationDate(), accountNumber, balance, currency, cardNumber, expiration, accountId, creditLimit, availableCredit);
    }
}

