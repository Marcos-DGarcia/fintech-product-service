package com.marcos.fintech_productservice.mapper;

import com.marcos.fintech_productservice.domain.model.Card;
import com.marcos.fintech_productservice.dto.CardResponseDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CardMapper {
    default CardResponseDTO toResponseDTO(Card card) {
        java.math.BigDecimal limit = null, available = null;
        Long accountId = null;
        if (card instanceof com.marcos.fintech_productservice.domain.model.DebitCard debit) accountId = debit.getAccountId();
        if (card instanceof com.marcos.fintech_productservice.domain.model.CreditCard credit) { limit = credit.getCreditLimit(); available = credit.getAvailableCredit(); }
        return new CardResponseDTO(card.getId(), card.getUserId(), card.getClass().getSimpleName(), card.getCardNumber(), card.getExpirationDate(), accountId, limit, available, card.isActive(), card.getCreationDate());
    }
}
