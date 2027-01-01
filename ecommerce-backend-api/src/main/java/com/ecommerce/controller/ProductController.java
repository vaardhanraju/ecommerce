package com.ecommerce.controller;

import com.ecommerce.dto.CreateProduct;
import com.ecommerce.dto.ProductResponse;
import com.ecommerce.dto.UpdateProduct;
import com.ecommerce.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    public ResponseEntity<ProductResponse> createProductRequest(@Valid @RequestBody CreateProduct request) {
        ProductResponse response = productService.createProductRequest(request);
        return ResponseEntity.ok().body(response);
    }

    @PatchMapping("{productId}")
    public ResponseEntity<ProductResponse> updateProductRequest(@Valid @RequestBody UpdateProduct request, @PathVariable Long productId) {
        ProductResponse response = productService.updateProductRequest(request, productId);
        return ResponseEntity.ok().body(response);
    }

    @GetMapping("{productId}")
    public ResponseEntity<ProductResponse> getProductById(@PathVariable Long productId) {
        ProductResponse response = productService.getProductById(productId);
        return ResponseEntity.ok().body(response);
    }

    @DeleteMapping("{productId}")
    public ResponseEntity<Void> deleteProductById(@PathVariable Long productId) {
        productService.deleteProductById(productId);
        return ResponseEntity.noContent().build();
    }
}
