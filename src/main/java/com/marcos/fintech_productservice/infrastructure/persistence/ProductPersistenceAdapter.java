package com.marcos.fintech_productservice.infrastructure.persistence;
import com.marcos.fintech_productservice.domain.model.Product;
import com.marcos.fintech_productservice.domain.port.ProductRepositoryPort;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class ProductPersistenceAdapter implements ProductRepositoryPort {

    private final  ProductJpaRepository productJpaRepository;

    public ProductPersistenceAdapter(ProductJpaRepository productJpaRepository) {
        this.productJpaRepository = productJpaRepository;
    }

    @Override
    public Product save(Product product) {
        return productJpaRepository.save(product);
    }
    @Override
    public Optional<Product> findById(Long id){
        return productJpaRepository.findById(id);
    }
    @Override
    public List<Product> findByUserId(Long userId){
        return productJpaRepository.findByUserId(userId);
    }
    @Override
    public List<Product> findAll(){
        return productJpaRepository.findAll();
    }

}
