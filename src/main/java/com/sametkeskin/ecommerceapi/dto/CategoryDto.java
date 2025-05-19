package com.sametkeskin.ecommerceapi.dto;

import java.util.UUID;

import com.sametkeskin.ecommerceapi.model.Category;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CategoryDto {
    private UUID categoryId;
    private String categoryName;
    private UUID categoryParentId;
    private UUID productId;

    public Category update(Category category, Category parentCategory) {
        if (categoryName != null && !category.getCategoryName().equals(categoryName)) {
            category.setCategoryName(categoryName);
        }
        if (categoryParentId != null
                && !category.getParentCategory().getCategoryId().equals(parentCategory.getCategoryId())) {
            category.setParentCategory(parentCategory);
        }
        return category;
    }

}
