package com.ecommerce.service;

import com.ecommerce.dto.CreateProduct;
import com.ecommerce.dto.ProductResponse;
import com.ecommerce.dto.UpdateProduct;
import com.ecommerce.exception.CategoryNotFoundException;
import com.ecommerce.exception.ProductNotFoundException;
import com.ecommerce.mapper.ProductMapper;
import com.ecommerce.model.Category;
import com.ecommerce.model.Product;
import com.ecommerce.repository.CategoryRepository;
import com.ecommerce.repository.ProductRepository;
import com.ecommerce.util.SkuGenerator;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final SkuGenerator skuGenerator;
    private final ProductMapper productMapper;
    private final CategoryRepository categoryRepository;

    public ProductService(ProductRepository productRepository, SkuGenerator skuGenerator, ProductMapper productMapper, CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.skuGenerator = skuGenerator;
        this.productMapper = productMapper;
        this.categoryRepository = categoryRepository;
    }

    // Create product
    public ProductResponse createProductRequest(CreateProduct request) {
        Product product = new Product();
        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setSkuValue(skuGenerator.generateSku());
        product.setStockQuantity(request.getStockQuantity());

        Category dbCategory = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new CategoryNotFoundException("No category exist with ID: " + request.getCategoryId()));

        product.setCategory(dbCategory);

        Product savedProduct = productRepository.save(product);

        return productMapper.toResponse(savedProduct);
    }

    // Update product
    public ProductResponse updateProductRequest(UpdateProduct request, Long id) {
        Product dbProduct = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("No product exist with ID: " + id));

        if (request.getName() != null) {
            dbProduct.setName(request.getName());
        }

        if (request.getDescription() != null) {
            dbProduct.setDescription(request.getDescription());
        }

        if (request.getPrice() != null) {
            dbProduct.setPrice(request.getPrice());
        }

        if (request.getStockQuantity() != null) {
            dbProduct.setStockQuantity(request.getStockQuantity());
        }

        if (request.getActive() != null) {
            dbProduct.setActive(request.getActive());
        }

        Category dbCategory = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new CategoryNotFoundException("No category exist with ID: " + request.getCategoryId()));

        Product updatedProduct = productRepository.save(dbProduct);

        return productMapper.toResponse(updatedProduct);
    }

    // Get product by id
    public ProductResponse getProductById(Long id) {
        Product response = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("No product exist with ID: " + id));

        return productMapper.toResponse(response);
    }

    // Delete product by id
    public void deleteProductById(Long id) {
        Product response = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("No product exist with ID: " + id));
        productRepository.delete(response);
    }
}
