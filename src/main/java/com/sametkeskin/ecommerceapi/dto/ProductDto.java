package com.sametkeskin.ecommerceapi.dto;

import java.math.BigDecimal;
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
    private UUID categoryId;
    // private UUID productImageId;
    // private UUID productDetailId;

    public Product update(Product product, Category category) {
        if (productName != null && !product.getProductName().equals(productName)) {
            product.setProductName(productName);
        }
        if (productDescription != null && !product.getProductDescription().equals(productDescription)) {
            product.setProductDescription(productDescription);
        }
        if (productStock != null && product.getProductStock() != productStock) {
            product.setProductStock(productStock);
        }
        if (productRating != null && product.getProductRating() != productRating) {
            product.setProductRating(productRating);
        }
        if (productPrice != null && product.getProductPrice() != productPrice) {
            product.setProductPrice(productPrice);
        }
        if (category != null && !product.getCategory().getCategoryId().equals(category.getCategoryId())) {
            product.setCategory(category);
        }
        return product;
    }
}
