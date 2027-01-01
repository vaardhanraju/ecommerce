package com.ecommerce.service;

import com.ecommerce.dto.CategoryResponse;
import com.ecommerce.dto.CreateCategory;
import com.ecommerce.exception.CategoryNotFoundException;
import com.ecommerce.mapper.CategoryMapper;
import com.ecommerce.model.Category;
import com.ecommerce.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    public CategoryService(CategoryRepository categoryRepository, CategoryMapper categoryMapper) {
        this.categoryRepository = categoryRepository;
        this.categoryMapper = categoryMapper;
    }

    // Create category
    public CategoryResponse createCategory(CreateCategory request) {
        Category category = new Category();
        category.setName(request.getName().toLowerCase(Locale.ROOT));
        category.setDescription(request.getDescription());

        Category savedCategory = categoryRepository.save(category);
        return categoryMapper.toResponse(savedCategory);
    }

    // Get category by id
    public CategoryResponse getCategoryById(Long id) {
        Category dbCategory = categoryRepository.findById(id)
                .orElseThrow(() -> new CategoryNotFoundException("No category exist with ID: " + id));

        return categoryMapper.toResponse(dbCategory);
    }

    // Get all categories
    public List<CategoryResponse> getAllCategories() {
        List<Category> categories = categoryRepository.findAll();

        return categories.stream()
                .map(categoryMapper::toResponse)
                .toList();
    }
}
