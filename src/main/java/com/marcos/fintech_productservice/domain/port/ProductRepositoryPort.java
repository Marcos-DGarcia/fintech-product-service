package com.marcos.fintech_productservice.domain.port;

import com.marcos.fintech_productservice.domain.model.Product;

import java.util.List;
import java.util.Optional;

public interface ProductRepositoryPort {

    Product save(Product product);
    Optional<Product> findById(Long id);
    List<Product> findByUserId(Long userId);
    List<Product> findAll();

}
