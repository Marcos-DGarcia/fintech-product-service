
package com.marcos.fintech_productservice.infrastructure.config;

import com.marcos.fintech_productservice.application.service.AccountService;
import com.marcos.fintech_productservice.application.service.CardService;

import com.marcos.fintech_productservice.dto.AccountCreateDTO;
import com.marcos.fintech_productservice.dto.AccountResponseDTO;
import com.marcos.fintech_productservice.dto.CreditCardCreateDTO;
import com.marcos.fintech_productservice.dto.DebitCardCreateDTO;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;

@Component
public class ProductDemoDataLoader implements CommandLineRunner {

    // Demo user IDs
    private static final Long ANA_ID = 1L;
    private static final Long BRUNO_ID = 2L;
    private static final Long CARLA_ID = 3L;

    // Attributes
    private final AccountService accountService;
    private final CardService cardService;


    // Constructor
    public ProductDemoDataLoader(
            AccountService accountService,
            CardService cardService
    ) {
        this.accountService = accountService;
        this.cardService = cardService;
    }


    @Override
    public void run(String... args) {

        // ANA TORRES
        AccountResponseDTO anaAccount = createAccountIfMissing(
                ANA_ID,
                "ACC-DEMO-001",
                new BigDecimal("1500.00")
        );

        createDebitCardIfMissing(
                ANA_ID,
                anaAccount.id(),
                "4500000000000001"
        );

        createCreditCardIfMissing(
                ANA_ID,
                "5500000000000001",
                new BigDecimal("10000.00")
        );


        // BRUNO LOPEZ
        AccountResponseDTO brunoAccount = createAccountIfMissing(
                BRUNO_ID,
                "ACC-DEMO-002",
                BigDecimal.ZERO
        );

        createDebitCardIfMissing(
                BRUNO_ID,
                brunoAccount.id(),
                "4500000000000002"
        );


        // CARLA MEDINA
        createAccountIfMissing(
                CARLA_ID,
                "ACC-DEMO-003",
                BigDecimal.ZERO
        );

        createCreditCardIfMissing(
                CARLA_ID,
                "5500000000000003",
                new BigDecimal("5000.00")
        );
    }


    // CREATE ACCOUNT IF MISSING
    private AccountResponseDTO createAccountIfMissing(
            Long userId,
            String accountNumber,
            BigDecimal initialBalance
    ) {

        for (AccountResponseDTO account : accountService.findAll()) {

            if (accountNumber.equals(account.accountNumber())) {

                if (!userId.equals(account.userId())) {
                    throw new IllegalStateException(
                            "Demo account belongs to another user: "
                                    + accountNumber
                    );
                }

                return account;
            }
        }

        AccountResponseDTO account = accountService.create(
                new AccountCreateDTO(
                        userId,
                        accountNumber,
                        "ARS"
                )
        );

        if (initialBalance.compareTo(BigDecimal.ZERO) > 0) {
            accountService.deposit(
                    account.id(),
                    initialBalance
            );
        }

        return account;
    }


    // CREATE DEBIT CARD IF MISSING
    private void createDebitCardIfMissing(
            Long userId,
            Long accountId,
            String cardNumber
    ) {

        if (cardExists(userId, cardNumber)) {
            return;
        }

        cardService.createDebit(
                new DebitCardCreateDTO(
                        userId,
                        accountId,
                        cardNumber,
                        LocalDate.now().plusYears(3)
                )
        );
    }


    // CREATE CREDIT CARD IF MISSING
    private void createCreditCardIfMissing(
            Long userId,
            String cardNumber,
            BigDecimal creditLimit
    ) {

        if (cardExists(userId, cardNumber)) {
            return;
        }

        cardService.createCredit(
                new CreditCardCreateDTO(
                        userId,
                        cardNumber,
                        LocalDate.now().plusYears(3),
                        creditLimit
                )
        );
    }


    // CHECK EXISTING CARDS
    private boolean cardExists(
            Long userId,
            String cardNumber
    ) {

        return cardService.findByUserId(userId)
                .stream()
                .anyMatch(card ->
                        cardNumber.equals(card.cardNumber())
                );
    }

}
