
package com.marcos.fintech_productservice.application.service;

import com.marcos.fintech_productservice.domain.model.Account;
import com.marcos.fintech_productservice.domain.model.Card;
import com.marcos.fintech_productservice.domain.model.CreditCard;
import com.marcos.fintech_productservice.domain.model.DebitCard;
import com.marcos.fintech_productservice.domain.model.Product;
import com.marcos.fintech_productservice.domain.port.ProductRepositoryPort;
import com.marcos.fintech_productservice.dto.CardResponseDTO;
import com.marcos.fintech_productservice.dto.CreditCardCreateDTO;
import com.marcos.fintech_productservice.dto.DebitCardCreateDTO;
import com.marcos.fintech_productservice.exception.AccountInactiveException;
import com.marcos.fintech_productservice.exception.ProductNotFoundException;
import com.marcos.fintech_productservice.mapper.CardMapper;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class CardService {

    // Attributes
    private final ProductRepositoryPort productRepository;
    private final AccountService accountService;
    private final CardMapper cardMapper;


    // Constructor
    public CardService(
            ProductRepositoryPort productRepository,
            AccountService accountService,
            CardMapper cardMapper
    ) {
        this.productRepository = productRepository;
        this.accountService = accountService;
        this.cardMapper = cardMapper;
    }


    // CREATE DEBIT CARD
    public CardResponseDTO createDebit(DebitCardCreateDTO dto) {

        Account account = accountService.getEntity(dto.accountId());

        if (!account.getUserId().equals(dto.userId())) {
            throw new IllegalArgumentException(
                    "Account does not belong to user"
            );

        }
        // VALIDATE ACTIVE ACCOUNT
        if (!account.isActive()) {
            throw new AccountInactiveException(
                    "Cannot create a debit card for an inactive account"
            );
        }

        validateExpiration(dto.expirationDate());

        DebitCard debitCard = new DebitCard(
                dto.accountId(),
                dto.userId(),
                true,
                LocalDateTime.now(),
                dto.cardNumber(),
                dto.expirationDate()
        );

        Product savedProduct = productRepository.save(debitCard);

        return cardMapper.toResponseDTO((Card) savedProduct);
    }


    // CREATE CREDIT CARD
    public CardResponseDTO createCredit(CreditCardCreateDTO dto) {

        validateExpiration(dto.expirationDate());

        CreditCard creditCard = new CreditCard(
                dto.creditLimit(),
                dto.creditLimit(),
                dto.userId(),
                true,
                LocalDateTime.now(),
                dto.cardNumber(),
                dto.expirationDate()
        );

        Product savedProduct = productRepository.save(creditCard);

        return cardMapper.toResponseDTO((Card) savedProduct);
    }


    // FIND BY ID
    public CardResponseDTO findById(Long id) {

        Product product = productRepository.findById(id)
                .orElseThrow(
                        () -> new ProductNotFoundException(
                                "Card not found with id: " + id
                        )
                );

        if (!(product instanceof Card card)) {
            throw new IllegalArgumentException(
                    "Product is not a card"
            );
        }

        return cardMapper.toResponseDTO(card);
    }


    // FIND BY USER ID
    public List<CardResponseDTO> findByUserId(Long userId) {

        return productRepository.findByUserId(userId)
                .stream()
                .filter(Card.class::isInstance)
                .map(Card.class::cast)
                .map(cardMapper::toResponseDTO)
                .toList();
    }


    // INTERNAL METHOD - VALIDATE EXPIRATION
    private void validateExpiration(LocalDate date) {

        if (date == null || !date.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException(
                    "Expiration date must be future"
            );
        }
    }

}
