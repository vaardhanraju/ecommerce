package com.ecommerce.mapper;

import com.ecommerce.dto.ProductResponse;
import com.ecommerce.model.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {
    public ProductResponse toResponse(Product product) {
        ProductResponse response = new ProductResponse();
        response.setId(product.getId());
        response.setName(product.getName());
        response.setDescription(product.getDescription());
        response.setPrice(product.getPrice());
        response.setSkuValue(product.getSkuValue());
        response.setActive(product.isActive());
        response.setStockQuantity(product.getStockQuantity());
        return response;
    }
}
