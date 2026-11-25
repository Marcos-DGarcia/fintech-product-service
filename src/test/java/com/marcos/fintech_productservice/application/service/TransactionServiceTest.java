
package com.marcos.fintech_productservice.application.service;

import com.marcos.fintech_productservice.domain.model.Account;
import com.marcos.fintech_productservice.domain.model.Transaction;
import com.marcos.fintech_productservice.domain.model.TransactionType;
import com.marcos.fintech_productservice.domain.port.TransactionRepositoryPort;
import com.marcos.fintech_productservice.dto.TransactionResponseDTO;
import com.marcos.fintech_productservice.mapper.TransactionMapper;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.*;

public class TransactionServiceTest {

    // Attributes
    private TransactionRepositoryPort transactionRepository;
    private AccountService accountService;
    private TransactionMapper transactionMapper;
    private TransactionService transactionService;


    @BeforeEach
    void setUp() {

        // Fake Repository
        transactionRepository =
                Mockito.mock(TransactionRepositoryPort.class);

        // Fake AccountService
        accountService =
                Mockito.mock(AccountService.class);

        // Fake TransactionMapper
        transactionMapper =
                Mockito.mock(TransactionMapper.class);

        // Real TransactionService
        transactionService = new TransactionService(
                transactionRepository,
                accountService,
                transactionMapper
        );
    }


    // TRANSFER
    @Test
    void shouldTransferMoneyBetweenAccounts() {

        // Given
        Account originAccount = new Account(
                1L,
                true,
                LocalDateTime.now(),
                "ACC-001",
                new BigDecimal("1000.00"),
                "ARS"
        );

        Account destinationAccount = new Account(
                1L,
                true,
                LocalDateTime.now(),
                "ACC-002",
                new BigDecimal("500.00"),
                "ARS"
        );

        BigDecimal amount = new BigDecimal("200.00");

        TransactionResponseDTO expectedResponse =
                Mockito.mock(TransactionResponseDTO.class);

        when(accountService.getEntity(1L))
                .thenReturn(originAccount);

        when(accountService.getEntity(2L))
                .thenReturn(destinationAccount);

        when(transactionRepository.save(any(Transaction.class)))
                .thenAnswer(
                        invocation -> invocation.getArgument(0)
                );

        when(transactionMapper.toResponseDTO(any(Transaction.class)))
                .thenReturn(expectedResponse);


        // When
        TransactionResponseDTO result =
                transactionService.transfer(
                        1L,
                        2L,
                        amount
                );


        // Then
        verify(accountService).withdraw(1L, amount);

        verify(accountService).deposit(2L, amount);

        verify(transactionRepository).save(
                argThat(transaction ->
                        transaction.getType() == TransactionType.TRANSFER
                                && transaction.getAmount().compareTo(amount) == 0
                                && transaction.getOriginAccount() == originAccount
                                && transaction.getDestinationAccount() == destinationAccount
                )
        );

        assertSame(expectedResponse, result);
    }


    // SAME ACCOUNT
    @Test
    void shouldRejectTransferToSameAccount() {

        // When
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> transactionService.transfer(
                        1L,
                        1L,
                        new BigDecimal("200.00")
                )
        );


        // Then
        assertEquals(
                "Origin and destination accounts are the same",
                exception.getMessage()
        );

        verify(
                accountService,
                never()
        ).withdraw(
                anyLong(),
                any(BigDecimal.class)
        );

        verify(
                transactionRepository,
                never()
        ).save(any(Transaction.class));
    }


    // INVALID AMOUNT
    @Test
    void shouldRejectTransferWithInvalidAmount() {

        // When
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> transactionService.transfer(
                        1L,
                        2L,
                        new BigDecimal("-100.00")
                )
        );


        // Then
        assertEquals(
                "Amount must be greater than zero",
                exception.getMessage()
        );

        verify(
                accountService,
                never()
        ).withdraw(
                anyLong(),
                any(BigDecimal.class)
        );

        verify(
                accountService,
                never()
        ).deposit(
                anyLong(),
                any(BigDecimal.class)
        );
    }

}
