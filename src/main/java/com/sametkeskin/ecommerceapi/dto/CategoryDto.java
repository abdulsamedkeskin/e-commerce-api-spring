package com.sametkeskin.ecommerceapi.dto;

import java.util.UUID;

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
}
