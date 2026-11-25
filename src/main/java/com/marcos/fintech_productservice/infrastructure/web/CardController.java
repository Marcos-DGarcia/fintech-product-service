package com.marcos.fintech_productservice.infrastructure.web;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.*; import jakarta.validation.Valid;
import com.marcos.fintech_productservice.application.service.CardService; import com.marcos.fintech_productservice.dto.*; import java.util.List;

@RestController
@RequestMapping("/cards")
public class CardController {
    private final CardService service; public CardController(CardService service){this.service=service;}
    @PostMapping("/debit") public CardResponseDTO createDebit(@Valid @RequestBody DebitCardCreateDTO dto){return service.createDebit(dto);}
    @PostMapping("/credit") public CardResponseDTO createCredit(@Valid @RequestBody CreditCardCreateDTO dto){return service.createCredit(dto);}
    @GetMapping("/{id}") public CardResponseDTO findById(@PathVariable Long id){return service.findById(id);}
    @GetMapping("/user/{userId}") public List<CardResponseDTO> findByUser(@PathVariable Long userId){return service.findByUserId(userId);}
}
