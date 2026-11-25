package com.marcos.fintech_productservice.application.service;

import com.marcos.fintech_productservice.domain.model.Account;
import com.marcos.fintech_productservice.domain.port.ProductRepositoryPort;
import com.marcos.fintech_productservice.dto.ProductResponseDTO;
import com.marcos.fintech_productservice.mapper.ProductMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {
    @Mock ProductRepositoryPort repository; @Mock ProductMapper mapper; @InjectMocks ProductService service;
    @Test void shouldFindProductsByUser() {
        // Given
        Account account = new Account(); ProductResponseDTO response = new ProductResponseDTO(null, 4L, "Account", true, null, null, null, null, null, null, null, null, null);
        when(repository.findByUserId(4L)).thenReturn(List.of(account)); when(mapper.toResponseDTO(account)).thenReturn(response);
        // When
        List<ProductResponseDTO> result = service.findByUserId(4L);
        // Then
        assertEquals(1, result.size()); assertEquals(4L, result.getFirst().userId());
    }
}
