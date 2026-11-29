
package com.marcos.fintech_productservice.infrastructure.web;

import com.marcos.fintech_productservice.application.service.CardService;
import com.marcos.fintech_productservice.dto.CardResponseDTO;
import com.marcos.fintech_productservice.dto.DebitCardCreateDTO;
import com.marcos.fintech_productservice.dto.CreditCardCreateDTO;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(
        name = "Cards",
        description = "Operations related to debit and credit cards"
)
@RestController
@RequestMapping("/cards")
public class CardController {

    // Attributes
    private final CardService service;


    // Constructor
    public CardController(CardService service) {
        this.service = service;
    }


    // CREATE DEBIT CARD
    @Operation(
            summary = "Create a debit card",
            description = "Creates a new debit card associated with a user"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Debit card created successfully"
    )
    @ApiResponse(
            responseCode = "400",
            description = "Invalid debit card data"
    )
    @PostMapping("/debit")
    public CardResponseDTO createDebit(
            @Valid @RequestBody DebitCardCreateDTO dto
    ) {

        return service.createDebit(dto);
    }


    // CREATE CREDIT CARD
    @Operation(
            summary = "Create a credit card",
            description = "Creates a new credit card associated with a user"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Credit card created successfully"
    )
    @ApiResponse(
            responseCode = "400",
            description = "Invalid credit card data"
    )
    @PostMapping("/credit")
    public CardResponseDTO createCredit(
            @Valid @RequestBody CreditCardCreateDTO dto
    ) {

        return service.createCredit(dto);
    }


    // FIND BY ID
    @Operation(
            summary = "Find a card by id",
            description = "Returns the debit or credit card corresponding to the provided id"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Card found"
    )
    @ApiResponse(
            responseCode = "404",
            description = "Card not found"
    )
    @GetMapping("/{id}")
    public CardResponseDTO findById(

            @Parameter(
                    description = "Card id",
                    example = "1"
            )
            @PathVariable Long id

    ) {

        return service.findById(id);
    }


    // FIND BY USER ID
    @Operation(
            summary = "Find cards by user",
            description = "Returns all debit and credit cards associated with the provided user id"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Cards returned successfully"
    )
    @GetMapping("/user/{userId}")
    public List<CardResponseDTO> findByUser(

            @Parameter(
                    description = "User id",
                    example = "1"
            )
            @PathVariable Long userId

    ) {

        return service.findByUserId(userId);
    }

}
