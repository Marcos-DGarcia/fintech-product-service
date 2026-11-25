
package com.marcos.fintech_productservice.infrastructure.web;

import com.marcos.fintech_productservice.application.service.TransactionService;
import com.marcos.fintech_productservice.domain.model.TransactionType;
import com.marcos.fintech_productservice.dto.TransactionCreateDTO;
import com.marcos.fintech_productservice.dto.TransactionResponseDTO;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    // Attributes
    private final TransactionService transactionService;


    // Constructor
    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }


    // TRANSFER
    @PostMapping
    public TransactionResponseDTO transfer(
            @Valid @RequestBody TransactionCreateDTO dto
    ) {

        if (dto.type() != TransactionType.TRANSFER) {
            throw new IllegalArgumentException(
                    "Only transfers are allowed"
            );
        }

        return transactionService.transfer(
                dto.originAccountId(),
                dto.destinationAccountId(),
                dto.amount()
        );
    }


    // FIND ALL
    @GetMapping
    public List<TransactionResponseDTO> findAll() {

        return transactionService.findAll();
    }


    // FIND BY ACCOUNT ID
    @GetMapping("/account/{accountId}")
    public List<TransactionResponseDTO> findByAccount(
            @PathVariable Long accountId
    ) {

        return transactionService.findByAccountId(accountId);
    }

}
