package com.ecommerce.service;

import com.ecommerce.dto.CreateProduct;
import com.ecommerce.dto.ProductResponse;
import com.ecommerce.mapper.ProductMapper;
import com.ecommerce.model.Product;
import com.ecommerce.repository.ProductRepository;
import com.ecommerce.util.SkuGenerator;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final SkuGenerator skuGenerator;
    private final ProductMapper productMapper;

    public ProductService(ProductRepository productRepository, SkuGenerator skuGenerator, ProductMapper productMapper) {
        this.productRepository = productRepository;
        this.skuGenerator = skuGenerator;
        this.productMapper = productMapper;
    }

    public ProductResponse createProduct(CreateProduct request) {
        Product product = new Product();
        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setSkuValue(skuGenerator.generateSku());
        product.setStockQuantity(request.getStockQuantity());

        Product savedProduct = productRepository.save(product);

        return productMapper.toResponse(savedProduct);
    }
}
