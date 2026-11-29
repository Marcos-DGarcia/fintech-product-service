
package com.marcos.fintech_productservice.infrastructure.web;

import com.marcos.fintech_productservice.application.service.ProductService;
import com.marcos.fintech_productservice.dto.ProductResponseDTO;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Tag(
        name = "Products",
        description = "Operations related to financial products"
)
@RestController
public class ProductController {

    // Attributes
    private final ProductService service;

    // Constructor
    public ProductController(ProductService service) {
        this.service = service;
    }


    // FIND ALL
    @Operation(
            summary = "List all products",
            description = "Returns all financial products registered in the system"
    )
    @ApiResponse(
            responseCode = "200",
            description = "List of products returned successfully"
    )
    @GetMapping("/products")
    public List<ProductResponseDTO> findAll() {

        return service.findAll();
    }


    // FIND BY ID
    @Operation(
            summary = "Find a product by id",
            description = "Returns the financial product corresponding to the provided id"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Product found"
    )
    @ApiResponse(
            responseCode = "404",
            description = "Product not found"
    )
    @GetMapping("/products/{id}")
    public ProductResponseDTO findById(

            @Parameter(
                    description = "Product id",
                    example = "1"
            )
            @PathVariable Long id

    ) {

        return service.findById(id);
    }


    // FIND PRODUCTS BY USER
    @Operation(
            summary = "Find products by user",
            description = "Returns all financial products associated with the provided user id"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Products returned successfully"
    )
    @GetMapping("/products/user/{userId}")
    public List<ProductResponseDTO> findByUser(

            @Parameter(
                    description = "User id",
                    example = "1"
            )
            @PathVariable Long userId

    ) {

        return service.findByUserId(userId);
    }

}
