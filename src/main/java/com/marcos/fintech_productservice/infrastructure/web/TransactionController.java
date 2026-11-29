
package com.marcos.fintech_productservice.infrastructure.web;

import com.marcos.fintech_productservice.application.service.TransactionService;
import com.marcos.fintech_productservice.domain.model.TransactionType;
import com.marcos.fintech_productservice.dto.TransactionCreateDTO;
import com.marcos.fintech_productservice.dto.TransactionResponseDTO;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Tag(
        name = "Transactions",
        description = "Operations related to financial transactions"
)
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
    @Operation(
            summary = "Transfer money between accounts",
            description = "Transfers an amount from an origin account to a destination account. Only TRANSFER transaction types are allowed"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Transfer completed successfully"
    )
    @ApiResponse(
            responseCode = "400",
            description = "Invalid transfer data or unsupported transaction type"
    )
    @ApiResponse(
            responseCode = "404",
            description = "Origin or destination account not found"
    )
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
    @Operation(
            summary = "List all transactions",
            description = "Returns all financial transactions registered in the system"
    )
    @ApiResponse(
            responseCode = "200",
            description = "List of transactions returned successfully"
    )
    @GetMapping
    public List<TransactionResponseDTO> findAll() {

        return transactionService.findAll();
    }


    // FIND BY ACCOUNT ID
    @Operation(
            summary = "Find transactions by account",
            description = "Returns all transactions associated with the provided account id"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Transactions returned successfully"
    )
    @GetMapping("/account/{accountId}")
    public List<TransactionResponseDTO> findByAccount(

            @Parameter(
                    description = "Account id",
                    example = "1"
            )
            @PathVariable Long accountId

    ) {

        return transactionService.findByAccountId(accountId);
    }

}
