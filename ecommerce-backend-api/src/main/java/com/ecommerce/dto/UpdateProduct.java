package com.ecommerce.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class UpdateProduct {

    @Size(min = 3, max = 200, message = "Product name must be between 3 and 200 characters")
    private String name;

    @Size(min = 10, max = 500, message = "Product description must be between 10 and 500 characters")
    private String description;

    @Positive(message = "Price must be greater than zero")
    private BigDecimal price;

    @PositiveOrZero
    private Integer stockQuantity;

    private Boolean active;

    @Positive
    private Long categoryId;
}
