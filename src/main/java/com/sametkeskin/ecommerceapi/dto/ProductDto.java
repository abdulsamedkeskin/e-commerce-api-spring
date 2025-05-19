package com.sametkeskin.ecommerceapi.dto;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import com.sametkeskin.ecommerceapi.model.Category;
import com.sametkeskin.ecommerceapi.model.Product;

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
    private Integer productStock;
    private BigDecimal productRating;
    private BigDecimal productPrice;
    private ParentCategoryDto category;
    private List<DetailsRequest> details;
    // private UUID productImageId;
}
