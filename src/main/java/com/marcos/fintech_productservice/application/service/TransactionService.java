
package com.marcos.fintech_productservice.application.service;

import com.marcos.fintech_productservice.domain.model.Account;
import com.marcos.fintech_productservice.domain.model.Transaction;
import com.marcos.fintech_productservice.domain.model.TransactionType;
import com.marcos.fintech_productservice.domain.port.TransactionRepositoryPort;
import com.marcos.fintech_productservice.dto.TransactionCreateDTO;
import com.marcos.fintech_productservice.dto.TransactionResponseDTO;
import com.marcos.fintech_productservice.mapper.TransactionMapper;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class TransactionService {

    // Attributes
    private final TransactionRepositoryPort transactionRepository;
    private final AccountService accountService;
    private final TransactionMapper transactionMapper;


    // Constructor
    public TransactionService(
            TransactionRepositoryPort transactionRepository,
            AccountService accountService,
            TransactionMapper transactionMapper
    ) {
        this.transactionRepository = transactionRepository;
        this.accountService = accountService;
        this.transactionMapper = transactionMapper;
    }


    // FIND ALL
    public List<TransactionResponseDTO> findAll() {

        return transactionRepository.findAll()
                .stream()
                .map(transactionMapper::toResponseDTO)
                .toList();
    }


    // FIND BY ACCOUNT ID
    public List<TransactionResponseDTO> findByAccountId(Long accountId) {

        return transactionRepository.findByAccountId(accountId)
                .stream()
                .map(transactionMapper::toResponseDTO)
                .toList();
    }


    // TRANSFER
    @Transactional
    public TransactionResponseDTO transfer(
            Long originAccountId,
            Long destinationAccountId,
            BigDecimal amount
    ) {

        if (originAccountId == null || destinationAccountId == null) {
            throw new IllegalArgumentException(
                    "Origin and destination accounts are required"
            );
        }

        if (originAccountId.equals(destinationAccountId)) {
            throw new IllegalArgumentException(
                    "Origin and destination accounts are the same"
            );
        }

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "Amount must be greater than zero"
            );
        }

        Account originAccount =
                accountService.getEntity(originAccountId);

        Account destinationAccount =
                accountService.getEntity(destinationAccountId);

        // VALIDATE CURRENCY
        if (!originAccount.getCurrency().equals(destinationAccount.getCurrency())) {
            throw new IllegalArgumentException(
                    "Transfers between different currencies are not allowed"
            );
        }

        accountService.withdraw(originAccountId, amount);

        accountService.deposit(destinationAccountId, amount);

        Transaction transaction = new Transaction(
                amount,
                TransactionType.TRANSFER,
                LocalDateTime.now(),
                "Transfer between accounts",
                originAccount,
                destinationAccount
        );

        Transaction savedTransaction =
                transactionRepository.save(transaction);

        return transactionMapper.toResponseDTO(savedTransaction);
    }
}


