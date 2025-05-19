package com.sametkeskin.ecommerceapi.service;

import java.util.List;
import java.util.UUID;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.sametkeskin.ecommerceapi.dto.CategoryDto;
import com.sametkeskin.ecommerceapi.dto.CategoryRequest;
import com.sametkeskin.ecommerceapi.exception.AlreadyExistsException;
import com.sametkeskin.ecommerceapi.exception.NotFoundException;
import com.sametkeskin.ecommerceapi.model.Category;
import com.sametkeskin.ecommerceapi.repository.CategoryRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CategoryService {
    private final ModelMapper modelMapper;
    private final CategoryRepository categoryRepository;

    public List<CategoryDto> getAllCategories() {
        List<Category> categories = categoryRepository.findAll();
        return categories.stream().map(category -> modelMapper.map(category, CategoryDto.class)).toList();
    }

    public CategoryDto getCategoryById(UUID categoryId) throws NotFoundException {
        Category category = categoryRepository.findByCategoryId(categoryId)
                .orElseThrow(() -> new NotFoundException("Category not found"));
        return modelMapper.map(category, CategoryDto.class);
    }

    public CategoryDto createCategory(CategoryRequest categoryRequest) {
        Category category = new Category();

        if (categoryRequest.getCategoryParentId() != null) {
            Category parentCategory = categoryRepository.findByCategoryId(categoryRequest.getCategoryParentId())
                    .orElseThrow(() -> new NotFoundException("Parent category not found"));
            if (parentCategory.getCategoryId().equals(categoryRequest.getCategoryParentId())
                    && categoryRepository.existsByCategoryName(categoryRequest.getCategoryName())) {
                throw new AlreadyExistsException("Category already exists");
            }
            category.setParentCategory(parentCategory);
        }
        category.setCategoryName(categoryRequest.getCategoryName());
        categoryRepository.save(category);
        return modelMapper.map(category, CategoryDto.class);
    }

    public CategoryDto updateCategory(CategoryDto categoryDto) throws NotFoundException {
        Category category = categoryRepository.findByCategoryId(categoryDto.getCategoryId())
                .orElseThrow(() -> new NotFoundException("Category not found"));
        category = categoryDto.update(category, category.getParentCategory());
        categoryRepository.save(category);
        return categoryDto;
    }

    public void deleteCategory(UUID categoryId) throws NotFoundException {
        Category category = categoryRepository.findByCategoryId(categoryId)
                .orElseThrow(() -> new NotFoundException("Category not found"));
        categoryRepository.delete(category);
    }
}
