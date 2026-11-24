package com.marcos.fintech_productservice.infrastructure.persistence;

import com.marcos.fintech_productservice.domain.model.Account;
import com.marcos.fintech_productservice.domain.model.Product;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class AccountPersistenceTest {

    @Autowired
    private ProductJpaRepository productJpaRepository;

    @Test
    void shouldSaveAndFindAccount() {

        // Given
        Account account = new Account(
                1L,
                true,
                LocalDateTime.now(),
                "ACC-001",
                new BigDecimal("1000.00"),
                "ARS"
        );

        // When
        Product savedProduct = productJpaRepository.save(account);

        Optional<Product> result =
                productJpaRepository.findById(savedProduct.getId());

        // Then
        assertTrue(result.isPresent());

        Product product = result.get();

        assertInstanceOf(Account.class, product);

        Account savedAccount = (Account) product;

        assertEquals("ACC-001", savedAccount.getAccountNumber());
        assertEquals(new BigDecimal("1000.00"), savedAccount.getBalance());
        assertEquals("ARS", savedAccount.getCurrency());
        assertEquals(1L, savedAccount.getUserId());
        assertTrue(savedAccount.isActive());
    }
}