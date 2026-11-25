
package com.marcos.fintech_productservice.infrastructure.web;

import com.marcos.fintech_productservice.application.service.AccountService;
import com.marcos.fintech_productservice.dto.AccountCreateDTO;
import com.marcos.fintech_productservice.dto.AccountResponseDTO;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.List;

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
    @PostMapping
    public AccountResponseDTO create(
            @Valid @RequestBody AccountCreateDTO dto
    ) {
        return accountService.create(dto);
    }


    // FIND ALL
    @GetMapping
    public List<AccountResponseDTO> findAll() {

        return accountService.findAll();
    }


    // FIND BY ID
    @GetMapping("/{id}")
    public AccountResponseDTO findById(@PathVariable Long id) {

        return accountService.findById(id);
    }


    // FIND BY USER ID
    @GetMapping("/user/{userId}")
    public List<AccountResponseDTO> findByUser(
            @PathVariable Long userId
    ) {
        return accountService.findByUserId(userId);
    }


    // DEPOSIT
    @PostMapping("/{id}/deposit")
    public AccountResponseDTO deposit(
            @PathVariable Long id,
            @RequestParam BigDecimal amount
    ) {

        accountService.deposit(id, amount);

        return accountService.findById(id);
    }


    // WITHDRAW
    @PostMapping("/{id}/withdraw")
    public AccountResponseDTO withdraw(
            @PathVariable Long id,
            @RequestParam BigDecimal amount
    ) {

        accountService.withdraw(id, amount);

        return accountService.findById(id);
    }

}
