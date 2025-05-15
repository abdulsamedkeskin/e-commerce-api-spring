package com.sametkeskin.ecommerceapi.dto;

import java.math.BigDecimal;
import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductDto {
    private UUID productId;
    private String productName;
    private String productDescription;
    private int productStock;
    private BigDecimal productRating;
    private BigDecimal productPrice;
    // private UUID productImageId;
    // private UUID productCategoryId;
    // private UUID productDetailId;
}
