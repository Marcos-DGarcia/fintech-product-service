package com.marcos.fintech_productservice.infrastructure.persistence;
import com.marcos.fintech_productservice.domain.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProductJpaRepository extends JpaRepository<Product, Long> {

    List<Product> findByUserId(Long userId);

}
