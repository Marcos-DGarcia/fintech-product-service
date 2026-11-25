
package com.marcos.fintech_productservice.application.service;

import com.marcos.fintech_productservice.domain.model.Account;
import com.marcos.fintech_productservice.domain.model.CreditCard;
import com.marcos.fintech_productservice.domain.model.DebitCard;
import com.marcos.fintech_productservice.domain.model.Product;
import com.marcos.fintech_productservice.domain.port.ProductRepositoryPort;
import com.marcos.fintech_productservice.dto.CreditCardCreateDTO;
import com.marcos.fintech_productservice.dto.DebitCardCreateDTO;
import com.marcos.fintech_productservice.mapper.CardMapper;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

public class CardServiceTest {

    // Attributes
    private ProductRepositoryPort productRepository;
    private AccountService accountService;
    private CardMapper cardMapper;
    private CardService cardService;


    @BeforeEach
    void setUp() {

        // Fake Repository
        productRepository =
                Mockito.mock(ProductRepositoryPort.class);

        // Fake AccountService
        accountService =
                Mockito.mock(AccountService.class);

        // Fake CardMapper
        cardMapper =
                Mockito.mock(CardMapper.class);

        // Real CardService
        cardService = new CardService(
                productRepository,
                accountService,
                cardMapper
        );
    }


    // CREATE DEBIT CARD
    @Test
    void shouldCreateDebitCardForAccountOwnedByUser() {

        // Given
        Account account = new Account(
                9L,
                true,
                LocalDateTime.now(),
                "ACC-003",
                BigDecimal.ZERO,
                "ARS"
        );

        DebitCardCreateDTO dto = new DebitCardCreateDTO(
                9L,
                3L,
                "4111",
                LocalDate.now().plusYears(2)
        );

        when(accountService.getEntity(3L))
                .thenReturn(account);

        when(productRepository.save(any(Product.class)))
                .thenAnswer(
                        invocation -> invocation.getArgument(0)
                );


        // When
        cardService.createDebit(dto);


        // Then
        verify(productRepository).save(any(DebitCard.class));
    }


    // ACCOUNT BELONGS TO ANOTHER USER
    @Test
    void shouldRejectDebitCardForAnotherUser() {

        // Given
        Account account = new Account(
                8L,
                true,
                LocalDateTime.now(),
                "ACC-003",
                BigDecimal.ZERO,
                "ARS"
        );

        DebitCardCreateDTO dto = new DebitCardCreateDTO(
                9L,
                3L,
                "4111",
                LocalDate.now().plusYears(2)
        );

        when(accountService.getEntity(3L))
                .thenReturn(account);


        // When / Then
        assertThrows(
                IllegalArgumentException.class,
                () -> cardService.createDebit(dto)
        );

        verify(productRepository, never())
                .save(any(Product.class));
    }


    // CREATE CREDIT CARD
    @Test
    void shouldCreateCreditCard() {

        // Given
        CreditCardCreateDTO dto = new CreditCardCreateDTO(
                9L,
                "4222",
                LocalDate.now().plusYears(2),
                new BigDecimal("1000.00")
        );

        when(productRepository.save(any(Product.class)))
                .thenAnswer(
                        invocation -> invocation.getArgument(0)
                );


        // When
        cardService.createCredit(dto);


        // Then
        verify(productRepository).save(any(CreditCard.class));
    }

}
