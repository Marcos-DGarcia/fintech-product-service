package com.marcos.fintech_productservice.mapper;

import com.marcos.fintech_productservice.domain.model.Transaction;
import com.marcos.fintech_productservice.dto.TransactionResponseDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TransactionMapper {
    default TransactionResponseDTO toResponseDTO(Transaction transaction) {
        return new TransactionResponseDTO(transaction.getId(), transaction.getAmount(), transaction.getType(), transaction.getTransactionDate(), transaction.getDescription(), transaction.getOriginAccount() == null ? null : transaction.getOriginAccount().getId(), transaction.getDestinationAccount() == null ? null : transaction.getDestinationAccount().getId());
    }
}
