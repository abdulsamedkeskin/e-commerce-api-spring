package com.sametkeskin.ecommerceapi.dto;

import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ParentCategoryDto {
    private UUID categoryId;
    private String categoryName;
    private ParentCategoryDto parentCategory;
}
