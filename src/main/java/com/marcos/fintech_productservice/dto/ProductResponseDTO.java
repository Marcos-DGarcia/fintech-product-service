package com.marcos.fintech_productservice.dto;

import java.time.LocalDateTime;

public record ProductResponseDTO (Long id,
                                  Long userId,
                                  boolean active,
                                  LocalDateTime creationDate){
}









