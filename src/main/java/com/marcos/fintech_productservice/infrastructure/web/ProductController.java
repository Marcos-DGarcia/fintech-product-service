package com.marcos.fintech_productservice.infrastructure.web;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.*;
import com.marcos.fintech_productservice.application.service.ProductService;
import com.marcos.fintech_productservice.dto.ProductResponseDTO;
import java.util.List;

@RestController
public class ProductController {
    private final ProductService service;
    public ProductController(ProductService service) { this.service=service; }
    @GetMapping("/products") public List<ProductResponseDTO> findAll(){return service.findAll();}
    @GetMapping("/products/{id}") public ProductResponseDTO findById(@PathVariable Long id){return service.findById(id);}
    @GetMapping("/products/user/{userId}") public List<ProductResponseDTO> findByUser(@PathVariable Long userId){return service.findByUserId(userId);}
}
