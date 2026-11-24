package com.marcos.fintech_productservice.mapper;

import com.marcos.fintech_productservice.domain.model.Product;
import com.marcos.fintech_productservice.dto.ProductResponseDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    ProductResponseDTO toResponseDTO(Product product);
}

