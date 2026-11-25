package com.marcos.fintech_productservice.application.service;

import com.marcos.fintech_productservice.domain.model.Product;
import com.marcos.fintech_productservice.domain.port.ProductRepositoryPort;
import com.marcos.fintech_productservice.dto.ProductResponseDTO;
import com.marcos.fintech_productservice.exception.ProductNotFoundException;
import com.marcos.fintech_productservice.mapper.ProductMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    // Attributes
    private final ProductRepositoryPort productRepositoryPort;
    private final ProductMapper productMapper;

    // Constructor
    public ProductService(
            ProductRepositoryPort productRepositoryPort,
            ProductMapper productMapper
    ) {
        this.productRepositoryPort = productRepositoryPort;
        this.productMapper = productMapper;
    }

    // FIND ALL
    public List<ProductResponseDTO> findAll() {
        return productRepositoryPort.findAll()
                .stream()
                .map(productMapper::toResponseDTO)
                .toList();
    }

    // FIND BY ID
    public ProductResponseDTO findById(Long id) {

        Product product = productRepositoryPort.findById(id)
                .orElseThrow(() ->
                        new ProductNotFoundException(
                                "Product not found with id: " + id
                        )
                );

        return productMapper.toResponseDTO(product);
    }
    // FIND BY USER ID
    public List<ProductResponseDTO> findByUserId(Long userId) {

        return productRepositoryPort.findByUserId(userId)
                .stream()
                .map(productMapper::toResponseDTO)
                .toList();
    }

}
