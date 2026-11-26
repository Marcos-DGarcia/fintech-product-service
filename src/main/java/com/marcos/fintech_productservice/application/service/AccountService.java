
package com.marcos.fintech_productservice.application.service;

import com.marcos.fintech_productservice.domain.model.Account;
import com.marcos.fintech_productservice.domain.port.AccountRepositoryPort;
import com.marcos.fintech_productservice.dto.AccountCreateDTO;
import com.marcos.fintech_productservice.dto.AccountResponseDTO;
import com.marcos.fintech_productservice.exception.AccountHasBalanceException;
import com.marcos.fintech_productservice.exception.AccountInactiveException;
import com.marcos.fintech_productservice.exception.AccountNotFoundException;
import com.marcos.fintech_productservice.exception.InsufficientFundsException;
import com.marcos.fintech_productservice.mapper.AccountMapper;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class AccountService {

    // Attributes
    private final AccountRepositoryPort accountRepository;
    private final AccountMapper accountMapper;


    // Constructor
    public AccountService(
            AccountRepositoryPort accountRepository,
            AccountMapper accountMapper
    ) {
        this.accountRepository = accountRepository;
        this.accountMapper = accountMapper;
    }


    // CREATE
    public AccountResponseDTO create(AccountCreateDTO dto) {

        if (accountRepository.findByAccountNumber(dto.accountNumber()).isPresent()) {
            throw new IllegalArgumentException(
                    "Account number already exists"
            );
        }

        String currency = dto.currency().toUpperCase();

        if (!currency.equals("ARS") && !currency.equals("USD")) {
            throw new IllegalArgumentException(
                    "Currency must be ARS or USD"
            );
        }

        Account account = new Account(
                dto.userId(),
                true,
                LocalDateTime.now(),
                dto.accountNumber(),
                BigDecimal.ZERO,
                currency
        );

        Account savedAccount = accountRepository.save(account);

        return accountMapper.toDto(savedAccount);
    }


    // FIND BY ID
    public AccountResponseDTO findById(Long id) {

        Account account = getEntity(id);

        return accountMapper.toDto(account);
    }


    // FIND BY USER ID
    public List<AccountResponseDTO> findByUserId(Long userId) {

        return accountRepository.findByUserId(userId)
                .stream()
                .map(accountMapper::toDto)
                .toList();
    }

    // DEACTIVATE ACCOUNTS BY USER ID
    @Transactional
    public void deactivateByUserId(Long userId) {

        // Find user accounts
        List<Account> accounts = accountRepository.findByUserId(userId);

        // Check balances
        for (Account account : accounts) {

            if (account.getBalance().compareTo(BigDecimal.ZERO) != 0) {

                throw new AccountHasBalanceException(
                        "User cannot be deactivated because one or more accounts have a non-zero balance"
                );
            }
        }

        // Deactivate accounts
        for (Account account : accounts) {

            account.deactivate();

            accountRepository.save(account);
        }
    }



    // FIND ALL
    public List<AccountResponseDTO> findAll() {

        return accountRepository.findAll()
                .stream()
                .map(accountMapper::toDto)
                .toList();
    }



    // DEPOSIT
    @Transactional
    public void deposit(Long accountId, BigDecimal amount) {

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "Amount must be greater than zero"
            );
        }

        Account account = getEntity(accountId);

        // Check if account is active
        if (!account.isActive()) {
            throw new AccountInactiveException(
                    "Account is inactive"
            );
        }

        account.setBalance(
                account.getBalance().add(amount)
        );

        accountRepository.save(account);
    }




    // WITHDRAW
    @Transactional
    public void withdraw(Long accountId, BigDecimal amount) {

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "Amount must be greater than zero"
            );
        }

        Account account = getEntity(accountId);

        // Check if account is active
        if (!account.isActive()) {
            throw new AccountInactiveException(
                    "Account is inactive"
            );
        }

        if (account.getBalance().compareTo(amount) < 0) {
            throw new InsufficientFundsException(
                    "Insufficient funds"
            );
        }

        account.setBalance(
                account.getBalance().subtract(amount)
        );

        accountRepository.save(account);
    }



    // INTERNAL METHOD - FIND ENTITY
    public Account getEntity(Long id) {

        return accountRepository.findById(id)
                .orElseThrow(
                        () -> new AccountNotFoundException(
                                "Account not found with id: " + id
                        )
                );
    }


    // SAVE
    public Account save(Account account) {

        return accountRepository.save(account);
    }

}
