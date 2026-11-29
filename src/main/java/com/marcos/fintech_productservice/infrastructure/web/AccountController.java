
package com.marcos.fintech_productservice.infrastructure.web;

import com.marcos.fintech_productservice.application.service.AccountService;
import com.marcos.fintech_productservice.dto.AccountCreateDTO;
import com.marcos.fintech_productservice.dto.AccountResponseDTO;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@Tag(
        name = "Accounts",
        description = "Operations related to bank accounts"
)
@RestController
@RequestMapping("/accounts")
public class AccountController {

    // Attributes
    private final AccountService accountService;


    // Constructor
    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }


    // CREATE
    @Operation(
            summary = "Create an account",
            description = "Creates a new bank account associated with a user"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Account created successfully"
    )
    @ApiResponse(
            responseCode = "400",
            description = "Invalid account data"
    )
    @PostMapping
    public AccountResponseDTO create(
            @Valid @RequestBody AccountCreateDTO dto
    ) {

        return accountService.create(dto);
    }


    // FIND ALL
    @Operation(
            summary = "List all accounts",
            description = "Returns all bank accounts registered in the system"
    )
    @ApiResponse(
            responseCode = "200",
            description = "List of accounts returned successfully"
    )
    @GetMapping
    public List<AccountResponseDTO> findAll() {

        return accountService.findAll();
    }


    // FIND BY ID
    @Operation(
            summary = "Find an account by id",
            description = "Returns the bank account corresponding to the provided id"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Account found"
    )
    @ApiResponse(
            responseCode = "404",
            description = "Account not found"
    )
    @GetMapping("/{id}")
    public AccountResponseDTO findById(

            @Parameter(
                    description = "Account id",
                    example = "1"
            )
            @PathVariable Long id

    ) {

        return accountService.findById(id);
    }


    // FIND BY USER ID
    @Operation(
            summary = "Find accounts by user",
            description = "Returns all bank accounts associated with the provided user id"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Accounts returned successfully"
    )
    @GetMapping("/user/{userId}")
    public List<AccountResponseDTO> findByUser(

            @Parameter(
                    description = "User id",
                    example = "1"
            )
            @PathVariable Long userId

    ) {

        return accountService.findByUserId(userId);
    }


    // DEACTIVATE ACCOUNTS BY USER ID
    @Operation(
            summary = "Deactivate accounts by user",
            description = "Deactivates all accounts associated with a user if their balances are zero"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Accounts deactivated successfully"
    )
    @ApiResponse(
            responseCode = "409",
            description = "One or more accounts have a non-zero balance"
    )
    @PutMapping("/user/{userId}/deactivate")
    public void deactivateByUserId(

            @Parameter(
                    description = "User id",
                    example = "1"
            )
            @PathVariable Long userId

    ) {

        accountService.deactivateByUserId(userId);
    }


    // DEPOSIT
    @Operation(
            summary = "Deposit money into an account",
            description = "Adds the specified amount to the account balance"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Deposit completed successfully"
    )
    @ApiResponse(
            responseCode = "400",
            description = "Invalid deposit amount"
    )
    @ApiResponse(
            responseCode = "404",
            description = "Account not found"
    )
    @PostMapping("/{id}/deposit")
    public AccountResponseDTO deposit(

            @Parameter(
                    description = "Account id",
                    example = "1"
            )
            @PathVariable Long id,

            @Parameter(
                    description = "Amount to deposit",
                    example = "1500.00"
            )
            @RequestParam BigDecimal amount

    ) {

        accountService.deposit(id, amount);

        return accountService.findById(id);
    }


    // WITHDRAW
    @Operation(
            summary = "Withdraw money from an account",
            description = "Subtracts the specified amount from the account balance"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Withdrawal completed successfully"
    )
    @ApiResponse(
            responseCode = "400",
            description = "Invalid withdrawal amount or insufficient funds"
    )
    @ApiResponse(
            responseCode = "404",
            description = "Account not found"
    )
    @PostMapping("/{id}/withdraw")
    public AccountResponseDTO withdraw(

            @Parameter(
                    description = "Account id",
                    example = "1"
            )
            @PathVariable Long id,

            @Parameter(
                    description = "Amount to withdraw",
                    example = "500.00"
            )
            @RequestParam BigDecimal amount

    ) {

        accountService.withdraw(id, amount);

        return accountService.findById(id);
    }

}
