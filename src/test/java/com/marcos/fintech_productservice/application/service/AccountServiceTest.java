
package com.marcos.fintech_productservice.application.service;

import com.marcos.fintech_productservice.domain.model.Account;
import com.marcos.fintech_productservice.domain.port.AccountRepositoryPort;
import com.marcos.fintech_productservice.dto.AccountCreateDTO;
import com.marcos.fintech_productservice.dto.AccountResponseDTO;
import com.marcos.fintech_productservice.exception.InsufficientFundsException;
import com.marcos.fintech_productservice.mapper.AccountMapper;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

public class AccountServiceTest {

    // Attributes
    private AccountRepositoryPort accountRepository;
    private AccountMapper accountMapper;
    private AccountService accountService;


    @BeforeEach
    void setUp() {

        // Fake Repository
        accountRepository =
                Mockito.mock(AccountRepositoryPort.class);

        // Fake Mapper
        accountMapper =
                Mockito.mock(AccountMapper.class);

        // Real AccountService
        accountService = new AccountService(
                accountRepository,
                accountMapper
        );
    }


    // CREATE ACCOUNT
    @Test
    void shouldCreateAccountWithZeroBalance() {

        // Given
        AccountCreateDTO input = new AccountCreateDTO(
                7L,
                "ACC-100",
                "ARS"
        );

        AccountResponseDTO response = new AccountResponseDTO(
                1L,
                7L,
                "ACC-100",
                BigDecimal.ZERO,
                "ARS",
                true,
                null
        );

        when(accountRepository.save(any(Account.class)))
                .thenAnswer(
                        invocation -> invocation.getArgument(0)
                );

        when(accountMapper.toDto(any(Account.class)))
                .thenReturn(response);


        // When
        AccountResponseDTO result =
                accountService.create(input);


        // Then
        assertEquals(
                BigDecimal.ZERO,
                result.balance()
        );

        verify(accountRepository).save(any(Account.class));
    }


    // DUPLICATE ACCOUNT NUMBER
    @Test
    void shouldRejectDuplicateAccountNumber() {

        // Given
        when(accountRepository.findByAccountNumber("ACC-100"))
                .thenReturn(Optional.of(new Account()));


        // When
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> accountService.create(
                        new AccountCreateDTO(7L, "ACC-100", "ARS")
                )
        );


        // Then
        assertEquals(
                "Account number already exists",
                exception.getMessage()
        );

        verify(accountRepository, never()).save(any(Account.class));
    }


    // UNSUPPORTED CURRENCY
    @Test
    void shouldRejectUnsupportedCurrency() {

        // When
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> accountService.create(
                        new AccountCreateDTO(7L, "ACC-100", "EUR")
                )
        );


        // Then
        assertEquals(
                "Currency must be ARS or USD",
                exception.getMessage()
        );
    }


    // DEPOSIT
    @Test
    void shouldDepositMoneyIntoAccount() {

        // Given
        Account account = new Account(
                7L,
                true,
                LocalDateTime.now(),
                "ACC-100",
                new BigDecimal("1000.00"),
                "ARS"
        );

        when(accountRepository.findById(1L))
                .thenReturn(Optional.of(account));


        // When
        accountService.deposit(
                1L,
                new BigDecimal("200.00")
        );


        // Then
        assertEquals(
                new BigDecimal("1200.00"),
                account.getBalance()
        );

        verify(accountRepository).save(account);
    }


    // WITHDRAW
    @Test
    void shouldWithdrawMoneyFromAccount() {

        // Given
        Account account = new Account(
                7L,
                true,
                LocalDateTime.now(),
                "ACC-100",
                new BigDecimal("1000.00"),
                "ARS"
        );

        when(accountRepository.findById(1L))
                .thenReturn(Optional.of(account));


        // When
        accountService.withdraw(
                1L,
                new BigDecimal("200.00")
        );


        // Then
        assertEquals(
                new BigDecimal("800.00"),
                account.getBalance()
        );

        verify(accountRepository).save(account);
    }


    // INSUFFICIENT FUNDS
    @Test
    void shouldRejectWithdrawalWithInsufficientFunds() {

        // Given
        Account account = new Account(
                7L,
                true,
                LocalDateTime.now(),
                "ACC-100",
                new BigDecimal("100.00"),
                "ARS"
        );

        when(accountRepository.findById(1L))
                .thenReturn(Optional.of(account));


        // When
        InsufficientFundsException exception = assertThrows(
                InsufficientFundsException.class,
                () -> accountService.withdraw(
                        1L,
                        new BigDecimal("200.00")
                )
        );


        // Then
        assertEquals(
                "Insufficient funds",
                exception.getMessage()
        );

        assertEquals(
                new BigDecimal("100.00"),
                account.getBalance()
        );

        verify(accountRepository, never()).save(any(Account.class));
    }


    // INVALID DEPOSIT AMOUNT
    @Test
    void shouldRejectDepositWithInvalidAmount() {

        // When
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> accountService.deposit(
                        1L,
                        new BigDecimal("-100.00")
                )
        );


        // Then
        assertEquals(
                "Amount must be greater than zero",
                exception.getMessage()
        );

        verify(accountRepository, never()).save(any(Account.class));
    }


    // INVALID WITHDRAWAL AMOUNT
    @Test
    void shouldRejectWithdrawalWithInvalidAmount() {

        // When
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> accountService.withdraw(
                        1L,
                        BigDecimal.ZERO
                )
        );


        // Then
        assertEquals(
                "Amount must be greater than zero",
                exception.getMessage()
        );

        verify(accountRepository, never()).save(any(Account.class));
    }

}
